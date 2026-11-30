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
@Composable fun HistoryScreen(history: List<BmiEntity>, error: String?, onDelete: (BmiEntity)->Unit) {
 var pending by remember { mutableStateOf<BmiEntity?>(null) }
 LazyColumn(Modifier.fillMaxSize().padding(horizontal=24.dp),verticalArrangement=Arrangement.spacedBy(12.dp),contentPadding=PaddingValues(vertical=24.dp)) {
  item { Text("Minha evolução",style=MaterialTheme.typography.headlineLarge,color=Wine); Text("Seus registros, no seu ritmo.") }
  if(error!=null) item { Text(error,color=MaterialTheme.colorScheme.error) }
  if(history.isEmpty()) item { Panel { Text("Nenhum registro ainda"); Text("Calcule e salve seu primeiro IMC.") } }
  if(history.isNotEmpty()) item { Panel { Text("Último registro"); Text(number(history.first().bmi),style=MaterialTheme.typography.headlineLarge,color=Wine); Text("Evolução dos últimos registros"); Trend(history.take(10).reversed()); Text("Mais antigo → mais recente",style=MaterialTheme.typography.bodySmall) } }
  items(history,key={it.id}) { entry -> Card(colors=CardDefaults.cardColors(containerColor=Blush.copy(alpha=.45f))) { Row(Modifier.fillMaxWidth().padding(16.dp),verticalAlignment=Alignment.CenterVertically) { Column(Modifier.weight(1f)) { Text(DateFormat.getDateTimeInstance().format(Date(entry.createdAt))); Text("${number(entry.weight)} kg · ${number(entry.height)} cm"); Text(Calculations.category(entry.bmi)) }; Text(number(entry.bmi),color=Wine); TextButton(onClick={pending=entry}) { Text("Excluir") } } } }
 }
 pending?.let { entry -> AlertDialog(onDismissRequest={pending=null},title={Text("Excluir registro?")},text={Text("Esta ação não pode ser desfeita.")},confirmButton={TextButton(onClick={onDelete(entry);pending=null}){Text("Excluir")}},dismissButton={TextButton(onClick={pending=null}){Text("Cancelar")}}) }
}
@Composable private fun Trend(entries: List<BmiEntity>) {
 val values=entries.map{it.bmi}; val min=values.minOrNull()?:0.0; val max=values.maxOrNull()?:0.0
 Canvas(Modifier.fillMaxWidth().height(100.dp)) {
  val points=values.mapIndexed { i,v -> Offset(if(values.size==1) size.width/2 else 8f+(size.width-16f)*i/(values.size-1),if(max==min) size.height/2 else (8+(size.height-16)*(1-(v-min)/(max-min))).toFloat()) }
  for (i in 0..4) { val y = size.height * i / 4; drawLine(Wine.copy(alpha=.15f), Offset(0f,y), Offset(size.width,y), 1.dp.toPx()) }; points.zipWithNext().forEach{(a,b)->drawLine(Wine,a,b,3.dp.toPx())}; points.forEach{drawCircle(Wine,4.dp.toPx(),it)}
 }
}
