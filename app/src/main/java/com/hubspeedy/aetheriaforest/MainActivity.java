package com.hubspeedy.aetheriaforest;
import android.app.*;import android.content.*;import android.os.*;import android.view.*;import android.widget.*;
public class MainActivity extends Activity{
protected void onCreate(Bundle b){super.onCreate(b);
LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(40,40,40,40);
TextView t=new TextView(this);t.setText("Aetheria Forest 8-BIT\nColourful vertical deer + wolf\nTap wallpaper to test Unlock shot");t.setTextSize(20);l.addView(t);
Button set=new Button(this);set.setText("Set Aetheria Forest Wallpaper");
set.setOnClickListener(v->{Intent i=new Intent(android.app.WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER);
i.putExtra(android.app.WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,new ComponentName(this,ForestWallpaperService.class));startActivity(i);});
l.addView(set);
Button col=new Button(this);col.setText("Mode: COLOUR 8-BIT");
col.setOnClickListener(v->getSharedPreferences("a",0).edit().putString("mode","colour").apply());l.addView(col);
Button aod=new Button(this);aod.setText("Mode: AOD WHITE (Always-On)");
aod.setOnClickListener(v->getSharedPreferences("a",0).edit().putString("mode","aod").apply());l.addView(aod);
Button dr=new Button(this);dr.setText("Set as Screensaver (unused / charging)");
dr.setOnClickListener(v->startActivity(new Intent("android.settings.DREAM_SETTINGS")));l.addView(dr);
setContentView(l);}}
