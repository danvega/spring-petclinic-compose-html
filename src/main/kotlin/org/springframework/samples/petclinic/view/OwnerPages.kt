@file:JvmName("OwnerPages")

package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.time.format.DateTimeFormatter
import org.jetbrains.compose.web.attributes.AttrsScope
import org.jetbrains.compose.web.attributes.ButtonType
import org.jetbrains.compose.web.attributes.FormMethod
import org.jetbrains.compose.web.attributes.autoFocus
import org.jetbrains.compose.web.attributes.maxLength
import org.jetbrains.compose.web.attributes.method
import org.jetbrains.compose.web.attributes.name
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.attributes.type
import org.jetbrains.compose.web.dom.*
import org.springframework.experimental.compose.servlet.composeDocument
import org.springframework.samples.petclinic.owner.Owner
import org.springframework.samples.petclinic.owner.Pet
import org.springframework.validation.BindingResult
import org.springframework.web.servlet.View

private val DATE_FMT: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE

fun findOwnersView(owner: Owner, result: BindingResult?, messages: Messages): View =
    composeDocument(key = "find-owners-page") {
        PetClinicDocument(
            title = messages["findOwners"],
            activeNav = NavSection.OWNERS,
            messages = messages,
            currentPath = "/owners/find",
        ) {
            FindOwnersContent(owner, result, messages)
        }
    }

fun ownersListView(
    owners: List<Owner>,
    currentPage: Int,
    totalPages: Int,
    totalItems: Long,
    lastName: String,
    messages: Messages,
): View = composeDocument(key = "owners-list-page") {
    val encodedLastName = if (lastName.isNotBlank()) {
        "lastName=" + URLEncoder.encode(lastName, StandardCharsets.UTF_8)
    } else {
        ""
    }
    val currentPath = "/owners?page=$currentPage" + if (encodedLastName.isNotBlank()) "&$encodedLastName" else ""
    PetClinicDocument(
        title = messages["owners"],
        activeNav = NavSection.OWNERS,
        messages = messages,
        currentPath = currentPath,
    ) {
        OwnersListContent(owners, currentPage, totalPages, totalItems, lastName, encodedLastName, messages)
    }
}

fun ownerDetailsView(
    owner: Owner,
    message: String?,
    error: String?,
    messages: Messages,
): View = composeDocument(key = "owner-details-page") {
    val fullName = listOfNotNull(owner.firstName, owner.lastName).joinToString(" ").ifBlank { messages["owner"] }
    PetClinicDocument(
        title = fullName,
        activeNav = NavSection.OWNERS,
        messages = messages,
        currentPath = "/owners/${owner.id}",
    ) {
        OwnerDetailsContent(owner, message, error, messages)
    }
}

fun ownerFormView(
    owner: Owner,
    result: BindingResult?,
    error: String?,
    messages: Messages,
): View = composeDocument(key = "owner-form-page") {
    val isNew = owner.isNew
    val title = if (isNew) messages["addOwner"] else messages["editOwner"]
    val path = if (isNew) "/owners/new" else "/owners/${owner.id}/edit"
    PetClinicDocument(
        title = title,
        activeNav = NavSection.OWNERS,
        messages = messages,
        currentPath = path,
    ) {
        OwnerFormContent(owner, result, error, messages)
    }
}

