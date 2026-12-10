@file:JvmName("PetPages")

package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import org.jetbrains.compose.web.attributes.ButtonType
import org.jetbrains.compose.web.attributes.FormMethod
import org.jetbrains.compose.web.attributes.autoFocus
import org.jetbrains.compose.web.attributes.method
import org.jetbrains.compose.web.attributes.name
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.attributes.selected
import org.jetbrains.compose.web.attributes.type
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.composeDocument
import org.springframework.samples.petclinic.owner.Owner
import org.springframework.samples.petclinic.owner.Pet
import org.springframework.samples.petclinic.owner.PetType
import org.springframework.samples.petclinic.owner.Visit
import org.springframework.validation.BindingResult
import org.springframework.web.servlet.View

private val ISO_DATE: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE

fun petFormView(
    owner: Owner,
    pet: Pet,
    types: Collection<PetType>,
    result: BindingResult?,
    messages: Messages,
): View = composeDocument(key = "pet-form-page") {
    val isNew = pet.isNew
    val heading = if (isNew) "${messages["new"]}${messages["pet"]}" else messages["editPet"]
    val path = if (isNew) "/owners/${owner.id}/pets/new" else "/owners/${owner.id}/pets/${pet.id}/edit"
    PetClinicDocument(
        title = heading,
        activeNav = NavSection.OWNERS,
        messages = messages,
        currentPath = path,
    ) {
        PetFormContent(owner, pet, types, result, messages)
    }
}

fun visitFormView(
    owner: Owner,
    pet: Pet,
    visit: Visit,
    minVisitDate: LocalDate,
    result: BindingResult?,
    messages: Messages,
): View = composeDocument(key = "visit-form-page") {
    val heading = "${messages["new"]}Visit"
    PetClinicDocument(
        title = heading,
        activeNav = NavSection.OWNERS,
        messages = messages,
        currentPath = "/owners/${owner.id}/pets/${pet.id}/visits/new",
    ) {
        VisitFormContent(owner, pet, visit, minVisitDate, result, messages)
    }
}

