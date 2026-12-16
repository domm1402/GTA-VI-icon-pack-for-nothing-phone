package com.custom.gtaviicons;
import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  TextView v = new TextView(this);
  v.setPadding(32,32,32,32);
  v.setText("GTA VI Icons for Nothing Phone (1)\n\nNine custom app icons are included. Apply through a launcher that supports third-party icon packs. App labels are renamed separately in launcher settings.");
  setContentView(v);
 }
}