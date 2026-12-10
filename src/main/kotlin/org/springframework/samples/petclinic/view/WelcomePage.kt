@file:JvmName("WelcomePage")

package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.attributes.ButtonType
import org.jetbrains.compose.web.attributes.FormMethod
import org.jetbrains.compose.web.attributes.method
import org.jetbrains.compose.web.attributes.name
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.attributes.type
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.composeDocument
import org.springframework.web.servlet.View

data class ClinicStats(
    val ownerCount: Long,
    val petCount: Long,
    val vetCount: Long,
)

fun welcomeView(stats: ClinicStats, messages: Messages): View = composeDocument(key = "welcome-page") {
    PetClinicDocument(
        title = messages["welcome"],
        activeNav = NavSection.HOME,
        messages = messages,
        currentPath = "/",
    ) {
        WelcomeContent(stats, messages)
    }
}

@Composable
private fun WelcomeContent(stats: ClinicStats, messages: Messages) {
    Section(attrs = { classes(PetClinicStyles.hero) }) {
        Div {
            P(attrs = { classes(PetClinicStyles.eyebrow) }) {
                Text("Spring PetClinic · Compose HTML")
            }
            H1(attrs = { classes(PetClinicStyles.heroTitle) }) {
                Text("${messages["welcome"]}, ")
                Em { Text("caring for every companion.") }
            }
            P(attrs = { classes(PetClinicStyles.heroLead) }) {
                Text(
                    "Manage pet owners, patient profiles, visit histories, and our specialist veterinary team — rendered on the server with Java Spring MVC and Compose HTML.",
                )
            }

            Form("/owners", attrs = {
                classes(PetClinicStyles.heroSearchForm)
                method(FormMethod.Get)
            }) {
                TextInput {
                    name("lastName")
                    classes(PetClinicStyles.heroSearchInput)
                    placeholder("${messages["findOwner"]} (${messages["lastName"]})...")
                    attr("aria-label", messages["lastName"])
                }
                Button(attrs = {
                    classes(PetClinicStyles.btnPrimary)
                    type(ButtonType.Submit)
                }) {
                    Text(messages["findOwner"])
                }
            }

            Div(attrs = { classes(PetClinicStyles.buttonRow) }) {
                A("/owners", attrs = { classes(PetClinicStyles.btnSecondary) }) {
                    Text("${messages["owners"]} →")
                }
                A("/vets.html", attrs = { classes(PetClinicStyles.btnGhost) }) {
                    Text(messages["vets"])
                }
            }
        }

        Div(attrs = { classes(PetClinicStyles.heroVisual) }) {
            Div(attrs = { classes(PetClinicStyles.heroImageFrame) }) {
                Img(
                    src = "/resources/images/pets.png",
                    alt = "Illustrated pets at Spring PetClinic",
                    attrs = { classes(PetClinicStyles.heroImage) },
                )
            }
            Div(attrs = { classes(PetClinicStyles.statsStrip) }) {
                StatChip(stats.ownerCount, messages["owners"])
                StatChip(stats.petCount, messages["pets"])
                StatChip(stats.vetCount, messages["vets"])
            }
        }
    }

    Section(attrs = { classes(PetClinicStyles.featureGrid) }) {
        FeatureCard(
            href = "/owners/find",
            icon = "🔎",
            title = messages["findOwners"],
            description = "Search clients by last name, browse the full directory, or inspect pets and medical visit histories.",
            cta = "${messages["findOwner"]} →",
        )
        FeatureCard(
            href = "/vets.html",
            icon = "🩺",
            title = messages["vets"],
            description = "Meet our veterinary doctors and explore specialties including radiology, surgery, and dentistry.",
            cta = "${messages["vets"]} →",
        )
        FeatureCard(
            href = "/owners/new",
            icon = "✨",
            title = messages["addOwner"],
            description = "Register a new pet owner in seconds, then add their pets and schedule upcoming clinic visits.",
            cta = "${messages["addOwner"]} →",
        )
    }
}

@Composable
private fun StatChip(count: Long, label: String) {
    Div(attrs = { classes(PetClinicStyles.statChip) }) {
        Span(attrs = { classes(PetClinicStyles.statNumber) }) { Text(count.toString()) }
        Span(attrs = { classes(PetClinicStyles.statLabel) }) { Text(label) }
    }
}

@Composable
private fun FeatureCard(href: String, icon: String, title: String, description: String, cta: String) {
    A(href, attrs = { classes(PetClinicStyles.featureCard) }) {
        Span(attrs = { classes(PetClinicStyles.featureIcon); attr("aria-hidden", "true") }) {
            Text(icon)
        }
        H3(attrs = { classes(PetClinicStyles.featureTitle) }) { Text(title) }
        P(attrs = { classes(PetClinicStyles.featureDesc) }) { Text(description) }
        Span(attrs = { classes(PetClinicStyles.featureCta) }) { Text(cta) }
    }
}
