package com.juliaduran.calculadoraav2.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.Manifest
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.util.concurrent.TimeUnit
class ReminderWorker(private val context: Context, params: WorkerParameters): CoroutineWorker(context,params) {
 override suspend fun doWork(): Result {
  if(Build.VERSION.SDK_INT>=33 && context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED) return Result.success()
  val manager=context.getSystemService(NotificationManager::class.java)
  manager.createNotificationChannel(NotificationChannel("wellbeing","Bem-estar",NotificationManager.IMPORTANCE_DEFAULT))
  manager.notify(1,NotificationCompat.Builder(context,"wellbeing").setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("Um momento para você").setContentText("Cuide do seu bem-estar, no seu ritmo.").setAutoCancel(true).build())
  return Result.success()
 }
 companion object {
  fun demo(context: Context) {
   WorkManager.getInstance(context).enqueueUniqueWork("wellbeing-demo", ExistingWorkPolicy.REPLACE, OneTimeWorkRequestBuilder<ReminderWorker>().build())
  }
  fun schedule(context: Context, enabled: Boolean) {
   val work=WorkManager.getInstance(context)
   if(enabled) work.enqueueUniquePeriodicWork("wellbeing",ExistingPeriodicWorkPolicy.KEEP,PeriodicWorkRequestBuilder<ReminderWorker>(7,TimeUnit.DAYS).setInitialDelay(7,TimeUnit.DAYS).build()) else work.cancelUniqueWork("wellbeing")
  }
 }
}
