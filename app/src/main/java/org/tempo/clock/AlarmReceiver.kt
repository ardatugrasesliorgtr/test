package org.tempo.clock

import android.app.*
import android.content.*
import android.media.RingtoneManager
import android.os.Build

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val manager = context.getSystemService(NotificationManager::class.java)
        if (Build.VERSION.SDK_INT >= 26) manager.createNotificationChannel(NotificationChannel("alarms", "Alarmlar", NotificationManager.IMPORTANCE_HIGH).apply { setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM), null) })
        val notification = Notification.Builder(context, if (Build.VERSION.SDK_INT >= 26) "alarms" else "")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm).setContentTitle("Tempo Saat").setContentText(intent.getStringExtra("label") ?: "Alarm zamanı")
            .setCategory(Notification.CATEGORY_ALARM).setAutoCancel(true).build()
        manager.notify(intent.getIntExtra("id", 1), notification)
    }
}