@Composable
private fun PetFormContent(
    owner: Owner,
    pet: Pet,
    types: Collection<PetType>,
    result: BindingResult?,
    messages: Messages,
) {
    val isNew = pet.isNew
    val ownerFullName = listOfNotNull(owner.firstName, owner.lastName).joinToString(" ")
    val heading = if (isNew) "${messages["new"]}${messages["pet"]}" else messages["editPet"]
    val submitLabel = if (isNew) messages["addNewPet"] else messages["editPet"]

    Div(attrs = { classes(PetClinicStyles.formCard) }) {
        Breadcrumbs(
            messages["home"] to "/",
            messages["owners"] to "/owners",
            ownerFullName to "/owners/${owner.id}",
            heading to null,
        )

        Div(attrs = { classes(PetClinicStyles.pageHeader) }) {
            Div {
                P(attrs = { classes(PetClinicStyles.eyebrow) }) { Text(messages["pet"]) }
                H1(attrs = { classes(PetClinicStyles.pageTitle) }) { Text(heading) }
            }
        }

        Div(attrs = { classes(PetClinicStyles.contextBanner) }) {
            Div(attrs = { classes(PetClinicStyles.ownerCell) }) {
                Span(attrs = { classes(PetClinicStyles.avatar); attr("aria-hidden", "true") }) {
                    Text(initials(owner.firstName, owner.lastName))
                }
                Div {
                    Span(attrs = { classes(PetClinicStyles.fieldHint) }) { Text(messages["owner"]) }
                    Div(attrs = { style { property("font-weight", "600") } }) { Text(ownerFullName) }
                }
            }
            A("/owners/${owner.id}", attrs = { classes(PetClinicStyles.btnGhost) }) {
                Text("← Back to profile")
            }
        }

        Section(attrs = { classes(PetClinicStyles.card) }) {
            Div(attrs = { classes(PetClinicStyles.cardBody) }) {
                Form(attrs = { method(FormMethod.Post) }) {
                    HiddenInput {
                        name("id")
                        value(pet.id?.toString() ?: "")
                    }

                    Div(attrs = { classes(PetClinicStyles.formGrid) }) {
                        FormTextField(
                            fieldName = "name",
                            label = messages["name"],
                            value = pet.name ?: "",
                            errors = messages.fieldErrors(result, "name"),
                            placeholderText = "Leo",
                            fullWidth = true,
                            autoFocusField = true,
                        )

                        // Birth Date field
                        val birthErrors = messages.fieldErrors(result, "birthDate")
                        Div(attrs = { classes(PetClinicStyles.fieldGroup) }) {
                            Label(forId = "birthDate", attrs = { classes(PetClinicStyles.fieldLabel) }) {
                                Text(messages["birthDate"])
                            }
                            DateInput(pet.birthDate?.format(ISO_DATE) ?: "") {
                                id("birthDate")
                                name("birthDate")
                                classes(PetClinicStyles.inputControl)
                                if (birthErrors.isNotEmpty()) classes(PetClinicStyles.inputInvalid)
                            }
                            birthErrors.forEach { err ->
                                P(attrs = { classes(PetClinicStyles.fieldError) }) { Text(err) }
                            }
                        }

                        // Pet Type select field
                        val typeErrors = messages.fieldErrors(result, "type")
                        Div(attrs = { classes(PetClinicStyles.fieldGroup) }) {
                            Label(forId = "type", attrs = { classes(PetClinicStyles.fieldLabel) }) {
                                Text(messages["type"])
                            }
                            Select(attrs = {
                                id("type")
                                name("type")
                                classes(PetClinicStyles.inputControl)
                                if (typeErrors.isNotEmpty()) classes(PetClinicStyles.inputInvalid)
                            }) {
                                types.forEach { petType ->
                                    val typeName = petType.name ?: ""
                                    Option(
                                        value = typeName,
                                        attrs = {
                                            if (pet.type?.name == typeName) selected()
                                        },
                                    ) {
                                        Text("${petEmoji(typeName)} $typeName")
                                    }
                                }
                            }
                            typeErrors.forEach { err ->
                                P(attrs = { classes(PetClinicStyles.fieldError) }) { Text(err) }
                            }
                        }
                    }

                    Div(attrs = { classes(PetClinicStyles.formFooter) }) {
                        A("/owners/${owner.id}", attrs = { classes(PetClinicStyles.btnSecondary) }) {
                            Text("Cancel")
                        }
                        Button(attrs = {
                            classes(PetClinicStyles.btnPrimary)
                            type(ButtonType.Submit)
                        }) {
                            Text(submitLabel)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VisitFormContent(
    owner: Owner,
    pet: Pet,
    visit: Visit,
    minVisitDate: LocalDate,
    result: BindingResult?,
    messages: Messages,
) {
    val ownerFullName = listOfNotNull(owner.firstName, owner.lastName).joinToString(" ")
    val previousVisits = pet.visits.filter { !it.isNew }

    Div(attrs = { classes(PetClinicStyles.formCard) }) {
        Breadcrumbs(
            messages["home"] to "/",
            messages["owners"] to "/owners",
            ownerFullName to "/owners/${owner.id}",
            messages["addVisit"] to null,
        )

        Div(attrs = { classes(PetClinicStyles.pageHeader) }) {
            Div {
                P(attrs = { classes(PetClinicStyles.eyebrow) }) { Text(messages["pet"]) }
                H1(attrs = { classes(PetClinicStyles.pageTitle) }) {
                    Text("${messages["new"]}Visit")
                }
            }
        }

        // Pet context banner
        Div(attrs = { classes(PetClinicStyles.contextBanner) }) {
            Div(attrs = { classes(PetClinicStyles.petMeta) }) {
                Span(attrs = { classes(PetClinicStyles.petEmoji); attr("aria-hidden", "true") }) {
                    Text(petEmoji(pet.type?.name))
                }
                Div {
                    Div(attrs = { style { property("font-weight", "700"); property("font-size", "16px") } }) {
                        Text(pet.name ?: "")
                    }
                    Div(attrs = { classes(PetClinicStyles.fieldHint) }) {
                        Text(
                            "${pet.type?.name ?: ""} · ${messages["birthDate"]}: ${pet.birthDate?.format(ISO_DATE) ?: "—"} · ${messages["owner"]}: $ownerFullName",
                        )
                    }
                }
            }
            A("/owners/${owner.id}", attrs = { classes(PetClinicStyles.btnGhost) }) {
                Text("← Back")
            }
        }

        // Visit booking form
        Section(attrs = { classes(PetClinicStyles.card) }) {
            Div(attrs = { classes(PetClinicStyles.cardBody) }) {
                Form(attrs = { method(FormMethod.Post) }) {
                    HiddenInput {
                        name("petId")
                        value(pet.id?.toString() ?: "")
                    }

                    Div(attrs = { classes(PetClinicStyles.formGrid) }) {
                        val dateErrors = messages.fieldErrors(result, "date")
                        Div(attrs = { classes(PetClinicStyles.fieldGroup) }) {
                            Label(forId = "date", attrs = { classes(PetClinicStyles.fieldLabel) }) {
                                Text(messages["date"])
                            }
                            DateInput(visit.date?.format(ISO_DATE) ?: "") {
                                id("date")
                                name("date")
                                attr("min", minVisitDate.format(ISO_DATE))
                                classes(PetClinicStyles.inputControl)
                                if (dateErrors.isNotEmpty()) classes(PetClinicStyles.inputInvalid)
                            }
                            dateErrors.forEach { err ->
                                P(attrs = { classes(PetClinicStyles.fieldError) }) { Text(err) }
                            }
                        }

                        FormTextField(
                            fieldName = "description",
                            label = messages["description"],
                            value = visit.description ?: "",
                            errors = messages.fieldErrors(result, "description"),
                            placeholderText = "Annual checkup, vaccination, dental cleaning...",
                            fullWidth = true,
                            autoFocusField = true,
                        )
                    }

                    Div(attrs = { classes(PetClinicStyles.formFooter) }) {
                        A("/owners/${owner.id}", attrs = { classes(PetClinicStyles.btnSecondary) }) {
                            Text("Cancel")
                        }
                        Button(attrs = {
                            classes(PetClinicStyles.btnPrimary)
                            type(ButtonType.Submit)
                        }) {
                            Text(messages["addVisit"])
                        }
                    }
                }
            }
        }

        // Previous visits
        Div(attrs = { style { property("margin-top", "32px") } }) {
            H2(attrs = { classes(PetClinicStyles.sectionTitle) }) { Text(messages["previousVisits"]) }
            Section(attrs = { classes(PetClinicStyles.card) }) {
                Div(attrs = { classes(PetClinicStyles.cardBody) }) {
                    if (previousVisits.isEmpty()) {
                        P(attrs = { classes(PetClinicStyles.emptyNote) }) {
                            Text("No previous visits on file.")
                        }
                    } else {
                        Ul(attrs = { classes(PetClinicStyles.visitList) }) {
                            previousVisits.forEach { past ->
                                Li(attrs = { classes(PetClinicStyles.visitItem) }) {
                                    Span(attrs = { classes(PetClinicStyles.visitDate) }) {
                                        Text(past.date?.format(ISO_DATE) ?: "")
                                    }
                                    Span(attrs = { classes(PetClinicStyles.visitDesc) }) {
                                        Text(past.description ?: "")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
