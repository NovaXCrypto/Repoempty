package com.erfansst3.keepscreen;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;

public class KeepService extends Service {
 private PowerManager.WakeLock lock;
 @Override public void onCreate() {
  super.onCreate();
  String id = "keep_screen";
  if (Build.VERSION.SDK_INT >= 26) {
   NotificationChannel c = new NotificationChannel(id,"Keep Screen On",NotificationManager.IMPORTANCE_LOW);
   getSystemService(NotificationManager.class).createNotificationChannel(c);
  }
  Notification.Builder n = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this,id) : new Notification.Builder(this);
  startForeground(1,n.setContentTitle("Keep Screen On").setContentText("صفحه نمایش روشن نگه داشته می‌شود").setSmallIcon(android.R.drawable.ic_lock_power_off).build());
  PowerManager pm = (PowerManager)getSystemService(POWER_SERVICE);
  lock = pm.newWakeLock(PowerManager.SCREEN_BRIGHT_WAKE_LOCK|PowerManager.ACQUIRE_CAUSES_WAKEUP,"KeepScreen:Display");
  lock.setReferenceCounted(false);
  lock.acquire();
 }
 @Override public void onDestroy() { if (lock != null && lock.isHeld()) lock.release(); super.onDestroy(); }
 @Override public IBinder onBind(Intent i) { return null; }
}
