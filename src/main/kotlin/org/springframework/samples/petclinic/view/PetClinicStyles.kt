package org.springframework.samples.petclinic.view

import org.jetbrains.compose.web.css.*

/**
 * Modern "Botanical Clinic" design system for Spring PetClinic, authored as a typed Compose HTML StyleSheet.
 */
object PetClinicStyles : StyleSheet(usePrefix = false) {
    private val bg = Color("#faf8f4")
    private val surface = Color("#ffffff")
    private val surfaceSoft = Color("#f4f1ea")
    private val ink = Color("#182420")
    private val inkSoft = Color("#42524c")
    private val muted = Color("#6c7a74")
    private val border = Color("#e6e1d7")
    private val borderStrong = Color("#d2cbc0")
    private val primary = Color("#1f6b52")
    private val primaryHover = Color("#17523f")
    private val primarySoft = Color("#e8f3ee")
    private val primaryBorder = Color("#c4dfd3")
    private val accent = Color("#c86d44")
    private val accentSoft = Color("#fdf1ea")
    private val danger = Color("#b43b2c")
    private val dangerSoft = Color("#fef2f0")
    private val dangerBorder = Color("#f2c2bc")

    private const val sans = "'Plus Jakarta Sans', system-ui, -apple-system, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif"
    private const val display = "'Instrument Serif', Georgia, 'Iowan Old Style', 'Palatino Linotype', serif"