@Composable
private fun FindOwnersContent(owner: Owner, result: BindingResult?, messages: Messages) {
    Div(attrs = { classes(PetClinicStyles.formCard) }) {
        Breadcrumbs(messages["home"] to "/", messages["findOwners"] to null)

        Div(attrs = { classes(PetClinicStyles.pageHeader) }) {
            Div {
                P(attrs = { classes(PetClinicStyles.eyebrow) }) { Text(messages["owners"]) }
                H1(attrs = { classes(PetClinicStyles.pageTitle) }) { Text(messages["findOwners"]) }
                P(attrs = { classes(PetClinicStyles.pageSubtitle) }) {
                    Text("Enter a last name prefix to locate a client, or leave blank to browse every owner.")
                }
            }
        }

        Section(attrs = { classes(PetClinicStyles.card) }) {
            Div(attrs = { classes(PetClinicStyles.cardBody) }) {
                val errors = messages.allErrors(result)
                Form("/owners", attrs = {
                    id("search-owner-form")
                    method(FormMethod.Get)
                }) {
                    Div(attrs = { classes(PetClinicStyles.fieldGroup) }) {
                        Label(forId = "lastName", attrs = { classes(PetClinicStyles.fieldLabel) }) {
                            Text(messages["lastName"])
                        }
                        TextInput(owner.lastName ?: "") {
                            id("lastName")
                            name("lastName")
                            maxLength(80)
                            placeholder("e.g. Franklin, Davis, Coleman...")
                            autoFocus()
                            classes(PetClinicStyles.inputControl)
                            fieldValidation("lastName", errors)
                        }
                        FieldErrors("lastName", errors)
                    }

                    Div(attrs = { classes(PetClinicStyles.formFooter) }) {
                        A("/owners/new", attrs = { classes(PetClinicStyles.btnSecondary) }) {
                            Text("+ ${messages["addOwner"]}")
                        }
                        Button(attrs = {
                            classes(PetClinicStyles.btnPrimary)
                            type(ButtonType.Submit)
                        }) {
                            Text(messages["findOwner"])
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OwnersListContent(
    owners: List<Owner>,
    currentPage: Int,
    totalPages: Int,
    totalItems: Long,
    lastName: String,
    extraQuery: String,
    messages: Messages,
) {
    Breadcrumbs(messages["home"] to "/", messages["findOwners"] to "/owners/find", messages["owners"] to null)

    Div(attrs = { classes(PetClinicStyles.pageHeader) }) {
        Div {
            H1(attrs = { classes(PetClinicStyles.pageTitle) }) { Text(messages["owners"]) }
            if (lastName.isNotBlank()) {
                P(attrs = { classes(PetClinicStyles.pageSubtitle) }) {
                    Text("Showing results matching “$lastName” ($totalItems total)")
                }
            }
        }
        OwnerSearch(lastName, messages)
    }

    Section(attrs = { classes(PetClinicStyles.card) }) {
        OwnerTable(owners, messages)
        PaginationControls(
            basePath = "/owners",
            currentPage = currentPage,
            totalPages = totalPages,
            totalItems = totalItems,
            messages = messages,
            extraQuery = extraQuery,
        )
    }
}

@Composable
internal fun OwnerSearch(lastName: String, messages: Messages) {
    Form("/owners", attrs = {
        classes(PetClinicStyles.search)
        method(FormMethod.Get)
        attr("role", "search")
    }) {
        IconView(Icon.SEARCH)
        SearchInput(lastName) {
            name("lastName")
            attr("aria-label", messages["lastName"])
            classes(PetClinicStyles.searchInput)
            placeholder(messages["searchPlaceholder"])
        }
        Button(attrs = {
            classes(PetClinicStyles.btnPrimary)
            type(ButtonType.Submit)
            attr("aria-label", messages["findOwner"])
        }) {
            IconView(Icon.SEARCH)
            Span { Text(messages["findOwner"]) }
        }
    }
}

@Composable
internal fun OwnerTable(owners: List<Owner>, messages: Messages, compact: Boolean = false) {
    Div(attrs = { classes(PetClinicStyles.tableWrap) }) {
        Table(attrs = { id("owners"); classes(PetClinicStyles.dataTable) }) {
            Thead {
                Tr {
                    Th { Text(messages["owner"]) }
                    Th { Text(messages["pets"]) }
                    if (!compact) Th { Text(messages["address"]) }
                    Th { Text(messages["city"]) }
                    Th { Text(messages["telephone"]) }
                }
            }
            Tbody {
                owners.forEach { owner ->
                    Tr {
                        Td {
                            A("/owners/${owner.id}", attrs = { classes(PetClinicStyles.ownerLink) }) {
                                Span(attrs = { classes(PetClinicStyles.avatar); attr("aria-hidden", "true") }) {
                                    Text(initials(owner.firstName, owner.lastName))
                                }
                                Text(listOfNotNull(owner.firstName, owner.lastName).joinToString(" "))
                                IconView(Icon.BACK)
                            }
                        }
                        Td {
                            owner.pets.forEach { pet ->
                                Span(attrs = { classes(PetClinicStyles.pill) }) {
                                    IconView(petIcon(pet.type?.name))
                                    Text(pet.name.orEmpty())
                                }
                            }
                            if (owner.pets.isEmpty()) Text(messages["none"])
                        }
                        if (!compact) Td { Text(owner.address.orEmpty()) }
                        Td { Text(owner.city.orEmpty()) }
                        Td { Text(formatPhone(owner.telephone)) }
                    }
                }
            }
        }
    }
}

/** Show 10-digit numbers as (608) 555-1023, anything else as typed. */
private fun formatPhone(telephone: String?): String {
    val phone = telephone.orEmpty()
    return if (phone.length == 10 && phone.all(Char::isDigit)) {
        "(${phone.substring(0, 3)}) ${phone.substring(3, 6)}-${phone.substring(6)}"
    } else {
        phone
    }
}

@Composable
private fun OwnerDetailsContent(
    owner: Owner,
    message: String?,
    error: String?,
    messages: Messages,
) {
    val fullName = listOfNotNull(owner.firstName, owner.lastName).joinToString(" ")
    Breadcrumbs(messages["home"] to "/", messages["owners"] to "/owners", fullName to null)

    if (!message.isNullOrBlank()) {
        Div(attrs = { id("success-message"); classes(PetClinicStyles.alertSuccess); attr("role", "status") }) {
            Span { Text("✓") }
            Span { Text(message) }
        }
    }
    if (!error.isNullOrBlank()) {
        Div(attrs = { id("error-message"); classes(PetClinicStyles.alertDanger); attr("role", "alert") }) {
            Span { Text("!") }
            Span { Text(error) }
        }
    }

    Section(attrs = { classes(PetClinicStyles.card) }) {
        Div(attrs = { classes(PetClinicStyles.ownerProfileHeader) }) {
            Div(attrs = { classes(PetClinicStyles.ownerIdentity) }) {
                Div(attrs = { classes(PetClinicStyles.avatarLarge); attr("aria-hidden", "true") }) {
                    Text(initials(owner.firstName, owner.lastName))
                }
                Div {
                    P(attrs = { classes(PetClinicStyles.eyebrow) }) { Text(messages["ownerInformation"]) }
                    H1(attrs = { classes(PetClinicStyles.pageTitle) }) { Text(fullName) }
                }
            }

            Div(attrs = { classes(PetClinicStyles.buttonRow) }) {
                A("/owners/${owner.id}/edit", attrs = { classes(PetClinicStyles.btnSecondary) }) {
                    Text(messages["editOwner"])
                }
                A("/owners/${owner.id}/pets/new", attrs = { classes(PetClinicStyles.btnPrimary) }) {
                    Text("+ ${messages["addNewPet"]}")
                }
            }
        }

        DList(attrs = { classes(PetClinicStyles.infoGrid) }) {
            Div(attrs = { classes(PetClinicStyles.infoItem) }) {
                DTerm { Text(messages["address"]) }
                DDescription { Text(owner.address ?: "—") }
            }
            Div(attrs = { classes(PetClinicStyles.infoItem) }) {
                DTerm { Text(messages["city"]) }
                DDescription { Text(owner.city ?: "—") }
            }
            Div(attrs = { classes(PetClinicStyles.infoItem) }) {
                DTerm { Text(messages["telephone"]) }
                DDescription(attrs = { classes(PetClinicStyles.tabular) }) { A("tel:${owner.telephone.orEmpty()}") { Text(formatPhone(owner.telephone)) } }
            }
        }
    }

    Div(attrs = {
        classes(PetClinicStyles.pageHeader)
        style { property("margin-top", "36px"); property("margin-bottom", "18px") }
    }) {
        H2(attrs = { classes(PetClinicStyles.sectionTitle); style { property("margin-bottom", "0") } }) {
            Text(messages["petsAndVisits"])
        }
        Span(attrs = { classes(PetClinicStyles.pill, PetClinicStyles.pillPrimary) }) {
            Text("${owner.pets.size} ${messages["pets"]}")
        }
    }

    if (owner.pets.isEmpty()) {
        Section(attrs = { classes(PetClinicStyles.card) }) {
            Div(attrs = { classes(PetClinicStyles.cardBody) }) {
                P(attrs = { classes(PetClinicStyles.emptyNote) }) {
                    Text(messages["noPets"])
                }
            }
        }
    } else {
        Div(attrs = { classes(PetClinicStyles.petsGrid) }) {
            owner.pets.forEach { pet ->
                PetCard(owner, pet, messages)
            }
        }
    }
}

@Composable
private fun PetCard(owner: Owner, pet: Pet, messages: Messages) {
    val typeName = pet.type?.name ?: ""
    val birthDateStr = pet.birthDate?.format(DATE_FMT) ?: "—"
    Article(attrs = { classes(PetClinicStyles.petCard) }) {
        Header(attrs = { classes(PetClinicStyles.petCardHeader) }) {
            IconView(petIcon(typeName))
            H3(attrs = { classes(PetClinicStyles.petName) }) { Text(pet.name.orEmpty()) }
            Span { Text(typeName) }
            P(attrs = { classes(PetClinicStyles.petSub) }) {
                Text("${messages["birthDate"]}: $birthDateStr")
            }
        }

        Div(attrs = { classes(PetClinicStyles.petCardBody) }) {
            val visits = pet.visits.filter { !it.isNew }.sortedByDescending { it.date }
            val today = java.time.LocalDate.now()
            if (visits.isEmpty()) {
                P(attrs = { classes(PetClinicStyles.emptyNote) }) {
                    Text(messages["noVisits"])
                }
            } else {
                Ul(attrs = { classes(PetClinicStyles.visitList) }) {
                    visits.forEach { visit ->
                        Li(attrs = { classes(PetClinicStyles.visitItem) }) {
                            Span(attrs = { classes(PetClinicStyles.visitDate) }) {
                                Text(visit.date?.format(DATE_FMT) ?: "")
                                if (visit.date?.isAfter(today) == true) {
                                    Text(" ")
                                    Span(attrs = { classes(PetClinicStyles.pill) }) { Text(messages["upcoming"]) }
                                }
                            }
                            Span(attrs = { classes(PetClinicStyles.visitDesc) }) {
                                Text(visit.description ?: "")
                            }
                        }
                    }
                }
            }
        }

        Footer(attrs = { classes(PetClinicStyles.petCardFooter) }) {
            A("/owners/${owner.id}/pets/${pet.id}/edit", attrs = { classes(PetClinicStyles.btnGhost) }) {
                IconView(Icon.EDIT)
                Text(messages["editPet"])
            }
            A("/owners/${owner.id}/pets/${pet.id}/visits/new", attrs = { classes(PetClinicStyles.btnSoft) }) {
                IconView(Icon.CALENDAR)
                Text(messages["addVisit"])
            }
        }
    }
}

@Composable
private fun OwnerFormContent(
    owner: Owner,
    result: BindingResult?,
    error: String?,
    messages: Messages,
) {
    val isNew = owner.isNew
    val fullName = listOfNotNull(owner.firstName, owner.lastName).joinToString(" ")
    val actionTitle = if (isNew) messages["addOwner"] else messages["updateOwner"]
    val cancelHref = if (isNew) "/owners/find" else "/owners/${owner.id}"

    Div(attrs = { classes(PetClinicStyles.formCard) }) {
        if (isNew) {
            Breadcrumbs(messages["home"] to "/", messages["owners"] to "/owners", actionTitle to null)
        } else {
            Breadcrumbs(
                messages["home"] to "/",
                messages["owners"] to "/owners",
                fullName to "/owners/${owner.id}",
                messages["editOwner"] to null,
            )
        }

        Div(attrs = { classes(PetClinicStyles.pageHeader) }) {
            Div {
                P(attrs = { classes(PetClinicStyles.eyebrow) }) { Text(messages["owner"]) }
                H1(attrs = { classes(PetClinicStyles.pageTitle) }) { Text(actionTitle) }
            }
        }

        if (!error.isNullOrBlank()) {
            Div(attrs = { classes(PetClinicStyles.alertDanger); attr("role", "alert") }) {
                Span { Text("!") }
                Span { Text(error) }
            }
        }

        Section(attrs = { classes(PetClinicStyles.card) }) {
            Div(attrs = { classes(PetClinicStyles.cardBody) }) {
                Form(attrs = {
                    id("add-owner-form")
                    method(FormMethod.Post)
                }) {
                    Div(attrs = { classes(PetClinicStyles.formGrid) }) {
                        FormTextField(
                            fieldName = "firstName",
                            label = messages["firstName"],
                            value = owner.firstName ?: "",
                            errors = messages.fieldErrors(result, "firstName"),
                            placeholderText = "George",
                            autoFocusField = true,
                        )
                        FormTextField(
                            fieldName = "lastName",
                            label = messages["lastName"],
                            value = owner.lastName ?: "",
                            errors = messages.fieldErrors(result, "lastName"),
                            placeholderText = "Franklin",
                        )
                        FormTextField(
                            fieldName = "address",
                            label = messages["address"],
                            value = owner.address ?: "",
                            errors = messages.fieldErrors(result, "address"),
                            placeholderText = "110 W. Liberty St.",
                            fullWidth = true,
                        )
                        FormTextField(
                            fieldName = "city",
                            label = messages["city"],
                            value = owner.city ?: "",
                            errors = messages.fieldErrors(result, "city"),
                            placeholderText = "Madison",
                        )
                        FormTextField(
                            fieldName = "telephone",
                            label = messages["telephone"],
                            value = owner.telephone ?: "",
                            errors = messages.fieldErrors(result, "telephone"),
                            placeholderText = "6085551023",
                            hint = messages["telephone.invalid"],
                        )
                    }

                    Div(attrs = { classes(PetClinicStyles.formFooter) }) {
                        A(cancelHref, attrs = { classes(PetClinicStyles.btnSecondary) }) {
                            Text("Cancel")
                        }
                        Button(attrs = {
                            classes(PetClinicStyles.btnPrimary)
                            type(ButtonType.Submit)
                        }) {
                            Text(actionTitle)
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun FormTextField(
    fieldName: String,
    label: String,
    value: String,
    errors: List<String>,
    placeholderText: String = "",
    hint: String? = null,
    fullWidth: Boolean = false,
    autoFocusField: Boolean = false,
) {
    Div(attrs = {
        classes(PetClinicStyles.fieldGroup)
        if (fullWidth) classes(PetClinicStyles.fieldFull)
    }) {
        Label(forId = fieldName, attrs = { classes(PetClinicStyles.fieldLabel) }) {
            Text(label)
        }
        TextInput(value) {
            id(fieldName)
            name(fieldName)
            classes(PetClinicStyles.inputControl)
            fieldValidation(fieldName, errors, hint)
            if (placeholderText.isNotBlank()) placeholder(placeholderText)
            if (autoFocusField) autoFocus()
        }
        FieldErrors(fieldName, errors)
        if (errors.isEmpty() && !hint.isNullOrBlank()) {
            P(attrs = { id("$fieldName-hint"); classes(PetClinicStyles.fieldHint) }) { Text(hint) }
        }
    }
}

internal fun AttrsScope<*>.fieldValidation(field: String, errors: List<String>, hint: String? = null) {
    if (errors.isNotEmpty()) {
        classes(PetClinicStyles.inputInvalid)
        attr("aria-invalid", "true")
        attr("aria-describedby", "$field-error")
    } else if (!hint.isNullOrBlank()) {
        attr("aria-describedby", "$field-hint")
    }
}

@Composable
internal fun FieldErrors(field: String, errors: List<String>) {
    if (errors.isNotEmpty()) {
        P(attrs = { id("$field-error"); classes(PetClinicStyles.fieldError) }) {
            Text(errors.joinToString(" "))
        }
    }
}
