
package com.juliaduran.calculadoraav2.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.juliaduran.calculadoraav2.R

private val Inter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold)
)

@Composable
internal fun appTypography(): Typography {

    val base = Typography()

    return Typography(

        displayLarge = base.displayLarge.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Bold
        ),

        displayMedium = base.displayMedium.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Bold
        ),

        displaySmall = base.displaySmall.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Bold
        ),

        headlineLarge = base.headlineLarge.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.SemiBold
        ),

        headlineMedium = base.headlineMedium.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.SemiBold
        ),

        headlineSmall = base.headlineSmall.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.SemiBold
        ),

        titleLarge = base.titleLarge.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.SemiBold
        ),

        titleMedium = base.titleMedium.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Medium
        ),

        titleSmall = base.titleSmall.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Medium
        ),

        bodyLarge = base.bodyLarge.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Normal
        ),

        bodyMedium = base.bodyMedium.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Normal
        ),

        bodySmall = base.bodySmall.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Normal
        ),

        labelLarge = base.labelLarge.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Medium
        ),

        labelMedium = base.labelMedium.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Medium
        ),

        labelSmall = base.labelSmall.copy(
            fontFamily = Inter,
            fontWeight = FontWeight.Medium
        )
    )
}
