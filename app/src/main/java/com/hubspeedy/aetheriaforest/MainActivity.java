package com.hubspeedy.aetheriaforest;
import android.app.*;import android.content.*;import android.os.*;import android.widget.*;
public class MainActivity extends Activity{
protected void onCreate(Bundle b){super.onCreate(b);
Button btn=new Button(this);btn.setText("Set Aetheria Forest Wallpaper");
btn.setOnClickListener(v->{Intent i=new Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER);
i.putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,new ComponentName(this,ForestWallpaperService.class));startActivity(i);});
setContentView(btn);}}
