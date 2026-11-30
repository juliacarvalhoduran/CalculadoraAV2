
package com.juliaduran.calculadoraav2

import android.os.Bundle
import android.os.Build
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.*
import com.juliaduran.calculadoraav2.ui.theme.*
import com.juliaduran.calculadoraav2.ui.screens.*
import com.juliaduran.calculadoraav2.viewmodel.BmiViewModel
import com.juliaduran.calculadoraav2.worker.ReminderWorker

class MainActivity : ComponentActivity() {

 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)

  enableEdgeToEdge()

  setContent {
   AppTheme {
    AppNavigation()
   }
  }
 }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(vm: BmiViewModel = viewModel()) {

 val nav = rememberNavController()
 val back by nav.currentBackStackEntryAsState()
 val route = back?.destination?.route

 val state by vm.state.collectAsStateWithLifecycle()
 val history by vm.history.collectAsStateWithLifecycle()
 val error by vm.historyError.collectAsStateWithLifecycle()

 val context = LocalContext.current

 val prefs = remember {
  context.getSharedPreferences("settings", 0)
 }

 var reminder by remember {
  mutableStateOf(prefs.getBoolean("reminder", false))
 }

 fun updateReminder(v: Boolean) {
  reminder = v
  prefs.edit().putBoolean("reminder", v).apply()
  ReminderWorker.schedule(context, v)
 }

 var demoPending by rememberSaveable {
  mutableStateOf(false)
 }

 val permission = rememberLauncherForActivityResult(
  ActivityResultContracts.RequestPermission()
 ) { granted ->

  if (demoPending) {
   demoPending = false

   if (granted) {
    ReminderWorker.demo(context)
   }
  } else {
   updateReminder(granted)
  }
 }

 Scaffold(

  topBar = {
   TopAppBar(
    title = {
     Text(
      "Meu IMC",
      color = Wine
     )
    },
    colors = TopAppBarDefaults.topAppBarColors(
     containerColor = Cream
    )
   )
  },

  bottomBar = {

   NavigationBar(containerColor = Blush) {

    val menuItems = listOf(
     Triple(
      "calculator",
      "Calcular",
      Icons.Outlined.Calculate
     ),
     Triple(
      "history",
      "Histórico",
      Icons.Outlined.History
     ),
     Triple(
      "about",
      "Sobre",
      Icons.Outlined.Info
     )
    )

    menuItems.forEach { (r, label, symbol) ->

     NavigationBarItem(

      selected = route == r,

      onClick = {
       nav.navigate(r) {
        popUpTo("calculator") {
         saveState = true
        }
        launchSingleTop = true
        restoreState = true
       }
      },

      icon = {
       Icon(
        symbol,
        contentDescription = null
       )
      },

      label = {
       Text(label)
      },

      colors = NavigationBarItemDefaults.colors(
       selectedIconColor = Wine,
       selectedTextColor = Wine,
       indicatorColor = Color(0xFFD6ACBD),
       unselectedIconColor = Wine.copy(alpha = 0.75f),
       unselectedTextColor = Wine.copy(alpha = 0.75f)
      )
     )
    }
   }
  }

 ) { padding ->

  NavHost(
   navController = nav,
   startDestination = "calculator",
   modifier = Modifier.padding(padding)
  ) {

   composable("calculator") {
    CalculatorScreen(state, vm)
   }

   composable("history") {
    HistoryScreen(history, error, vm::delete)
   }

   composable("about") {

    AboutScreen(
     reminder,

     onDemo = {

      if (
       Build.VERSION.SDK_INT >= 33 &&
       context.checkSelfPermission(
        Manifest.permission.POST_NOTIFICATIONS
       ) != PackageManager.PERMISSION_GRANTED
      ) {

       demoPending = true

       permission.launch(
        Manifest.permission.POST_NOTIFICATIONS
       )

      } else {
       ReminderWorker.demo(context)
      }
     }

    ) { v ->

     if (
      v &&
      Build.VERSION.SDK_INT >= 33 &&
      context.checkSelfPermission(
       Manifest.permission.POST_NOTIFICATIONS
      ) != PackageManager.PERMISSION_GRANTED
     ) {

      permission.launch(
       Manifest.permission.POST_NOTIFICATIONS
      )

     } else {
      updateReminder(v)
     }
    }
   }
  }
 }
}
