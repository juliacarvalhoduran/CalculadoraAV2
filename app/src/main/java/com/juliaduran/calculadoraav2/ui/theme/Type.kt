package com.juliaduran.calculadoraav2.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

// Recursos locais opcionais: nenhuma conexão é necessária durante o uso.
@Composable
internal fun appTypography(): Typography {
    val context = LocalContext.current
    return remember(context) {
        fun family(name: String, fallback: FontFamily): FontFamily {
            val regular = context.resources.getIdentifier("${name}_regular", "font", context.packageName)
            val bold = context.resources.getIdentifier("${name}_bold", "font", context.packageName)
            return when {
                regular == 0 -> fallback
                bold == 0 -> FontFamily(Font(regular, FontWeight.Normal))
                else -> FontFamily(Font(regular, FontWeight.Normal), Font(bold, FontWeight.Bold))
            }
        }
        val heading = family("playfair_display", FontFamily.Serif)
        val body = family("poppins", FontFamily.SansSerif)
        val base = Typography()
        Typography(
            displayLarge = base.displayLarge.copy(fontFamily = heading),
            displayMedium = base.displayMedium.copy(fontFamily = heading),
            displaySmall = base.displaySmall.copy(fontFamily = heading),
            headlineLarge = base.headlineLarge.copy(fontFamily = heading),
            headlineMedium = base.headlineMedium.copy(fontFamily = heading),
            headlineSmall = base.headlineSmall.copy(fontFamily = heading),
            titleLarge = base.titleLarge.copy(fontFamily = heading),
            titleMedium = base.titleMedium.copy(fontFamily = heading),
            titleSmall = base.titleSmall.copy(fontFamily = heading),
            bodyLarge = base.bodyLarge.copy(fontFamily = body),
            bodyMedium = base.bodyMedium.copy(fontFamily = body),
            bodySmall = base.bodySmall.copy(fontFamily = body),
            labelLarge = base.labelLarge.copy(fontFamily = body),
            labelMedium = base.labelMedium.copy(fontFamily = body),
            labelSmall = base.labelSmall.copy(fontFamily = body)
        )
    }
}
