package org.springframework.samples.petclinic.view

import org.jetbrains.compose.web.css.*

/**
 * Modern "Botanical Clinic" design system for Spring PetClinic, authored as a typed Compose HTML StyleSheet.
 */
object PetClinicStyles : StyleSheet(usePrefix = false) {
    private val bg = Color("#FAFAF6")
    private val surface = Color("#ffffff")
    private val surfaceSoft = Color("#F2F5EF")
    private val ink = Color("#183B32")
    private val inkSoft = Color("#365448")
    private val muted = Color("#546760")
    private val border = Color("#DFE5DE")
    private val borderStrong = Color("#BECFC5")
    private val primary = Color("#117252")
    private val primaryHover = Color("#115B45")
    private val primarySoft = Color("#E0F1E5")
    private val primaryBorder = Color("#c4dfd3")
    private val accent = Color("#994329")
    private val accentSoft = Color("#fdf1ea")
    private val danger = Color("#b43b2c")
    private val dangerSoft = Color("#fef2f0")
    private val dangerBorder = Color("#f2c2bc")

    private const val sans = "'DM Sans', system-ui, sans-serif"
    private const val display = "'Fraunces', Georgia, serif"

    // Navigation
    val topbar by style {
        background(surface.toString()); property("border-bottom", "1px solid $border")
    }
    val topbarInner by style {
        display(DisplayStyle.Flex); alignItems(AlignItems.Center); justifyContent(JustifyContent.SpaceBetween)
        gap(20.px); minHeight(82.px)
    }
    val brand by style {
        flexShrink(0); display(DisplayStyle.Flex); alignItems(AlignItems.Center); gap(9.px)
        color(ink); textDecoration("none"); font("800 27px/1 $sans"); letterSpacing((-0.055).em)
    }
    val nav by style {
        display(DisplayStyle.Flex); gap(32.px)
    }
    val navLink by style {
        display(DisplayStyle.Flex); alignItems(AlignItems.Center); gap(9.px); padding(8.px, 3.px)
        color(muted); textDecoration("none"); fontWeight(600); minHeight(82.px)
        property("border-bottom", "3px solid transparent")
    }
    val navActions by style { display(DisplayStyle.Flex); alignItems(AlignItems.Center); gap(24.px) }
    val languageButton by style {
        display(DisplayStyle.Flex); alignItems(AlignItems.Center); gap(6.px); padding(8.px, 0.px)
        font("600 14px $sans"); color(ink); background("transparent"); border(0.px)
        cursor("pointer"); property("anchor-name", "--language-button")
    }
    val languages by style {
        listStyle("none"); padding(6.px); width(182.px); maxHeight(70.vh)
        background(surface.toString()); border(1.px, LineStyle.Solid, border); borderRadius(14.px)
        property("box-shadow", "0 8px 32px #163b3026")
    }
    val brandMark by style { width(38.px); height(38.px) }
    val container by style { property("flex", "1"); padding(36.px, 0.px, 56.px) }
    val icon by style {
        display(DisplayStyle.InlineBlock); width(18.px); height(18.px); flexShrink(0)
        background("currentColor")
        property("-webkit-mask", "var(--icon) center / contain no-repeat")
        property("mask", "var(--icon) center / contain no-repeat")
    }
    val siteFooter by style {
        property("border-top", "1px solid $border")
        background("rgba(255, 255, 255, 0.65)")
        marginTop(32.px)
    }
    val footerInner by style {
        property("margin", "0 auto")
        padding(24.px, 0.px)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(16.px)
        color(muted)
        fontSize(13.px)
    }
    val footerBrand by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(10.px)
    }
    val footerTechBadge by style {
        display(DisplayStyle.InlineBlock)
        padding(3.px, 9.px)
        borderRadius(999.px)
        background(primarySoft.toString())
        color(primary)
        fontSize(11.px)
        fontWeight(600)
        letterSpacing(0.02.em)
    }
    // Typography & headers
    val eyebrow by style {
        margin(0.px, 0.px, 8.px)
        color(primary)
        fontSize(12.px)
        fontWeight(700)
        letterSpacing(0.1.em)
        property("text-transform", "uppercase")
    }
    val pageHeader by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(16.px)
        marginBottom(28.px)
    }
    val pageTitle by style {
        margin(0.px)
        color(ink)
        font("600 44px/1.05 $display")
        letterSpacing((-0.02).em)
    }
    val pageSubtitle by style {
        margin(8.px, 0.px, 0.px)
        color(muted)
        fontSize(15.px)
        lineHeight("1.5")
    }
    val sectionTitle by style {
        margin(0.px, 0.px, 16.px)
        color(ink)
        font("600 30px/1.15 $display")
        letterSpacing((-0.015).em)
    }
    val breadcrumb by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(8.px)
        marginBottom(16.px)
        fontSize(13.px)
        color(muted)
    }

    // Buttons
    val btnPrimary by style {
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        gap(8.px)
        padding(10.px, 18.px)
        border(1.px, LineStyle.Solid, primary)
        borderRadius(10.px)
        background(primary.toString())
        color(Color("#ffffff"))
        property("font-family", sans)
        fontSize(14.px)
        fontWeight(600)
        property("text-align", "center")
        textDecoration("none")
        cursor("pointer")
        property("transition", "background-color .15s, transform .1s, box-shadow .15s")
        minHeight(44.px)
    }
    val btnSecondary by style {
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        gap(8.px)
        padding(10.px, 18.px)
        border(1.px, LineStyle.Solid, borderStrong)
        borderRadius(10.px)
        background(surface.toString())
        color(ink)
        property("font-family", sans)
        fontSize(14.px)
        fontWeight(600)
        property("text-align", "center")
        textDecoration("none")
        cursor("pointer")
        property("transition", "background-color .15s, border-color .15s")
    }
    val btnSoft by style {
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        gap(6.px)
        padding(7.px, 13.px)
        border(1.px, LineStyle.Solid, primaryBorder)
        borderRadius(8.px)
        background(primarySoft.toString())
        color(primary)
        property("font-family", sans)
        fontSize(13.px)
        fontWeight(600)
        property("text-align", "center")
        textDecoration("none")
        cursor("pointer")
        property("transition", "background-color .15s")
    }
    val btnGhost by style {
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        gap(6.px)
        padding(7.px, 12.px)
        border(1.px, LineStyle.Solid, border)
        borderRadius(8.px)
        background("transparent")
        color(inkSoft)
        property("font-family", sans)
        fontSize(13.px)
        fontWeight(500)
        property("text-align", "center")
        textDecoration("none")
        cursor("pointer")
        property("transition", "background-color .15s, color .15s")
    }
    val buttonRow by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        flexWrap(FlexWrap.Wrap)
        gap(10.px)
    }

    // Cards & surfaces
    val card by style {
        background(surface.toString())
        border(1.px, LineStyle.Solid, border)
        borderRadius(18.px)
        overflow("hidden")
    }
    val cardBody by style {
        padding(28.px)
    }
    val formCard by style {
        maxWidth(680.px)
        property("margin", "0 auto")
    }

    // Hero (Welcome Page)
    val hero by style {
        display(DisplayStyle.Grid); gridTemplateColumns("55% 45%"); alignItems(AlignItems.Center)
        borderRadius(26.px); overflow("hidden"); background(primarySoft.toString())
    }
    val heroCopy by style { property("padding", "clamp(32px, 4vw, 56px) 16px clamp(32px, 4vw, 56px) clamp(28px, 4vw, 56px)") }
    val heroTitle by style {
        margin(0.px); font("600 clamp(36px, 4.1vw, 54px)/1.12 $display"); letterSpacing((-0.045).em)
        property("text-wrap", "balance")
    }
    val lead by style { margin(12.px, 0.px, 28.px); color(Color("#3B574E")); fontSize(18.px) }
    val heroImage by style {
        display(DisplayStyle.Block); width(97.percent); property("height", "auto"); property("align-self", "end")
        marginTop(24.px); marginBottom((-5).px)
    }
    val search by style {
        display(DisplayStyle.Flex); alignItems(AlignItems.Center); gap(10.px); maxWidth(506.px); padding(6.px, 6.px, 6.px, 18.px)
        background(surface.toString()); border(1.px, LineStyle.Solid, Color("#CFDDD5")); borderRadius(16.px)
        property("box-shadow", "0 4px 10px #16402d09")
    }
    val searchInput by style {
        property("flex", "1"); minWidth(0.px); padding(10.px, 0.px); border(0.px); background("transparent")
        color(ink); font("16px $sans")
    }
    val recentHeader by style {
        display(DisplayStyle.Flex); alignItems(AlignItems.Center); justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap); gap(8.px); margin(36.px, 0.px, 18.px)
    }
    val viewAll by style {
        display(DisplayStyle.Flex); gap(8.px); alignItems(AlignItems.Center); fontSize(15.px)
        color(primary); textDecoration("none"); fontWeight(700)
    }

    val statsStrip by style {
        display(DisplayStyle.Flex)
        flexWrap(FlexWrap.Wrap)
        gap(4.px, 22.px)
        marginTop(20.px)
        color(inkSoft)
        fontSize(14.px)
    }

    // Alerts
    val alertSuccess by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(10.px)
        padding(14.px, 18.px)
        marginBottom(20.px)
        borderRadius(12.px)
        background(primarySoft.toString())
        border(1.px, LineStyle.Solid, primaryBorder)
        color(primaryHover)
        fontSize(14.px)
        fontWeight(500)
    }
    val alertDanger by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(10.px)
        padding(14.px, 18.px)
        marginBottom(20.px)
        borderRadius(12.px)
        background(dangerSoft.toString())
        border(1.px, LineStyle.Solid, dangerBorder)
        color(danger)
        fontSize(14.px)
        fontWeight(500)
    }

    // Tables & Data lists
    val tableWrap by style {
        property("overflow-x", "auto")
    }
    val dataTable by style {
        width(100.percent)
        property("border-collapse", "collapse")
        fontSize(15.px)
    }
    val ownerCell by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(12.px)
    }
    val avatar by style {
        width(36.px)
        height(36.px)
        borderRadius(50.percent)
        background(primarySoft.toString())
        color(primary)
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        fontSize(13.px)
        fontWeight(700)
        property("flex-shrink", "0")
    }
    val avatarLarge by style {
        width(60.px)
        height(60.px)
        borderRadius(18.px)
        background("linear-gradient(135deg, #257a5e, #18513e)")
        color(Color("#ffffff"))
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        font("600 26px/1 $display")
        property("flex-shrink", "0")
        property("box-shadow", "0 8px 20px rgba(31, 107, 82, 0.22)")
    }
    val ownerLink by style {
        display(DisplayStyle.Flex); alignItems(AlignItems.Center); color(ink)
        fontWeight(700); textDecoration("none"); fontSize(16.px)
    }
    val tabular by style {
        property("font-variant-numeric", "tabular-nums")
    }
    val pillList by style {
        display(DisplayStyle.Flex)
        flexWrap(FlexWrap.Wrap)
        gap(6.px)
    }
    val pill by style {
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        gap(5.px)
        padding(4.px, 10.px)
        borderRadius(999.px)
        background(surfaceSoft.toString())
        border(1.px, LineStyle.Solid, border)
        color(inkSoft)
        fontSize(12.px)
        fontWeight(600)
    }
    val pillPrimary by style {
        background(primarySoft.toString())
        property("border-color", primaryBorder)
        color(primary)
    }
    val pillWarm by style {
        background(accentSoft.toString())
        property("border-color", "#f2d2be")
        color(accent)
    }
    val pillMuted by style {
        background("#f3f4f2")
        property("border-color", "#e2e5e2")
        color(muted)
    }

    // Pagination
    val paginationBar by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(12.px)
        padding(16.px, 22.px)
        property("border-top", "1px solid $border")
        background("#F2F5EF")
        fontSize(13.px)
        color(muted)
    }
    val paginationLinks by style {
        flexWrap(FlexWrap.Wrap)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(6.px)
    }
    val pageBtn by style {
        property("display", "inline-flex")
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        minWidth(34.px)
        height(34.px)
        padding(0.px, 10.px)
        borderRadius(8.px)
        border(1.px, LineStyle.Solid, border)
        background(surface.toString())
        color(inkSoft)
        textDecoration("none")
        fontSize(13.px)
        fontWeight(600)
        property("transition", "background-color .15s, border-color .15s")
    }
    val pageBtnActive by style {
        background(primary.toString())
        property("border-color", primary)
        color(Color("#ffffff"))
    }
    val pageBtnDisabled by style {
        opacity(0.45)
        background("transparent")
    }

    // Owner Details & Pet Cards
    val ownerProfileHeader by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(20.px)
        padding(28.px)
        property("border-bottom", "1px solid $border")
        background("linear-gradient(135deg, #ffffff 0%, #f8fbf9 100%)")
    }
    val ownerIdentity by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(18.px)
    }
    val infoGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(3, minmax(0, 1fr))")
        gap(20.px)
        padding(22.px, 28.px)
        margin(0.px)
    }
    val infoItem by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(4.px)
    }
    val petsGrid by style { display(DisplayStyle.Grid); gap(20.px) }
    val petCard by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("232px minmax(0, 1fr) auto")
        background(surface.toString())
        border(1.px, LineStyle.Solid, border)
        borderRadius(18.px)
        overflow("hidden")
    }
    val petCardHeader by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        gap(6.px)
        padding(22.px)
        background(primarySoft.toString())
        textAlign("center")
        property("text-transform", "capitalize")
    }
    val petMeta by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(12.px)
    }
    val petEmoji by style {
        width(44.px)
        height(44.px)
        borderRadius(13.px)
        background(primarySoft.toString())
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        fontSize(22.px)
        property("flex-shrink", "0")
    }
    val petName by style { margin(0.px); font("600 26px/1.15 $display"); property("text-transform", "none") }
    val petSub by style {
        margin(3.px, 0.px, 0.px)
        color(muted)
        fontSize(13.px)
    }
    val petCardBody by style { padding(22.px, 28.px); property("align-self", "center") }
    val visitList by style {
        margin(0.px)
        padding(0.px, 0.px, 0.px, 22.px)
        listStyle("none")
        property("border-left", "2px solid $border")
    }
    val visitItem by style { position(Position.Relative); paddingBottom(16.px) }
    val visitDate by style { display(DisplayStyle.Block); fontWeight(700); fontSize(14.px) }
    val visitDesc by style { color(muted) }
    val emptyNote by style {
        margin(0.px)
        padding(18.px, 12.px)
        color(muted)
        fontSize(14.px)
        textAlign("center")
        background("#faf9f6")
        borderRadius(10.px)
        border(1.px, LineStyle.Dashed, borderStrong)
    }
    val petCardFooter by style {
        display(DisplayStyle.Flex)
        flexWrap(FlexWrap.Wrap)
        alignItems(AlignItems.Center)
        gap(10.px)
        padding(20.px)
    }

    // Forms
    val formGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(2, minmax(0, 1fr))")
        gap(18.px)
    }
    val fieldFull by style {
        gridColumn("1 / -1")
    }
    val fieldGroup by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(6.px)
    }
    val fieldLabel by style {
        fontSize(13.px)
        fontWeight(600)
        color(inkSoft)
    }
    val inputControl by style {
        width(100.percent)
        padding(11.px, 14.px)
        border(1.px, LineStyle.Solid, borderStrong)
        borderRadius(10.px)
        background(surface.toString())
        color(ink)
        property("font-family", sans)
        fontSize(15.px)
        property("transition", "border-color .15s, box-shadow .15s")
    }
    val inputInvalid by style {
        property("border-color", danger)
        background(dangerSoft.toString())
    }
    val fieldError by style {
        margin(2.px, 0.px, 0.px)
        color(danger)
        fontSize(13.px)
        fontWeight(500)
    }
    val fieldHint by style {
        margin(2.px, 0.px, 0.px)
        color(muted)
        fontSize(12.px)
    }
    val formFooter by style {
        flexWrap(FlexWrap.Wrap)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.FlexEnd)
        gap(10.px)
        marginTop(26.px)
        paddingTop(20.px)
        property("border-top", "1px solid $border")
    }
    val contextBanner by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(12.px)
        padding(16.px, 20.px)
        marginBottom(22.px)
        borderRadius(14.px)
        background(surfaceSoft.toString())
        border(1.px, LineStyle.Solid, border)
    }

    // Vets grid
    val vetsGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(2, minmax(0, 1fr))")
        gap(18.px)
        padding(22.px)
    }
    val vetCard by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(16.px)
        padding(20.px)
        borderRadius(14.px)
        border(1.px, LineStyle.Solid, border)
        background("#F2F5EF")
        property("transition", "border-color .15s, background-color .15s")
    }
    val vetAvatar by style {
        width(52.px)
        height(52.px)
        borderRadius(15.px)
        background("linear-gradient(135deg, #e2f1ea, #d0e7dc)")
        color(primary)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        font("600 22px/1 $display")
        property("flex-shrink", "0")
    }
    val vetName by style {
        margin(0.px, 0.px, 8.px)
        fontSize(17.px)
        fontWeight(700)
        color(ink)
    }

    // Error page
    val errorCard by style {
        maxWidth(580.px)
        property("margin", "32px auto")
        textAlign("center")
        padding(42.px, 32.px)
    }
    val errorImage by style {
        width(180.px)
        property("height", "auto")
        marginBottom(18.px)
        property("mix-blend-mode", "multiply")
    }
    val errorCodeBadge by style {
        display(DisplayStyle.InlineBlock)
        padding(5.px, 12.px)
        borderRadius(999.px)
        background(dangerSoft.toString())
        border(1.px, LineStyle.Solid, dangerBorder)
        color(danger)
        fontSize(12.px)
        fontWeight(700)
        letterSpacing(0.08.em)
        marginBottom(14.px)
    }
    val errorDetail by style {
        margin(14.px, 0.px, 24.px)
        padding(12.px, 16.px)
        borderRadius(10.px)
        background(surfaceSoft.toString())
        color(inkSoft)
        fontSize(13.px)
        property("font-family", "ui-monospace, SFMono-Regular, Menlo, Monaco, Consolas, monospace")
        property("overflow-wrap", "anywhere")
    }

    init {
        "*" style { boxSizing("border-box") }
        "body" style {
            margin(0.px)
            minHeight(100.vh)
            display(DisplayStyle.Flex)
            flexDirection(FlexDirection.Column)
            color(ink)
            property("font-family", sans)
            background(bg.toString())
            lineHeight("1.55")
            property("-webkit-font-smoothing", "antialiased")
        }
        "a" style { color(primaryHover) }
        ":focus-visible" style { outline("3px solid #DE9D29"); property("outline-offset", "2px") }
        ".$topbarInner, .$container, .$footerInner" style {
            property("width", "min(1160px, 91%)"); property("margin-inline", "auto")
            property("overflow-wrap", "anywhere")
        }
        ".$navLink:hover, .$languageButton:hover" style { color(primary) }
        ".$navLink[aria-current=page]" style {
            color(primary); property("border-bottom-color", "$primary")
        }
        ".$languageButton .$icon:last-child" style { width(14.px); height(14.px); property("transform", "rotate(-90deg)") }
        ".$languages" style {
            property("position-anchor", "--language-button"); property("inset", "60px 5vw auto auto")
            property("top", "anchor(bottom)"); property("right", "min(anchor(right), 100vw - 194px)")
            property("margin", "8px 0 0")
        }
        ".$languages a" style {
            display(DisplayStyle.Flex); justifyContent(JustifyContent.SpaceBetween); alignItems(AlignItems.Center)
            padding(7.px, 12.px); borderRadius(8.px); color(ink); textDecoration("none")
        }
        ".$languages a:hover, .$languages a[aria-current]" style { background(primarySoft.toString()) }
        ".$recentHeader .$sectionTitle" style { margin(0.px) }
        ".$viewAll:hover" style { textDecoration("underline") }
        ".$search > .$icon" style { color(muted); width(21.px); height(21.px) }
        ".$search .$btnPrimary .$icon" style { display(DisplayStyle.None) }
        ".$pageHeader .$search" style { width(420.px); maxWidth(100.percent) }
        ".${breadcrumb} a" style {
            color(muted)
            textDecoration("none")
        }
        ".${breadcrumb} a:hover" style {
            color(primary)
            textDecoration("underline")
        }
        ".${btnPrimary}:hover" style {
            background(primaryHover.toString())
            property("border-color", primaryHover)
        }
        ".${btnSecondary}:hover" style {
            background(surfaceSoft.toString())
            property("border-color", "#c0b8ac")
        }
        ".${btnSoft}:hover" style {
            background("#d8ece3")
        }
        ".${btnGhost}:hover" style {
            background(surfaceSoft.toString())
            color(ink)
        }
        ".${vetCard}:hover" style {
            property("border-color", primaryBorder)
            background("#ffffff")
        }
        ".$search:focus-within" style {
            property("border-color", primary); property("box-shadow", "0 0 0 3px rgb(46 125 111 / 0.18)")
        }
        ".$searchInput:focus" style { outline("none") }
        ".$searchInput::placeholder" style { color(Color("#687971")) }

        ".${inputControl}:focus" style {
            outline("none")
            property("border-color", primary)
            property("box-shadow", "0 0 0 3px rgba(31, 107, 82, 0.14)")
        }
        ".$dataTable th" style {
            padding(14.px, 24.px); textAlign("left"); fontSize(12.px); fontWeight(700); color(muted)
            background("#F2F5EF"); letterSpacing(0.075.em); property("text-transform", "uppercase")
            property("border-bottom", "1px solid $border")
        }
        ".$dataTable td" style {
            padding(13.px, 24.px); property("border-bottom", "1px solid #E7EDEB"); property("vertical-align", "middle")
        }
        ".$dataTable tbody tr:last-child td" style { property("border-bottom", "0") }
        ".$dataTable tbody tr:hover" style { background("#F6F9F8") }
        ".$dataTable tr" style { position(Position.Relative) }
        ".$dataTable td:last-child" style { paddingRight(56.px); property("white-space", "nowrap") }
        ".$ownerLink::after" style { property("content", "''"); position(Position.Absolute); property("inset", "0") }
        ".$ownerLink .$icon" style {
            position(Position.Absolute); right(22.px); top(50.percent); color(muted)
            property("transform", "translateY(-50%) rotate(180deg)")
        }
        ".$dataTable tr:nth-child(5n+1) .$avatar" style { background("#FBE6CD"); color(Color("#89501E")) }
        ".$dataTable tr:nth-child(5n+2) .$avatar" style { background("#EAE5FC"); color(Color("#59418C")) }
        ".$dataTable tr:nth-child(5n+3) .$avatar" style { background("#DBEAF7"); color(Color("#315A80")) }
        ".$dataTable tr:nth-child(5n+4) .$avatar" style { background("#F9DFDC"); color(Color("#924639")) }
        ".$pill .$icon" style { width(16.px); height(16.px) }
        ".$dataTable .$pill" style { margin(2.px, 6.px, 2.px, 0.px); border(0.px); background("#F2F5EF"); color(Color("#365448")); fontWeight(600); fontSize(14.px) }
        ".$ownerLink:hover" style { color(primaryHover); textDecoration("underline") }
        ".$ownerLink .$avatar" style { marginRight(12.px) }
        ".$petCardHeader .$icon" style { width(36.px); height(36.px); color(primary) }
        ".$visitItem::before" style {
            property("content", "''")
            position(Position.Absolute)
            top(5.px)
            left((-29).px)
            width(12.px)
            height(12.px)
            borderRadius(50.percent)
            background(primary.toString())
        }
        ".$visitItem:last-child" style { paddingBottom(0.px) }
        ".${pageBtn}:hover:not(.${pageBtnActive}):not(.${pageBtnDisabled})" style {
            background(surfaceSoft.toString())
            property("border-color", borderStrong)
        }
        ".${infoGrid} dt" style {
            fontSize(11.px)
            fontWeight(700)
            letterSpacing(0.08.em)
            property("text-transform", "uppercase")
            color(muted)
        }
        ".${infoGrid} dd" style {
            margin(0.px)
            fontSize(15.px)
            fontWeight(500)
            color(ink)
        }
        ".${errorCard} h2" style {
            margin(0.px, 0.px, 10.px)
            font("600 38px/1.1 $display")
            color(ink)
        }
        ".${errorCard} p" style {
            margin(0.px, 0.px, 12.px)
            color(inkSoft)
            fontSize(15.px)
            lineHeight("1.55")
        }
        media("(max-width: 1000px)") {
            ".$nav" style { gap(14.px) }
            ".$navActions" style { gap(14.px) }
            ".$navLink .$icon" style { display(DisplayStyle.None) }
            ".$dataTable th, .$dataTable td" style { padding(14.px, 12.px) }
            ".$heroCopy" style { padding(32.px, 14.px, 32.px, 24.px) }
            ".$lead" style { fontSize(16.px) }
        }
        media("(max-width: 930px)") {
            ".$topbarInner" style { flexWrap(FlexWrap.Wrap); gap(4.px); paddingTop(14.px) }
            ".$topbarInner nav" style { property("order", "1"); width(100.percent) }
            ".$nav" style { justifyContent(JustifyContent.SpaceAround) }
            ".$navLink" style { minHeight(50.px); fontSize(15.px) }
            ".$navLink .$icon" style { display(DisplayStyle.Block) }
            ".$container" style { padding(24.px, 0.px, 40.px) }
        }
        media("(max-width: 820px)") {
            ".$vetsGrid, .$petCard" style { gridTemplateColumns("minmax(0, 1fr)") }
            ".$petCardFooter" style { paddingTop(0.px) }
            ".$hero" style { gridTemplateColumns("minmax(0, 1fr)") }
            ".$heroCopy" style { padding(28.px, 24.px, 0.px) }
            ".$heroImage" style { maxWidth(360.px); property("margin-inline", "auto") }
            ".$dataTable, .$dataTable tbody, .$dataTable td" style { display(DisplayStyle.Block) }
            ".$dataTable thead" style {
                position(Position.Absolute); width(1.px); height(1.px); overflow("hidden"); property("clip", "rect(0 0 0 0)")
            }
            ".$dataTable tr" style {
                display(DisplayStyle.Flex); flexWrap(FlexWrap.Wrap); padding(16.px, 44.px, 16.px, 18.px)
                alignItems(AlignItems.Center); gap(5.px, 14.px)
            }
            ".$dataTable tr + tr" style { property("border-top", "1px solid $border") }
            ".$dataTable td, .$dataTable td:last-child" style {
                padding(0.px); property("border-bottom", "0"); color(muted); fontSize(14.px)
            }
            ".$dataTable td:first-child" style { width(100.percent) }
            ".$dataTable td:nth-child(2)" style { property("order", "1"); width(100.percent) }
            ".$ownerLink .$icon" style { right(14.px) }
        }
        media("(max-width: 640px)") {
            ".$brand" style { fontSize(22.px); gap(6.px) }
            ".$brandMark" style { width(30.px); height(30.px) }
            ".$navLink .$icon, .$languageButton span:last-child, .$languageButton span:nth-child(2)" style { display(DisplayStyle.None) }
            ".$navActions" style { property("max-width", "calc(100% - 130px)") }
            ".$navActions .$btnPrimary" style { padding(10.px, 12.px); fontSize(14.px); gap(4.px) }
            ".$statsStrip" style { gap(4.px, 12.px); fontSize(13.px) }
            ".$vetsGrid" style { padding(14.px) }
            ".$footerBrand" style { flexWrap(FlexWrap.Wrap) }
            ".$petCardBody" style { padding(20.px) }
            ".$hero" style { borderRadius(20.px) }
            ".$heroTitle" style { fontSize(32.px) }
            ".$lead" style { margin(10.px, 0.px, 20.px) }
            ".$search" style { paddingLeft(10.px); gap(6.px) }
            ".$search .$btnPrimary" style { padding(12.px, 10.px); fontSize(14.px) }
            ".$heroCopy" style { padding(24.px, 16.px, 0.px) }
            ".$recentHeader" style { margin(24.px, 0.px, 14.px) }
            ".$sectionTitle" style { fontSize(23.px) }
            ".$viewAll" style { fontSize(14.px); gap(4.px) }
            ".$formGrid, .$infoGrid" style { gridTemplateColumns("minmax(0, 1fr)") }
            ".$cardBody" style { padding(20.px) }
            ".$pageTitle" style { fontSize(32.px) }
        }
        media("(max-width: 500px)") {
            ".$search > .$icon, .$search .$btnPrimary span:last-child" style { display(DisplayStyle.None) }
            ".$search .$btnPrimary .$icon" style { display(DisplayStyle.Block); width(20.px); height(20.px) }
            ".$search .$btnPrimary" style { padding(11.px) }
            ".$search" style { paddingLeft(14.px) }
            ".$nav" style { gap(6.px) }
        }
        media("(prefers-reduced-motion: reduce)") {
            "*" style { property("transition", "none") }
        }
    }
}
