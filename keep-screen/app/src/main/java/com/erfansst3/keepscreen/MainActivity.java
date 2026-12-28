package com.erfansst3.keepscreen;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b) {
  super.onCreate(b);
  LinearLayout l = new LinearLayout(this);
  l.setOrientation(1);
  l.setPadding(32,32,32,32);
  Button start = new Button(this);
  start.setText("روشن نگه داشتن صفحه");
  Button stop = new Button(this);
  stop.setText("توقف");
  l.addView(start);
  l.addView(stop);
  setContentView(l);
  start.setOnClickListener(v -> { Intent i = new Intent(this,KeepService.class); if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i); });
  stop.setOnClickListener(v -> stopService(new Intent(this,KeepService.class)));
 }
}
