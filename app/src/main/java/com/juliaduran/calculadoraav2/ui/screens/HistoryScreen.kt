
package com.juliaduran.calculadoraav2.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import com.juliaduran.calculadoraav2.ui.theme.*
import com.juliaduran.calculadoraav2.domain.Calculations
import com.juliaduran.calculadoraav2.data.local.BmiEntity
import java.text.SimpleDateFormat
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Date
import java.util.Locale

private val historyLocale = Locale("pt", "BR")

private fun formatImc(value: Double): String {
 return String.format(historyLocale, "%.1f", value)
}

private fun formatWeight(value: Double): String {
 return DecimalFormat(
  "0.##",
  DecimalFormatSymbols(historyLocale)
 ).format(value)
}

private fun formatHeight(value: Double): String {
 return String.format(historyLocale, "%.2f", value / 100)
}

private fun formatDate(value: Long): String {
 return SimpleDateFormat(
  "dd/MM/yyyy 'às' HH:mm",
  historyLocale
 ).format(Date(value))
}

private fun shortDate(value: Long): String {
 return SimpleDateFormat(
  "dd/MM",
  historyLocale
 ).format(Date(value))
}

@Composable
fun HistoryScreen(
 history: List<BmiEntity>,
 error: String?,
 onDelete: (BmiEntity) -> Unit
) {

 var pending by remember {
  mutableStateOf<BmiEntity?>(null)
 }

 LazyColumn(
  Modifier
   .fillMaxSize()
   .padding(horizontal = 24.dp),
  verticalArrangement = Arrangement.spacedBy(12.dp),
  contentPadding = PaddingValues(vertical = 24.dp)
 ) {

  item {
   Text(
    "Minha evolução",
    style = MaterialTheme.typography.headlineLarge,
    color = Wine
   )

   Text("Seus registros, no seu ritmo.")
  }

  if (error != null) {
   item {
    Text(
     error,
     color = MaterialTheme.colorScheme.error
    )
   }
  }

  if (history.isEmpty()) {

   item {
    Panel {
     Text("Nenhum registro ainda")
     Text("Calcule e salve seu primeiro IMC.")
    }
   }

  } else {

   item {
    Panel {

     Text("Último registro")

     Text(
      formatImc(history.first().bmi),
      style = MaterialTheme.typography.headlineLarge,
      color = Wine
     )

     Text(
      Calculations.category(history.first().bmi)
     )

     Spacer(Modifier.height(8.dp))

     Text(
      "Evolução dos últimos registros",
      style = MaterialTheme.typography.titleMedium
     )

     Trend(history.take(10).reversed())

     Text(
      "Mais antigo → mais recente",
      style = MaterialTheme.typography.bodySmall
     )
    }
   }

   item {
    Text(
     "Meus registros",
     style = MaterialTheme.typography.titleLarge,
     color = Wine
    )
   }
  }

  items(history, key = { it.id }) { entry ->

   Card(
    colors = CardDefaults.cardColors(
     containerColor = Blush.copy(alpha = .45f)
    )
   ) {

    Row(
     Modifier
      .fillMaxWidth()
      .padding(16.dp),
     verticalAlignment = Alignment.CenterVertically
    ) {

     Column(
      Modifier.weight(1f),
      verticalArrangement = Arrangement.spacedBy(4.dp)
     ) {

      Text(
       formatDate(entry.createdAt),
       style = MaterialTheme.typography.bodyMedium
      )

      Text(
       "${formatWeight(entry.weight)} kg · " +
               "${formatHeight(entry.height)} m"
      )

      Text(
       Calculations.category(entry.bmi),
       style = MaterialTheme.typography.bodySmall
      )
     }

     Text(
      formatImc(entry.bmi),
      color = Wine,
      style = MaterialTheme.typography.titleLarge
     )

     IconButton(
      onClick = { pending = entry }
     ) {
      Icon(
       imageVector = Icons.Default.Delete,
       contentDescription = "Excluir registro",
       tint = Wine
      )
     }
    }
   }
  }
 }

 pending?.let { entry ->

  AlertDialog(
   onDismissRequest = { pending = null },

   title = {
    Text("Excluir registro?")
   },

   text = {
    Text(
     "Deseja excluir este registro do histórico? " +
             "Esta ação não pode ser desfeita."
    )
   },

   confirmButton = {
    TextButton(
     onClick = {
      onDelete(entry)
      pending = null
     }
    ) {
     Text(
      "Excluir",
      color = MaterialTheme.colorScheme.error
     )
    }
   },

   dismissButton = {
    TextButton(
     onClick = { pending = null }
    ) {
     Text("Cancelar")
    }
   }
  )
 }
}

@Composable
private fun Trend(entries: List<BmiEntity>) {

 if (entries.isEmpty()) return

 val values = entries.map { it.bmi }

 val minimum = values.minOrNull() ?: 0.0
 val maximum = values.maxOrNull() ?: 0.0

 val padding = maxOf((maximum - minimum) * 0.15, 0.5)

 val lower = minimum - padding
 val upper = maximum + padding

 val labels = entries.indices.filter {
  entries.size <= 5 ||
          it == 0 ||
          it == entries.lastIndex ||
          it == entries.lastIndex / 2
 }

 Column(
  Modifier.fillMaxWidth(),
  verticalArrangement = Arrangement.spacedBy(8.dp)
 ) {

  Row(
   Modifier.fillMaxWidth(),
   verticalAlignment = Alignment.CenterVertically
  ) {

   Column(
    Modifier
     .width(40.dp)
     .height(120.dp),
    verticalArrangement = Arrangement.SpaceBetween
   ) {

    for (i in 0..4) {

     val value = upper -
             (upper - lower) * i / 4

     Text(
      formatImc(value),
      style = MaterialTheme.typography.bodySmall,
      color = Wine
     )
    }
   }

   Canvas(
    Modifier
     .weight(1f)
     .height(120.dp)
   ) {

    val points = values.mapIndexed { i, value ->

     val x = if (values.size == 1) {
      size.width / 2
     } else {
      8.dp.toPx() +
              (size.width - 16.dp.toPx()) *
              i / (values.size - 1)
     }

     val y = (
             size.height *
                     (1 - (value - lower) / (upper - lower))
             ).toFloat()

     Offset(x, y)
    }

    for (i in 0..4) {

     val y = size.height * i / 4

     drawLine(
      Wine.copy(alpha = .15f),
      Offset(0f, y),
      Offset(size.width, y),
      1.dp.toPx()
     )
    }

    points.zipWithNext().forEach { (a, b) ->

     drawLine(
      Wine,
      a,
      b,
      3.dp.toPx()
     )
    }

    points.forEach {

     drawCircle(
      Wine,
      4.dp.toPx(),
      it
     )
    }
   }
  }

  Row(
   Modifier
    .fillMaxWidth()
    .padding(start = 40.dp),
   horizontalArrangement = if (labels.size == 1)
    Arrangement.Center
   else
    Arrangement.SpaceBetween
  ) {

   labels.forEach { index ->

    Column(
     horizontalAlignment = Alignment.CenterHorizontally
    ) {

     Text(
      formatImc(entries[index].bmi),
      style = MaterialTheme.typography.bodySmall,
      color = Wine,
      textAlign = TextAlign.Center
     )

     Text(
      shortDate(entries[index].createdAt),
      style = MaterialTheme.typography.bodySmall
     )
    }
   }
  }
 }
}
