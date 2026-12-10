package org.springframework.samples.petclinic.view

import java.util.Locale
import org.springframework.context.MessageSource
import org.springframework.context.i18n.LocaleContextHolder
import org.springframework.validation.BindingResult
import org.springframework.validation.ObjectError

/**
 * Lightweight i18n helper passed from Java Spring MVC controllers into Compose HTML views.
 * Resolves message keys and Bean Validation / BindingResult errors using Spring's [MessageSource].
 */
class Messages(
    private val messageSource: MessageSource,
    val locale: Locale,
) {
    val language: String
        get() = locale.language.ifBlank { "en" }

    operator fun get(code: String, vararg args: Any): String =
        messageSource.getMessage(code, args, code, locale) ?: code

    fun getOrDefault(code: String, defaultMessage: String, vararg args: Any): String =
        messageSource.getMessage(code, args, defaultMessage, locale) ?: defaultMessage

    fun resolve(error: ObjectError): String =
        messageSource.getMessage(error, locale)

    fun fieldErrors(bindingResult: BindingResult?, field: String): List<String> =
        bindingResult?.getFieldErrors(field)?.map { resolve(it) } ?: emptyList()

    fun allErrors(bindingResult: BindingResult?): List<String> =
        bindingResult?.allErrors?.map { resolve(it) } ?: emptyList()

    companion object {
        @JvmStatic
        fun forCurrentLocale(messageSource: MessageSource): Messages =
            Messages(messageSource, LocaleContextHolder.getLocale())

        @JvmStatic
        fun of(messageSource: MessageSource, locale: Locale): Messages =
            Messages(messageSource, locale)
    }
}
