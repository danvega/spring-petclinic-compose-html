@file:JvmName("ErrorPages")

package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.composeDocument
import org.springframework.web.servlet.View

fun errorView(
    status: Int,
    message: String?,
    messages: Messages,
): View = composeDocument(key = "error-page") {
    PetClinicDocument(
        title = messages["error"],
        activeNav = NavSection.ERROR,
        messages = messages,
        currentPath = "/",
    ) {
        ErrorContent(status, message, messages)
    }
}

@Composable
private fun ErrorContent(status: Int, message: String?, messages: Messages) {
    val statusText = when (status) {
        404 -> messages["error.404"]
        500 -> messages["error.500"]
        else -> messages["error.general"]
    }

    Section(attrs = { classes(PetClinicStyles.card, PetClinicStyles.errorCard) }) {
        Span(attrs = { classes(PetClinicStyles.errorCodeBadge) }) {
            Text("HTTP $status")
        }
        Div {
            Img(
                src = "/resources/images/clinic-pets.webp",
                alt = "Spring PetClinic pets",
                attrs = { classes(PetClinicStyles.errorImage) },
            )
        }
        H2 { Text(messages["somethingHappened"]) }
        P { Text(statusText) }
        if (!message.isNullOrBlank()) {
            P(attrs = { classes(PetClinicStyles.errorDetail) }) { Text(message) }
        }
        Div(attrs = {
            classes(PetClinicStyles.buttonRow)
            style { property("justify-content", "center"); property("margin-top", "24px") }
        }) {
            A("/", attrs = { classes(PetClinicStyles.btnPrimary) }) {
                Text("← ${messages["home"]}")
            }
            A("/owners/find", attrs = { classes(PetClinicStyles.btnSecondary) }) {
                Text(messages["findOwners"])
            }
        }
    }
}
