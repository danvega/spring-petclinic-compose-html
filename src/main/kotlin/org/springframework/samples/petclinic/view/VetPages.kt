@file:JvmName("VetPages")

package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.composeDocument
import org.springframework.samples.petclinic.vet.Vet
import org.springframework.web.servlet.View

fun vetListView(
    vets: List<Vet>,
    currentPage: Int,
    totalPages: Int,
    totalItems: Long,
    messages: Messages,
): View = composeDocument(key = "vets-list-page") {
    PetClinicDocument(
        title = messages["vets"],
        activeNav = NavSection.VETS,
        messages = messages,
        currentPath = "/vets.html?page=$currentPage",
    ) {
        VetListContent(vets, currentPage, totalPages, totalItems, messages)
    }
}

@Composable
private fun VetListContent(
    vets: List<Vet>,
    currentPage: Int,
    totalPages: Int,
    totalItems: Long,
    messages: Messages,
) {
    Breadcrumbs(messages["home"] to "/", messages["vets"] to null)

    Div(attrs = { classes(PetClinicStyles.pageHeader) }) {
        Div {
            P(attrs = { classes(PetClinicStyles.eyebrow) }) { Text("Medical Team") }
            H1(attrs = { classes(PetClinicStyles.pageTitle) }) { Text(messages["vets"]) }
            P(attrs = { classes(PetClinicStyles.pageSubtitle) }) {
                Text("Board-certified veterinarians and clinical specialists caring for our patients.")
            }
        }
        Div(attrs = { classes(PetClinicStyles.buttonRow) }) {
            A("/vets", attrs = { classes(PetClinicStyles.btnGhost) }) {
                Text("JSON / XML API ↗")
            }
        }
    }

    Section(attrs = { classes(PetClinicStyles.card) }) {
        Div(attrs = { id("vets"); classes(PetClinicStyles.vetsGrid) }) {
            vets.forEach { vet ->
                val fullName = listOfNotNull(vet.firstName, vet.lastName).joinToString(" ")
                Article(attrs = { classes(PetClinicStyles.vetCard) }) {
                    Div(attrs = { classes(PetClinicStyles.vetAvatar); attr("aria-hidden", "true") }) {
                        Text(initials(vet.firstName, vet.lastName))
                    }
                    Div {
                        H3(attrs = { classes(PetClinicStyles.vetName) }) {
                            Text("Dr. $fullName")
                        }
                        Div(attrs = { classes(PetClinicStyles.pillList) }) {
                            if (vet.nrOfSpecialties == 0) {
                                Span(attrs = { classes(PetClinicStyles.pill, PetClinicStyles.pillMuted) }) {
                                    Text(messages["none"])
                                }
                            } else {
                                vet.specialties.forEach { specialty ->
                                    val pillStyle = when (specialty.name?.lowercase()) {
                                        "surgery" -> PetClinicStyles.pillWarm
                                        else -> PetClinicStyles.pillPrimary
                                    }
                                    Span(attrs = { classes(PetClinicStyles.pill, pillStyle) }) {
                                        Text(specialty.name ?: "")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        PaginationControls(
            basePath = "/vets.html",
            currentPage = currentPage,
            totalPages = totalPages,
            totalItems = totalItems,
            messages = messages,
        )
    }
}
