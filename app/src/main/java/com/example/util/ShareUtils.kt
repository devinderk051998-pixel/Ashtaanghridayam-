package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import com.example.model.AppLanguage
import com.example.model.LocalizedRemedy
import com.example.ui.AppStringsProvider

object ShareUtils {
    fun buildShareText(remedy: LocalizedRemedy, language: AppLanguage): String {
        val strings = AppStringsProvider.get(language)
        return buildString {
            appendLine("*${remedy.title}*")
            appendLine("${strings.shareCategoryPrefix}: ${remedy.category.label(language)}")
            appendLine("${strings.shareRefPrefix}: ${remedy.sanskritReference}")
            appendLine()
            appendLine("*${strings.shareIngredientsHeader}*")
            remedy.ingredients.forEach { item ->
                appendLine("- $item")
            }
            appendLine()
            appendLine("*${strings.shareVidhiHeader}*")
            remedy.preparationAndUsage.forEachIndexed { index, step ->
                appendLine("${index + 1}. $step")
            }
            appendLine()
            appendLine("*${strings.sharePrecautionsHeader}* ${remedy.precautions}")
            appendLine()
            appendLine("_${strings.shareFooter}_")
        }
    }

    fun shareRemedyViaWhatsApp(
        context: Context,
        remedy: LocalizedRemedy,
        language: AppLanguage
    ) {
        val strings = AppStringsProvider.get(language)
        val text = buildShareText(remedy, language)
        val whatsappPackages = listOf("com.whatsapp", "com.whatsapp.w4b")
        val installedWhatsApp = whatsappPackages.firstOrNull { pkg ->
            context.packageManager.getLaunchIntentForPackage(pkg) != null
        }

        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, remedy.title)
            putExtra(Intent.EXTRA_TEXT, text)
            if (installedWhatsApp != null) {
                setPackage(installedWhatsApp)
            }
        }

        try {
            if (installedWhatsApp != null) {
                context.startActivity(sendIntent)
            } else {
                context.startActivity(
                    Intent.createChooser(sendIntent, strings.shareTitle)
                )
            }
        } catch (_: ActivityNotFoundException) {
            val fallbackIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, remedy.title)
                putExtra(Intent.EXTRA_TEXT, text)
            }
            context.startActivity(Intent.createChooser(fallbackIntent, strings.shareTitle))
        }
    }
}
