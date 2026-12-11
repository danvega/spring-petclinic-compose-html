package org.springframework.samples.petclinic.view

import androidx.compose.runtime.Composable
import org.jetbrains.compose.web.css.Style
import org.jetbrains.compose.web.dom.*

enum class NavSection { HOME, OWNERS, VETS, ERROR }

@Composable
fun PetClinicDocument(
    title: String,
    activeNav: NavSection,
    messages: Messages,
    currentPath: String = "/",
    content: @Composable () -> Unit,
) {
    Html(attrs = { lang(messages.language) }) {
        Head {
            Meta(attrs = { attr("charset", "utf-8") })
            Meta(attrs = {
                attr("name", "viewport")
                attr("content", "width=device-width, initial-scale=1")
            })
            Link(attrs = {
                attr("rel", "icon")
                attr("type", "image/svg+xml")
                attr("href", "/resources/images/petclinic-mark.svg")
            })
            Link(attrs = {
                attr("rel", "preconnect")
                attr("href", "https://fonts.googleapis.com")
            })
            Link(attrs = {
                attr("rel", "preconnect")
                attr("href", "https://fonts.gstatic.com")
                attr("crossorigin", "")
            })
            Link(attrs = {
                attr("rel", "stylesheet")
                attr(
                    "href",
                    "https://fonts.googleapis.com/css2?family=Instrument+Serif:ital@0;1&family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap",
                )
            })
            Title { Text("$title — ${messages["layoutTitle"]}") }
            Style(PetClinicStyles)
        }
        Body {
            TopBar(activeNav, messages)
            Main(attrs = { classes(PetClinicStyles.container) }) {
                content()
            }
            SiteFooter(messages, currentPath)
        }
    }
}

@Composable
private fun TopBar(activeNav: NavSection, messages: Messages) {
    Header(attrs = { classes(PetClinicStyles.topbar) }) {
        Div(attrs = { classes(PetClinicStyles.topbarInner) }) {
            A("/", attrs = { classes(PetClinicStyles.brand) }) {
                Img(
                    src = "/resources/images/petclinic-mark.svg",
                    alt = "",
                    attrs = { classes(PetClinicStyles.brandMark); attr("aria-hidden", "true") },
                )
                Div(attrs = { classes(PetClinicStyles.brandText) }) {
                    Span(attrs = { classes(PetClinicStyles.brandTitle) }) { Text("Spring PetClinic") }
                    Span(attrs = { classes(PetClinicStyles.brandTag) }) { Text("Veterinary Care Studio") }
                }
            }

            Nav(attrs = { classes(PetClinicStyles.nav); attr("aria-label", "Primary navigation") }) {
                NavItem("/", messages["home"], activeNav == NavSection.HOME)
                NavItem("/owners/find", messages["findOwners"], activeNav == NavSection.OWNERS)
                NavItem("/vets.html", messages["vets"], activeNav == NavSection.VETS)
                NavItem("/oups", messages["error"], activeNav == NavSection.ERROR)
            }

            Div(attrs = { classes(PetClinicStyles.navActions) }) {
                A("/owners/new", attrs = { classes(PetClinicStyles.btnPrimary) }) {
                    Text("+ ${messages["addOwner"]}")
                }
            }
        }
    }
}

@Composable
private fun NavItem(href: String, label: String, active: Boolean) {
    A(href, attrs = {
        classes(PetClinicStyles.navLink)
        if (active) attr("aria-current", "page")
    }) {
        Text(label)
    }
}

@Composable
private fun SiteFooter(messages: Messages, currentPath: String) {
    val separator = if (currentPath.contains("?")) "&" else "?"
    val locales = listOf("en" to "EN", "es" to "ES", "de" to "DE", "pt" to "PT", "ja" to "JA", "ko" to "KO")
    Footer(attrs = { classes(PetClinicStyles.siteFooter) }) {
        Div(attrs = { classes(PetClinicStyles.footerInner) }) {
            Div(attrs = { classes(PetClinicStyles.footerBrand) }) {
                Span { Text("Spring PetClinic") }
                Span(attrs = { classes(PetClinicStyles.footerTechBadge) }) {
                    Text("Spring MVC + Compose HTML")
                }
            }
            Div(attrs = { classes(PetClinicStyles.localeBar); attr("aria-label", "Language") }) {
                locales.forEach { (code, label) ->
                    A("${currentPath}${separator}lang=$code", attrs = {
                        classes(PetClinicStyles.localeLink)
                        if (messages.language.equals(code, ignoreCase = true)) {
                            attr("aria-current", "true")
                        }
                    }) {
                        Text(label)
                    }
                }
            }
        }
    }
}

