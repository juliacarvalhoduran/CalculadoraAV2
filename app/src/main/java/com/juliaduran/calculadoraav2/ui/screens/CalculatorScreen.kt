
package com.juliaduran.calculadoraav2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.juliaduran.calculadoraav2.ui.theme.*
import com.juliaduran.calculadoraav2.domain.Calculations
import com.juliaduran.calculadoraav2.viewmodel.*
import java.util.Locale

@Composable
fun CalculatorScreen(s: BmiState, vm: BmiViewModel) {

 val pesoInvalido = s.error != null &&
         Calculations.parse(s.weight) == null

 val altura = Calculations.parse(s.height)

 val alturaInvalida = s.error != null &&
         (altura == null || altura !in 0.50..2.50)

 Column(
  Modifier
   .fillMaxSize()
   .verticalScroll(rememberScrollState())
   .padding(24.dp),
  verticalArrangement = Arrangement.spacedBy(16.dp)
 ) {

  Text(
   "Cuide de você.",
   style = MaterialTheme.typography.headlineLarge,
   color = Wine
  )

  Text("Seu bem-estar, no seu ritmo.")

  Panel {
   Text(
    "Vamos calcular seu IMC?",
    style = MaterialTheme.typography.titleLarge
   )

   Text(
    "Informe seu peso e sua altura. Indicador destinado a adultos."
   )
  }

  OutlinedTextField(
   value = s.weight,
   onValueChange = vm::weight,
   modifier = Modifier.fillMaxWidth(),
   label = { Text("Peso (kg)") },
   placeholder = { Text("Ex.: 56,5") },
   keyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Decimal
   ),
   singleLine = true,
   enabled = !s.busy,
   isError = pesoInvalido,
   shape = RoundedCornerShape(16.dp)
  )

  OutlinedTextField(
   value = s.height,
   onValueChange = vm::height,
   modifier = Modifier.fillMaxWidth(),
   label = { Text("Altura (m)") },
   placeholder = { Text("Ex.: 1,65") },
   keyboardOptions = KeyboardOptions(
    keyboardType = KeyboardType.Decimal
   ),
   singleLine = true,
   enabled = !s.busy,
   isError = alturaInvalida,
   shape = RoundedCornerShape(16.dp)
  )

  Button(
   onClick = vm::calculate,
   modifier = Modifier
    .fillMaxWidth()
    .height(52.dp),
   enabled = !s.busy
  ) {
   Text("Calcular meu IMC")
  }

  s.error?.let {
   Text(
    it,
    color = MaterialTheme.colorScheme.error
   )
  }

  s.result?.let { value ->

   Card(
    colors = CardDefaults.cardColors(
     containerColor = Sage.copy(alpha = .35f)
    ),
    shape = RoundedCornerShape(24.dp)
   ) {

    Column(
     Modifier
      .fillMaxWidth()
      .padding(24.dp),
     horizontalAlignment = Alignment.CenterHorizontally,
     verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

     Text("Seu resultado")

     Text(
      String.format(
       Locale("pt", "BR"),
       "%.1f",
       value
      ),
      style = MaterialTheme.typography.headlineLarge,
      color = Wine
     )

     Text(Calculations.category(value))

     BmiScale(value)

     Text(
      "O IMC não substitui uma avaliação profissional.",
      style = MaterialTheme.typography.bodySmall
     )

     OutlinedButton(
      onClick = vm::save,
      enabled = !s.saved && !s.busy
     ) {
      Text(
       if (s.saved) "Registro salvo"
       else if (s.busy) "Salvando…"
       else "Salvar no histórico"
      )
     }
    }
   }
  }
 }
}
