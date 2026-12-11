/*
 * Copyright 2012-2025 the original author or authors.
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

package org.springframework.samples.petclinic.system;

import java.util.List;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.MessageSource;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.vet.VetRepository;
import org.springframework.samples.petclinic.view.ClinicStats;
import org.springframework.samples.petclinic.view.Messages;
import org.springframework.samples.petclinic.view.WelcomePage;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.View;

@Controller
class WelcomeController {

	private final MessageSource messageSource;

	private final ObjectProvider<OwnerRepository> ownerRepositoryProvider;

	private final ObjectProvider<VetRepository> vetRepositoryProvider;

	public WelcomeController(MessageSource messageSource, ObjectProvider<OwnerRepository> ownerRepositoryProvider,
			ObjectProvider<VetRepository> vetRepositoryProvider) {
		this.messageSource = messageSource;
		this.ownerRepositoryProvider = ownerRepositoryProvider;
		this.vetRepositoryProvider = vetRepositoryProvider;
	}

	@GetMapping("/")
	public View welcome() {
		List<Owner> recentOwners = List.of();
		long ownerCount = 0;
		long petCount = 0;
		OwnerRepository ownerRepository = this.ownerRepositoryProvider.getIfAvailable();
		if (ownerRepository != null) {
			recentOwners = ownerRepository.findTop5ByOrderByIdDesc();
			ownerCount = ownerRepository.count();
			petCount = ownerRepository.countPets();
		}
		long vetCount = 0;
		VetRepository vetRepository = this.vetRepositoryProvider.getIfAvailable();
		if (vetRepository != null) {
			vetCount = vetRepository.findAll().size();
		}
		ClinicStats stats = new ClinicStats(ownerCount, petCount, vetCount);
		return WelcomePage.welcomeView(stats, recentOwners, Messages.forCurrentLocale(this.messageSource));
	}

}
