/*
 * Copyright 2012-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

/**
 * Full-stack end-to-end tests verifying every Compose HTML page, CRUD workflow, i18n
 * rendering, XSS escaping, and JSON/health endpoints against the real JPA/H2 stack.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ComposeHtmlEndToEndTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private OwnerRepository ownerRepository;

	@Test
	void homePageRendersLiveStatsWithoutLegacyTemplateMarkup() throws Exception {
		mockMvc.perform(get("/"))
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
			.andExpect(content().string(containsString("<!doctype html>")))
			.andExpect(content().string(containsString("Spring PetClinic")))
			.andExpect(content().string(containsString("<b>10</b> Owners")))
			.andExpect(content().string(containsString("Carlos Estaban")))
			.andExpect(content().string(containsString("Jean Coleman")))
			.andExpect(content().string(not(containsString("George Franklin"))))
			.andExpect(content().string(containsString("<b>13</b> Pets")))
			.andExpect(content().string(containsString("<b>6</b> Veterinarians")))
			.andExpect(content().string(not(containsString("th:text"))))
			.andExpect(content().string(not(containsString("xmlns:th"))));
	}

	@Test
	void fullOwnerPetAndVisitCrudJourney() throws Exception {
		MockHttpSession session = new MockHttpSession();

		// 1. Create a new owner
		MvcResult createOwnerResult = mockMvc
			.perform(post("/owners/new").session(session)
				.param("firstName", "Ada")
				.param("lastName", "Lovelace")
				.param("address", "12 St James Sq")
				.param("city", "London")
				.param("telephone", "2125550199"))
			.andExpect(status().is3xxRedirection())
			.andReturn();

		String ownerUrl = createOwnerResult.getResponse().getRedirectedUrl();
		assertThat(ownerUrl).isNotNull().startsWith("/owners/");
		int ownerId = Integer.parseInt(ownerUrl.substring("/owners/".length()));

		mockMvc.perform(get("/").session(session))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("href=\"" + ownerUrl + "\"")))
			.andExpect(content().string(containsString("Ada Lovelace")));

		// 2. View owner profile and verify details
		mockMvc.perform(get(ownerUrl).session(session))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Ada Lovelace")))
			.andExpect(content().string(containsString("12 St James Sq")))
			.andExpect(content().string(containsString("2125550199")));

		// 3. Edit owner details
		mockMvc
			.perform(post("/owners/{ownerId}/edit", ownerId).session(session)
				.param("firstName", "Ada")
				.param("lastName", "Lovelace")
				.param("address", "14 St James Sq")
				.param("city", "Bristol")
				.param("telephone", "2125550199"))
			.andExpect(status().is3xxRedirection());

		mockMvc.perform(get(ownerUrl).session(session))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("14 St James Sq")))
			.andExpect(content().string(containsString("Bristol")));

		// 4. Add a pet
		mockMvc
			.perform(post("/owners/{ownerId}/pets/new", ownerId).session(session)
				.param("name", "Babbage")
				.param("birthDate", "2022-05-14")
				.param("type", "cat"))
			.andExpect(status().is3xxRedirection());

		Owner persisted = ownerRepository.findById(ownerId).orElseThrow();
		Pet babbage = persisted.getPet("Babbage");
		assertThat(babbage).isNotNull();

		mockMvc.perform(get(ownerUrl).session(session))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Babbage")))
			.andExpect(content().string(containsString("2022-05-14")));

		// 5. Edit the pet
		mockMvc
			.perform(post("/owners/{ownerId}/pets/{petId}/edit", ownerId, babbage.getId()).session(session)
				.param("name", "Babbage Jr")
				.param("birthDate", "2022-05-14")
				.param("type", "dog"))
			.andExpect(status().is3xxRedirection());

		// 6. Book a future visit
		String visitDate = LocalDate.now().plusDays(7).toString();
		mockMvc
			.perform(post("/owners/{ownerId}/pets/{petId}/visits/new", ownerId, babbage.getId()).session(session)
				.param("date", visitDate)
				.param("description", "Annual wellness exam"))
			.andExpect(status().is3xxRedirection());

		// 7. Verify updated pet and visit appear on owner details page
		mockMvc.perform(get(ownerUrl).session(session))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Babbage Jr")))
			.andExpect(content().string(containsString(visitDate)))
			.andExpect(content().string(containsString("Annual wellness exam")));
	}

	@Test
	void htmlEscapesUserInputAgainstXss() throws Exception {
		String payload = "<script>alert('xss')</script>";
		MvcResult result = mockMvc
			.perform(post("/owners/new").param("firstName", "Grace")
				.param("lastName", "Hopper")
				.param("address", payload)
				.param("city", "Arlington")
				.param("telephone", "7035550142"))
			.andExpect(status().is3xxRedirection())
			.andReturn();

		String ownerUrl = result.getResponse().getRedirectedUrl();
		assertThat(ownerUrl).isNotNull();

		mockMvc.perform(get(ownerUrl))
			.andExpect(status().isOk())
			.andExpect(content().string(not(containsString(payload))))
			.andExpect(content().string(containsString("&lt;script&gt;")));
	}

	@Test
	void supportsMultipleLocales() throws Exception {
		mockMvc.perform(get("/").param("lang", "de"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Willkommen")))
			.andExpect(content().string(containsString("Tierärzte")));

		mockMvc.perform(get("/vets.html").param("lang", "es"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Veterinarios")));
	}

	@Test
	void vetsHtmlPaginationAndJsonApiWorkForBrowsers() throws Exception {
		mockMvc.perform(get("/vets.html").param("page", "2"))
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith(MediaType.TEXT_HTML))
			.andExpect(content().string(containsString("Sharon Jenkins")));

		// Simulate clicking the JSON API link from a browser sending a broad Accept
		// header
		mockMvc
			.perform(get("/vets").header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8"))
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$.vetList.length()").value(6));
	}

	@Test
	void actuatorHealthEndpointIsUp() throws Exception {
		mockMvc.perform(get("/actuator/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
	}

}
