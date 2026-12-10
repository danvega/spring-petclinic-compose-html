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
package org.springframework.samples.petclinic.owner;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.view.Messages;
import org.springframework.samples.petclinic.view.OwnerPages;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

/**
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Michael Isvy
 * @author Wick Dynex
 */
@Controller
class OwnerController {

	private final OwnerRepository owners;

	private final MessageSource messageSource;

	public OwnerController(OwnerRepository owners, MessageSource messageSource) {
		this.owners = owners;
		this.messageSource = messageSource;
	}

	@InitBinder
	public void setAllowedFields(WebDataBinder dataBinder) {
		dataBinder.setAllowedFields("firstName", "lastName", "address", "city", "telephone");
	}

	@ModelAttribute("owner")
	public Owner findOwner(@PathVariable(name = "ownerId", required = false) Integer ownerId) {
		return ownerId == null ? new Owner()
				: this.owners.findById(ownerId)
					.orElseThrow(() -> new IllegalArgumentException("Owner not found with id: " + ownerId
							+ ". Please ensure the ID is correct " + "and the owner exists in the database."));
	}

	@GetMapping("/owners/new")
	public View initCreationForm(Owner owner) {
		return OwnerPages.ownerFormView(owner, null, null, Messages.forCurrentLocale(this.messageSource));
	}

	@PostMapping("/owners/new")
	public ModelAndView processCreationForm(@Valid Owner owner, BindingResult result,
			RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			String errorMsg = "There was an error in creating the owner.";
			redirectAttributes.addFlashAttribute("error", errorMsg);
			return new ModelAndView(
					OwnerPages.ownerFormView(owner, result, errorMsg, Messages.forCurrentLocale(this.messageSource)));
		}

		this.owners.save(owner);
		redirectAttributes.addFlashAttribute("message", "New Owner Created");
		return new ModelAndView("redirect:/owners/" + owner.getId());
	}

	@GetMapping("/owners/find")
	public View initFindForm(Owner owner) {
		return OwnerPages.findOwnersView(owner, null, Messages.forCurrentLocale(this.messageSource));
	}

	@GetMapping("/owners")
	public ModelAndView processFindForm(@RequestParam(defaultValue = "1") int page, Owner owner, BindingResult result,
			Model model, RedirectAttributes redirectAttributes) {
		// allow parameterless GET request for /owners to return all records
		String lastName = owner.getLastName();
		if (lastName == null) {
			lastName = ""; // empty string signifies broadest possible search
		}
		else {
			lastName = lastName.strip();
		}

		// find owners by last name
		Page<Owner> ownersResults = findPaginatedForOwnersLastName(page, lastName);
		if (page < 1 || page > Math.max(ownersResults.getTotalPages(), 1)) {
			redirectAttributes.addAttribute("page", 1);
			if (!lastName.isEmpty()) {
				redirectAttributes.addAttribute("lastName", lastName);
			}
			return new ModelAndView("redirect:/owners");
		}

		if (ownersResults.isEmpty()) {
			// no owners found
			result.rejectValue("lastName", "notFound", "not found");
			return new ModelAndView(
					OwnerPages.findOwnersView(owner, result, Messages.forCurrentLocale(this.messageSource)));
		}

		if (ownersResults.getTotalElements() == 1) {
			// 1 owner found
			owner = ownersResults.iterator().next();
			return new ModelAndView("redirect:/owners/" + owner.getId());
		}

		// multiple owners found
		return addPaginationModel(page, lastName, model, ownersResults);
	}

	private ModelAndView addPaginationModel(int page, String lastName, Model model, Page<Owner> paginated) {
		List<Owner> listOwners = paginated.getContent();
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", paginated.getTotalPages());
		model.addAttribute("totalItems", paginated.getTotalElements());
		model.addAttribute("listOwners", listOwners);
		return new ModelAndView(OwnerPages.ownersListView(listOwners, page, paginated.getTotalPages(),
				paginated.getTotalElements(), lastName, Messages.forCurrentLocale(this.messageSource)));
	}

	private Page<Owner> findPaginatedForOwnersLastName(int page, String lastname) {
		int pageSize = 5;
		int validatedPage = Math.max(page, 1);
		Pageable pageable = PageRequest.of(validatedPage - 1, pageSize);
		return owners.findByLastNameStartingWith(lastname, pageable);
	}

	@GetMapping("/owners/{ownerId}/edit")
	public View initUpdateOwnerForm(Owner owner, Model model) {
		String error = (String) model.asMap().get("error");
		return OwnerPages.ownerFormView(owner, null, error, Messages.forCurrentLocale(this.messageSource));
	}

	@PostMapping("/owners/{ownerId}/edit")
	public ModelAndView processUpdateOwnerForm(@Valid Owner owner, BindingResult result,
			@PathVariable("ownerId") int ownerId, RedirectAttributes redirectAttributes) {
		if (result.hasErrors()) {
			String errorMsg = "There was an error in updating the owner.";
			redirectAttributes.addFlashAttribute("error", errorMsg);
			return new ModelAndView(
					OwnerPages.ownerFormView(owner, result, errorMsg, Messages.forCurrentLocale(this.messageSource)));
		}

		if (!Objects.equals(owner.getId(), ownerId)) {
			result.rejectValue("id", "mismatch", "The owner ID in the form does not match the URL.");
			redirectAttributes.addFlashAttribute("error", "Owner ID mismatch. Please try again.");
			return new ModelAndView("redirect:/owners/{ownerId}/edit");
		}

		owner.setId(ownerId);
		this.owners.save(owner);
		redirectAttributes.addFlashAttribute("message", "Owner Values Updated");
		return new ModelAndView("redirect:/owners/{ownerId}");
	}

	/**
	 * Custom handler for displaying an owner.
	 * @param ownerId the ID of the owner to display
	 * @return a ModelAndView rendering the owner details with Compose HTML
	 */
	@GetMapping("/owners/{ownerId}")
	public ModelAndView showOwner(@PathVariable("ownerId") int ownerId, Model model) {
		Optional<Owner> optionalOwner = this.owners.findById(ownerId);
		Owner owner = optionalOwner.orElseThrow(() -> new IllegalArgumentException(
				"Owner not found with id: " + ownerId + ". Please ensure the ID is correct "));
		String message = (String) model.asMap().get("message");
		String error = (String) model.asMap().get("error");
		ModelAndView mav = new ModelAndView(
				OwnerPages.ownerDetailsView(owner, message, error, Messages.forCurrentLocale(this.messageSource)));
		mav.addObject(owner);
		return mav;
	}

}
