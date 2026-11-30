package com.juliaduran.calculadoraav2.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
val Rose = Color(0xFFB8758C)
val Blush = Color(0xFFF2DDE4)
val Wine = Color(0xFF774455)
val Cream = Color(0xFFFFF9F7)
val Sage = Color(0xFFA8BBA5)
val Ink = Color(0xFF392F35)
@Composable fun AppTheme(content: @Composable () -> Unit) {
 MaterialTheme(colorScheme=lightColorScheme(primary=Wine,onPrimary=Color.White,primaryContainer=Blush,onPrimaryContainer=Wine,secondary=Sage,onSecondary=Ink,background=Cream,onBackground=Ink,surface=Cream,onSurface=Ink), typography=appTypography(), content=content)
}
