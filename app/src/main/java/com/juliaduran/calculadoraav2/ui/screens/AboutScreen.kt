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
@Composable fun AboutScreen(enabled: Boolean, onDemo: ()->Unit, onReminder: (Boolean)->Unit) {
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),verticalArrangement=Arrangement.spacedBy(14.dp)) {
  Text("Conheça seu IMC",style=MaterialTheme.typography.headlineLarge,color=Wine)
  Panel { Text("Você é mais que um número.",style=MaterialTheme.typography.titleLarge); Text("O IMC é um indicador de triagem para adultos. Não mede composição corporal e não substitui avaliação profissional. Não use estas faixas para crianças ou gestantes.") }
  Text("IMC = peso (kg) ÷ altura (m)²")
  listOf("Abaixo do peso" to "< 18,5","Faixa adequada" to "18,5 a < 25","Sobrepeso" to "25 a < 30","Obesidade grau I" to "30 a < 35","Obesidade grau II" to "35 a < 40","Obesidade grau III" to "40 ou mais").forEach{(a,b)->Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(a);Text(b,color=Wine)}; HorizontalDivider()}
  Row(verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text("Lembrete semanal opcional");Text("Lembrete de bem-estar, sem horário exato.",style=MaterialTheme.typography.bodySmall)};Switch(checked=enabled,onCheckedChange=onReminder)}
  OutlinedButton(onClick=onDemo, modifier=Modifier.fillMaxWidth()) { Text("Testar notificação") }
  Text("Demonstração: tarefa única em segundo plano, sem alterar o lembrete semanal.", style=MaterialTheme.typography.bodySmall)
 }
}
