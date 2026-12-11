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
                    "https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600;700;800&family=Fraunces:opsz,wght@9..144,600;9..144,700&display=swap",
                )
            })
            Title { Text("$title — ${messages["layoutTitle"]}") }
            Style(PetClinicStyles)
        }
        Body {
            TopBar(activeNav, messages, currentPath)
            Main(attrs = { classes(PetClinicStyles.container) }) {
                content()
            }
            SiteFooter(messages)
        }
    }
}

@Composable
private fun TopBar(activeNav: NavSection, messages: Messages, currentPath: String) {
    Header(attrs = { classes(PetClinicStyles.topbar) }) {
        Div(attrs = { classes(PetClinicStyles.topbarInner) }) {
            A("/", attrs = { classes(PetClinicStyles.brand) }) {
                Img(
                    src = "/resources/images/petclinic-mark.svg",
                    alt = "",
                    attrs = { classes(PetClinicStyles.brandMark); attr("aria-hidden", "true") },
                )
                Text("PetClinic")
            }

            Nav(attrs = { classes(PetClinicStyles.nav); attr("aria-label", messages["menu"]) }) {
                NavItem("/", messages["home"], Icon.HOME, activeNav == NavSection.HOME)
                NavItem("/owners", messages["owners"], Icon.PEOPLE, activeNav == NavSection.OWNERS)
                NavItem("/vets.html", messages["vets"], Icon.STETHOSCOPE, activeNav == NavSection.VETS)
            }

            Div(attrs = { classes(PetClinicStyles.navActions) }) {
                LanguagePicker(messages, currentPath)
                A("/owners/new", attrs = { classes(PetClinicStyles.btnPrimary) }) {
                    IconView(Icon.PLUS)
                    Text(messages["addOwner"])
                }
            }
        }
    }
}

@Composable
private fun NavItem(href: String, label: String, icon: Icon, active: Boolean) {
    A(href, attrs = {
        classes(PetClinicStyles.navLink)
        if (active) attr("aria-current", "page")
    }) {
        IconView(icon)
        Text(label)
    }
}

@Composable
private fun SiteFooter(messages: Messages) {
    Footer(attrs = { classes(PetClinicStyles.siteFooter) }) {
        Div(attrs = { classes(PetClinicStyles.footerInner) }) {
            Div(attrs = { classes(PetClinicStyles.footerBrand) }) {
                Span { Text("Spring PetClinic") }
                Span(attrs = { classes(PetClinicStyles.footerTechBadge) }) {
                    Text("Spring MVC + Compose HTML")
                }
            }
            A("/oups") { Text(messages["error"]) }
        }
    }
}

enum class Icon(val file: String) {
    HOME("home"), SEARCH("search"), STETHOSCOPE("stethoscope"), PLUS("plus"),
    EDIT("edit"), CALENDAR("calendar"), BACK("back"), CHECK("check"), PAW("paw"),
    PEOPLE("people"), GLOBE("globe"), ARROW("arrow"), DOG("dog"), CAT("cat"), BIRD("bird"),
    HAMSTER("hamster"), SNAKE("snake"), LIZARD("lizard"),
}

private val LANGUAGES = listOf("en", "de", "es", "fa", "hi", "ja", "ko", "pt", "ru", "tr")

@Composable
private fun LanguagePicker(t: Messages, currentPath: String) {
    val separator = if (currentPath.contains("?")) "&" else "?"
    Button(attrs = {
        classes(PetClinicStyles.languageButton)
        attr("popovertarget", "languages")
        attr("aria-label", t["language"] + " (" + t.language + ")")
    }) {
        IconView(Icon.GLOBE)
        Span { Text(t.language.uppercase()) }
        IconView(Icon.BACK)
    }
    Ul(attrs = {
        id("languages")
        classes(PetClinicStyles.languages)
        attr("popover", "auto")
        attr("aria-label", t["language"])
    }) {
        LANGUAGES.forEach { code ->
            val locale = java.util.Locale.forLanguageTag(code)
            Li {
                A("$currentPath${separator}lang=$code", attrs = {
                    lang(code)
                    attr("hreflang", code)
                    if (code == t.language) attr("aria-current", "true")
                }) {
                    Text(locale.getDisplayLanguage(locale).replaceFirstChar { it.titlecase(locale) })
                    if (code == t.language) IconView(Icon.CHECK)
                }
            }
        }
    }
}

/** A monochrome icon drawn with a CSS mask, so it takes the color of the text around it. */
@Composable
fun IconView(icon: Icon) {
    Span(attrs = {
        classes(PetClinicStyles.icon)
        attr("aria-hidden", "true")
        attr("style", "--icon: url(/resources/images/icons/${icon.file}.svg)")
    })
}

fun petIcon(type: String?): Icon = when (type?.lowercase()) {
    "dog" -> Icon.DOG
    "cat" -> Icon.CAT
    "bird" -> Icon.BIRD
    "hamster" -> Icon.HAMSTER
    "snake" -> Icon.SNAKE
    "lizard" -> Icon.LIZARD
    else -> Icon.PAW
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