@Composable
fun Breadcrumbs(vararg items: Pair<String, String?>) {
    Nav(attrs = { classes(PetClinicStyles.breadcrumb); attr("aria-label", "Breadcrumb") }) {
        items.forEachIndexed { index, (label, href) ->
            if (index > 0) {
                Span(attrs = { attr("aria-hidden", "true") }) { Text("/") }
            }
            if (href != null) {
                A(href) { Text(label) }
            } else {
                Span { Text(label) }
            }
        }
    }
}

@Composable
fun PaginationControls(
    basePath: String,
    currentPage: Int,
    totalPages: Int,
    totalItems: Long,
    messages: Messages,
    extraQuery: String = "",
) {
    val suffix = if (extraQuery.isNotBlank()) "&$extraQuery" else ""
    fun pageUrl(p: Int) = "$basePath?page=$p$suffix"

    Div(attrs = { classes(PetClinicStyles.paginationBar) }) {
        Span {
            Text("${messages["pages"]}: $currentPage / $totalPages ($totalItems)")
        }
        if (totalPages > 1) {
            Nav(attrs = { classes(PetClinicStyles.paginationLinks); attr("aria-label", "Pagination") }) {
                if (currentPage > 1) {
                    A(pageUrl(1), attrs = { classes(PetClinicStyles.pageBtn); attr("title", messages["first"]) }) {
                        Text("«")
                    }
                    A(pageUrl(currentPage - 1), attrs = { classes(PetClinicStyles.pageBtn); attr("title", messages["previous"]) }) {
                        Text("‹")
                    }
                } else {
                    Span(attrs = { classes(PetClinicStyles.pageBtn, PetClinicStyles.pageBtnDisabled) }) { Text("«") }
                    Span(attrs = { classes(PetClinicStyles.pageBtn, PetClinicStyles.pageBtnDisabled) }) { Text("‹") }
                }

                for (i in 1..totalPages) {
                    if (i == currentPage) {
                        Span(attrs = {
                            classes(PetClinicStyles.pageBtn, PetClinicStyles.pageBtnActive)
                            attr("aria-current", "page")
                        }) {
                            Text(i.toString())
                        }
                    } else {
                        A(pageUrl(i), attrs = { classes(PetClinicStyles.pageBtn) }) {
                            Text(i.toString())
                        }
                    }
                }

                if (currentPage < totalPages) {
                    A(pageUrl(currentPage + 1), attrs = { classes(PetClinicStyles.pageBtn); attr("title", messages["next"]) }) {
                        Text("›")
                    }
                    A(pageUrl(totalPages), attrs = { classes(PetClinicStyles.pageBtn); attr("title", messages["last"]) }) {
                        Text("»")
                    }
                } else {
                    Span(attrs = { classes(PetClinicStyles.pageBtn, PetClinicStyles.pageBtnDisabled) }) { Text("›") }
                    Span(attrs = { classes(PetClinicStyles.pageBtn, PetClinicStyles.pageBtnDisabled) }) { Text("»") }
                }
            }
        }
    }
}

fun initials(firstName: String?, lastName: String?): String {
    val first = firstName?.trim()?.firstOrNull()?.uppercaseChar()?.toString() ?: ""
    val last = lastName?.trim()?.firstOrNull()?.uppercaseChar()?.toString() ?: ""
    return (first + last).ifBlank { "?" }
}

fun petEmoji(typeName: String?): String = when (typeName?.lowercase()) {
    "cat" -> "🐱"
    "dog" -> "🐶"
    "lizard" -> "🦎"
    "snake" -> "🐍"
    "bird" -> "🐦"
    "hamster" -> "🐹"
    else -> "🐾"
}
