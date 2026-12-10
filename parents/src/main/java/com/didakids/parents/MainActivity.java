package com.didakids.parents;
import android.app.Activity; import android.os.Bundle; import android.widget.TextView;
public class MainActivity extends Activity { public void onCreate(Bundle b){super.onCreate(b); TextView t=new TextView(this); t.setPadding(32,80,32,32); t.setTextSize(24); t.setText("Dida Parents\nلم يتم ربط الجهاز بعد"); setContentView(t); } }
