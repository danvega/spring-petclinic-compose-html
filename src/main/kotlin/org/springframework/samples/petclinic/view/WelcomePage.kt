@file:JvmName("WelcomePage")

package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.composeDocument
import org.springframework.samples.petclinic.owner.Owner
import org.springframework.web.servlet.View

data class ClinicStats(
    val ownerCount: Long,
    val petCount: Long,
    val vetCount: Long,
)

fun welcomeView(stats: ClinicStats, recentOwners: List<Owner>, messages: Messages): View = composeDocument(key = "welcome-page") {
    PetClinicDocument(
        title = messages["welcome"],
        activeNav = NavSection.HOME,
        messages = messages,
        currentPath = "/",
    ) {
        Section(attrs = { classes(PetClinicStyles.hero) }) {
            Div(attrs = { classes(PetClinicStyles.heroCopy) }) {
                H1(attrs = { classes(PetClinicStyles.heroTitle) }) { Text(messages["welcomeTitle"]) }
                P(attrs = { classes(PetClinicStyles.lead) }) { Text(messages["welcomeLead"]) }
                OwnerSearch("", messages)
                Div(attrs = { classes(PetClinicStyles.statsStrip) }) {
                    StatChip(stats.ownerCount, messages["owners"])
                    StatChip(stats.petCount, messages["pets"])
                    StatChip(stats.vetCount, messages["vets"])
                }
            }
            Img("/resources/images/clinic-pets.webp", alt = "", attrs = { classes(PetClinicStyles.heroImage) })
        }

        if (recentOwners.isNotEmpty()) {
            Div(attrs = { classes(PetClinicStyles.recentHeader) }) {
                H2(attrs = { classes(PetClinicStyles.sectionTitle) }) { Text(messages["recentOwners"]) }
                A("/owners", attrs = { classes(PetClinicStyles.viewAll) }) {
                    Text(messages["allOwners"])
                    IconView(Icon.ARROW)
                }
            }
            Section(attrs = { classes(PetClinicStyles.card) }) {
                OwnerTable(recentOwners, messages, compact = true)
            }
        }
    }
}

@Composable
private fun StatChip(count: Long, label: String) {
    Span {
        B { Text(count.toString()) }
        Text(" $label")
    }
}
