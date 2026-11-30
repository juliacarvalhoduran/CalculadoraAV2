package com.juliaduran.calculadoraav2.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.juliaduran.calculadoraav2.ui.theme.*
import com.juliaduran.calculadoraav2.domain.Calculations
import com.juliaduran.calculadoraav2.data.local.BmiEntity
import com.juliaduran.calculadoraav2.viewmodel.*
import java.text.DateFormat
import java.util.Date
import java.util.Locale
internal fun number(v: Double) = String.format(Locale.forLanguageTag("pt-BR"), "%.2f", v)
@Composable internal fun Panel(content: @Composable ColumnScope.() -> Unit) { Card(colors=CardDefaults.cardColors(containerColor=Blush),shape=RoundedCornerShape(24.dp)) { Column(Modifier.fillMaxWidth().padding(20.dp),verticalArrangement=Arrangement.spacedBy(8.dp),content=content) } }

@Composable internal fun BmiScale(value: Double) {
 val limits = listOf(18.5, 25.0, 30.0, 35.0, 40.0)
 val index = limits.count { value >= it }
 val colors = listOf(androidx.compose.ui.graphics.Color(0xFFC1CFDE), Sage, androidx.compose.ui.graphics.Color(0xFFE7CBA0), androidx.compose.ui.graphics.Color(0xFFDDB49F), Rose, Wine)
 Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
  colors.forEachIndexed { i, color ->
   Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
    Text(if (i == index) "▼" else " ", color = Wine)
    Surface(color = color, shape = RoundedCornerShape(4.dp), modifier = Modifier.fillMaxWidth().height(8.dp)) {}
   }
  }
 }
 Text("Faixa atual: ${index + 1} de 6", style = MaterialTheme.typography.bodySmall)
}