    // Layout shell
    val topbar by style {
        position(Position.Sticky)
        top(0.px)
        property("z-index", "40")
        background("rgba(250, 248, 244, 0.86)")
        property("backdrop-filter", "blur(14px)")
        property("-webkit-backdrop-filter", "blur(14px)")
        property("border-bottom", "1px solid $border")
    }
    val topbarInner by style {
        maxWidth(1080.px)
        property("margin", "0 auto")
        padding(14.px, 24.px)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        gap(20.px)
    }
    val brand by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(11.px)
        textDecoration("none")
        color(ink)
    }
    val brandMark by style {
        width(36.px)
        height(36.px)
        borderRadius(11.px)
        background("linear-gradient(135deg, #257a5e, #18513e)")
        color(Color("#ffffff"))
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        font("400 22px/1 $display")
        property("box-shadow", "0 6px 14px rgba(31, 107, 82, 0.24)")
    }
    val brandText by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
    }
    val brandTitle by style {
        fontSize(16.px)
        fontWeight(700)
        letterSpacing((-0.02).em)
        lineHeight("1.1")
    }
    val brandTag by style {
        fontSize(11.px)
        color(muted)
        fontWeight(500)
        letterSpacing(0.03.em)
    }
    val nav by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(6.px)
    }
    val navLink by style {
        padding(8.px, 14.px)
        borderRadius(999.px)
        color(inkSoft)
        textDecoration("none")
        fontSize(14.px)
        fontWeight(500)
        whiteSpace("nowrap")
        property("transition", "background-color .15s, color .15s")
    }
    val navActions by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(10.px)
    }

    val container by style {
        width(100.percent)
        maxWidth(1080.px)
        property("flex", "1")
        property("margin", "0 auto")
        padding(36.px, 24.px, 56.px)
    }

    val siteFooter by style {
        property("border-top", "1px solid $border")
        background("rgba(255, 255, 255, 0.65)")
        marginTop(32.px)
    }
    val footerInner by style {
        maxWidth(1080.px)
        property("margin", "0 auto")
        padding(24.px, 24.px)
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
    val localeBar by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(6.px)
    }
    val localeLink by style {
        padding(4.px, 8.px)
        borderRadius(6.px)
        color(muted)
        textDecoration("none")
        fontSize(12.px)
        fontWeight(600)
        property("transition", "background-color .15s, color .15s")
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
        alignItems(AlignItems.FlexEnd)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(16.px)
        marginBottom(28.px)
    }
    val pageTitle by style {
        margin(0.px)
        color(ink)
        font("400 44px/1.05 $display")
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
        font("400 30px/1.15 $display")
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
        whiteSpace("nowrap")
        property("flex-shrink", "0")
        textDecoration("none")
        cursor("pointer")
        property("transition", "background-color .15s, transform .1s, box-shadow .15s")
        property("box-shadow", "0 2px 6px rgba(31, 107, 82, 0.22)")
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
        whiteSpace("nowrap")
        property("flex-shrink", "0")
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
        whiteSpace("nowrap")
        property("flex-shrink", "0")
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
        whiteSpace("nowrap")
        property("flex-shrink", "0")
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
        property("box-shadow", "0 1px 2px rgba(24, 36, 32, 0.04), 0 12px 32px rgba(24, 36, 32, 0.05)")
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
        display(DisplayStyle.Grid)
        gridTemplateColumns("1.15fr 0.85fr")
        gap(36.px)
        alignItems(AlignItems.Center)
        padding(42.px)
        background("linear-gradient(135deg, #ffffff 0%, #f5faf7 100%)")
        border(1.px, LineStyle.Solid, border)
        borderRadius(24.px)
        property("box-shadow", "0 20px 56px rgba(24, 36, 32, 0.07)")
        marginBottom(32.px)
    }
    val heroTitle by style {
        margin(0.px, 0.px, 14.px)
        color(ink)
        font("400 clamp(44px, 5.2vw, 62px)/1.02 $display")
        letterSpacing((-0.025).em)
    }
    val heroLead by style {
        margin(0.px, 0.px, 24.px)
        color(inkSoft)
        fontSize(16.px)
        lineHeight("1.6")
        maxWidth(480.px)
    }
    val heroSearchForm by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Stretch)
        gap(8.px)
        padding(6.px)
        background(surface.toString())
        border(1.px, LineStyle.Solid, borderStrong)
        borderRadius(14.px)
        property("box-shadow", "0 6px 20px rgba(24, 36, 32, 0.06)")
        marginBottom(20.px)
        maxWidth(480.px)
    }
    val heroSearchInput by style {
        property("flex", "1")
        minWidth(0.px)
        padding(10.px, 14.px)
        border(0.px)
        background("transparent")
        color(ink)
        property("font-family", sans)
        fontSize(15.px)
    }
    val heroVisual by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(14.px)
    }
    val heroImageFrame by style {
        background("radial-gradient(circle at 50% 45%, #edf6f1, #f6f3ec)")
        border(1.px, LineStyle.Solid, border)
        borderRadius(18.px)
        padding(20.px)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
    }
    val heroImage by style {
        maxWidth(100.percent)
        property("height", "auto")
        property("display", "block")
        property("mix-blend-mode", "multiply")
    }
    val statsStrip by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(3, minmax(0, 1fr))")
        gap(10.px)
    }
    val statChip by style {
        background(surface.toString())
        border(1.px, LineStyle.Solid, border)
        borderRadius(12.px)
        padding(12.px, 14.px)
        textAlign("center")
    }
    val statNumber by style {
        display(DisplayStyle.Block)
        color(primary)
        font("400 28px/1 $display")
        property("font-variant-numeric", "tabular-nums")
    }
    val statLabel by style {
        display(DisplayStyle.Block)
        marginTop(4.px)
        color(muted)
        fontSize(11.px)
        fontWeight(600)
        letterSpacing(0.06.em)
        property("text-transform", "uppercase")
    }
    val featureGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(3, minmax(0, 1fr))")
        gap(18.px)
    }
    val featureCard by style {
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(10.px)
        padding(24.px)
        background(surface.toString())
        border(1.px, LineStyle.Solid, border)
        borderRadius(16.px)
        textDecoration("none")
        color(ink)
        property("transition", "transform .16s, box-shadow .16s, border-color .16s")
    }
    val featureIcon by style {
        width(42.px)
        height(42.px)
        borderRadius(12.px)
        background(primarySoft.toString())
        color(primary)
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.Center)
        fontSize(20.px)
    }
    val featureTitle by style {
        margin(0.px)
        fontSize(17.px)
        fontWeight(700)
        letterSpacing((-0.01).em)
    }
    val featureDesc by style {
        margin(0.px)
        color(muted)
        fontSize(14.px)
        lineHeight("1.55")
    }
    val featureCta by style {
        property("margin-top", "auto")
        paddingTop(8.px)
        color(primary)
        fontSize(13.px)
        fontWeight(600)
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
    val toolbar by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        flexWrap(FlexWrap.Wrap)
        gap(12.px)
        padding(16.px, 22.px)
        property("border-bottom", "1px solid $border")
        background("#fcfbf8")
    }
    val inlineSearchForm by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        gap(8.px)
        property("flex", "1")
        maxWidth(380.px)
    }
    val tableWrap by style {
        property("overflow-x", "auto")
    }
    val dataTable by style {
        width(100.percent)
        property("border-collapse", "collapse")
        fontSize(14.px)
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
        font("400 26px/1 $display")
        property("flex-shrink", "0")
        property("box-shadow", "0 8px 20px rgba(31, 107, 82, 0.22)")
    }
    val ownerLink by style {
        color(ink)
        fontWeight(600)
        textDecoration("none")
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
        background("#fcfbf8")
        fontSize(13.px)
        color(muted)
    }
    val paginationLinks by style {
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
    val petsGrid by style {
        display(DisplayStyle.Grid)
        gridTemplateColumns("repeat(2, minmax(0, 1fr))")
        gap(20.px)
    }
    val petCard by style {
        background(surface.toString())
        border(1.px, LineStyle.Solid, border)
        borderRadius(18.px)
        overflow("hidden")
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        property("box-shadow", "0 1px 2px rgba(24, 36, 32, 0.04), 0 10px 24px rgba(24, 36, 32, 0.04)")
    }
    val petCardHeader by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        gap(12.px)
        padding(20.px, 22.px)
        property("border-bottom", "1px solid $border")
        background("#fcfbf8")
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
    val petName by style {
        margin(0.px)
        color(ink)
        fontSize(18.px)
        fontWeight(700)
        letterSpacing((-0.01).em)
    }
    val petSub by style {
        margin(3.px, 0.px, 0.px)
        color(muted)
        fontSize(13.px)
    }
    val petCardBody by style {
        padding(18.px, 22.px)
        property("flex", "1")
    }
    val visitList by style {
        margin(0.px)
        padding(0.px)
        listStyle("none")
        display(DisplayStyle.Flex)
        flexDirection(FlexDirection.Column)
        gap(10.px)
    }
    val visitItem by style {
        display(DisplayStyle.Flex)
        alignItems(AlignItems.Baseline)
        gap(14.px)
        padding(10.px, 12.px)
        borderRadius(10.px)
        background(surfaceSoft.toString())
        fontSize(14.px)
    }
    val visitDate by style {
        color(primary)
        fontWeight(600)
        fontSize(13.px)
        whiteSpace("nowrap")
        property("font-variant-numeric", "tabular-nums")
    }
    val visitDesc by style {
        color(inkSoft)
    }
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
        alignItems(AlignItems.Center)
        justifyContent(JustifyContent.SpaceBetween)
        gap(10.px)
        padding(14.px, 22.px)
        property("border-top", "1px solid $border")
        background("#fcfbf8")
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
        background("#fcfbf8")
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
        font("400 22px/1 $display")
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
            background("radial-gradient(ellipse at 14% 0%, rgba(208, 232, 220, 0.58), transparent 48%), radial-gradient(ellipse at 88% 12%, rgba(248, 226, 210, 0.38), transparent 40%), $bg")
            property("-webkit-font-smoothing", "antialiased")
        }
        ".${navLink}:hover" style {
            background(surfaceSoft.toString())
            color(ink)
        }
        ".${navLink}[aria-current=page]" style {
            background(primarySoft.toString())
            color(primary)
            fontWeight(600)
        }
        ".${localeLink}:hover" style {
            background(surfaceSoft.toString())
            color(ink)
        }
        ".${localeLink}[aria-current=true]" style {
            background(primarySoft.toString())
            color(primary)
        }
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
        ".${featureCard}:hover" style {
            property("transform", "translateY(-2px)")
            property("border-color", primaryBorder)
            property("box-shadow", "0 14px 32px rgba(24, 36, 32, 0.08)")
        }
        ".${vetCard}:hover" style {
            property("border-color", primaryBorder)
            background("#ffffff")
        }
        ".${heroSearchInput}:focus" style {
            outline("none")
        }
        ".${inputControl}:focus" style {
            outline("none")
            property("border-color", primary)
            property("box-shadow", "0 0 0 3px rgba(31, 107, 82, 0.14)")
        }
        ".${dataTable} thead th" style {
            textAlign("left")
            padding(13.px, 22.px)
            fontSize(11.px)
            fontWeight(700)
            letterSpacing(0.08.em)
            property("text-transform", "uppercase")
            color(muted)
            background("#fcfbf8")
            property("border-bottom", "1px solid $border")
        }
        ".${dataTable} tbody td" style {
            padding(15.px, 22.px)
            property("border-bottom", "1px solid #f0ece4")
            property("vertical-align", "middle")
            color(inkSoft)
        }
        ".${dataTable} tbody tr:last-child td" style {
            property("border-bottom", "0")
        }
        ".${dataTable} tbody tr:hover" style {
            background("#f8fbf9")
        }
        ".${ownerLink}:hover" style {
            color(primary)
            textDecoration("underline")
        }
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
            font("400 38px/1.1 $display")
            color(ink)
        }
        ".${errorCard} p" style {
            margin(0.px, 0.px, 12.px)
            color(inkSoft)
            fontSize(15.px)
            lineHeight("1.55")
        }
        media("(max-width: 860px)") {
            ".${hero}" style {
                gridTemplateColumns("1fr")
                padding(28.px)
            }
            ".${featureGrid}" style {
                gridTemplateColumns("1fr")
            }
            ".${petsGrid}" style {
                gridTemplateColumns("1fr")
            }
            ".${vetsGrid}" style {
                gridTemplateColumns("1fr")
            }
            ".${infoGrid}" style {
                gridTemplateColumns("1fr")
            }
        }
        media("(max-width: 640px)") {
            ".${topbarInner}" style {
                flexWrap(FlexWrap.Wrap)
                padding(12.px, 16.px)
            }
            ".${nav}" style {
                property("order", "3")
                width(100.percent)
                property("overflow-x", "auto")
            }
            ".${container}" style {
                padding(24.px, 16.px, 56.px)
            }
            ".${formGrid}" style {
                gridTemplateColumns("1fr")
            }
            ".${heroSearchForm}" style {
                flexDirection(FlexDirection.Column)
            }
        }
    }
}
