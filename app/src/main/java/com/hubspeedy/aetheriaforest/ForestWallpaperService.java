package com.hubspeedy.aetheriaforest;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.service.wallpaper.WallpaperService;
import java.text.SimpleDateFormat;
import java.util.*;
public class ForestWallpaperService extends WallpaperService {
  @Override public Engine onCreateEngine() { return new E(); }
  class E extends Engine {
    final Handler h = new Handler(Looper.getMainLooper());
    boolean vis; int t, eventT; String event;
    final BroadcastReceiver rx = new BroadcastReceiver() {
      @Override public void onReceive(Context c, Intent i) {
        if (Intent.ACTION_USER_PRESENT.equals(i.getAction())) { event = "unlock"; eventT = 0; }
        else if (Intent.ACTION_POWER_CONNECTED.equals(i.getAction())) { event = "charge"; eventT = 0; }
      }
    };
    final Runnable loop = new Runnable() {
      @Override public void run() { if (vis) { draw(); h.postDelayed(this, 50); } }
    };
    void px(Canvas c, float x, float y, float w, float h, int col) {
      Paint p = new Paint(); p.setColor(col);
      c.drawRect(x, y, x + w, y + h, p);
    }
    @Override public void onCreate(android.view.SurfaceHolder sh) {
      super.onCreate(sh);
      IntentFilter f = new IntentFilter();
      f.addAction(Intent.ACTION_USER_PRESENT);
      f.addAction(Intent.ACTION_POWER_CONNECTED);
      registerReceiver(rx, f);
    }
    @Override public void onVisibilityChanged(boolean v) {
      vis = v; h.removeCallbacks(loop); if (v) h.post(loop);
    }
    @Override public void onDestroy() {
      vis = false; h.removeCallbacks(loop);
      try { unregisterReceiver(rx); } catch (Exception ignored) {}
      super.onDestroy();
    }
    void draw() {
      Canvas c = null;
      try {
        c = getSurfaceHolder().lockCanvas();
        if (c == null) return;
        t++;
        if (event != null) { eventT++; if (eventT > 90) { event = null; eventT = 0; } }
        c.drawColor(Color.BLACK);
        Paint p = new Paint(); p.setColor(Color.WHITE); p.setTextSize(36f); p.setTextAlign(Paint.Align.CENTER);
        String clk = new SimpleDateFormat("HH:mm", Locale.US).format(new Date());
        c.drawText(clk, c.getWidth() / 2f, 64f, p);
        float w = c.getWidth(), hgt = c.getHeight(), gy = hgt * 0.78f;
        int scroll = (int) ((t * 3L) % 120L);
        for (int y = -120 + scroll; y < hgt; y += 120) {
          px(c, 16, y, 24, 70, 0xFF333333); px(c, w - 40, y + 40, 24, 70, 0xFF282828);
        }
        float dX = "unlock".equals(event) ? -eventT * 5f : ((t * 2f) % (w + 80f)) - 40f;
        float wX = "unlock".equals(event) ? w + eventT * 5f : w - ((t * 2.5f) % (w + 90f));
        px(c, dX, gy - 26, 28, 14, 0xFFCCCCCC); px(c, wX, gy - 22, 32, 14, 0xFFAAAAAA);
        float mx = w / 2f, bob = (t / 6) % 2 == 0 ? 0f : -6f;
        if ("charge".equals(event)) {
          px(c, mx - 14, gy - 18, 28, 18, 0xFFFFFFFF);
          px(c, mx + 28, gy - 14 + (t % 4), 16, 14, 0xFFFFFFFF);
        } else {
          px(c, mx - 10, gy - 44 + bob, 20, 32, 0xFFFFFFFF);
          px(c, mx - 8, gy - 58 + bob, 16, 14, 0xFFFFFFFF);
          if ("unlock".equals(event) && eventT < 35) {
            px(c, mx + 12, gy - 54, 34, 10, 0xFFFFFFFF);
            for (int i = 0; i < 6; i++) px(c, mx + i * 24, gy - 90 - eventT * 2 + (i % 2) * 14, 12, 8, 0xFFFFFFFF);
            px(c, mx - 30, gy - 78, 16, 12, 0xFFFFFFFF); px(c, mx + 14, gy - 78, 16, 12, 0xFFFFFFFF);
          }
        }
      } finally { if (c != null) getSurfaceHolder().unlockCanvasAndPost(c); }
    }
  }
}
