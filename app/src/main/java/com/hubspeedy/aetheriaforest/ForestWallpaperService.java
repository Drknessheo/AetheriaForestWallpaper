package com.hubspeedy.aetheriaforest;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;

public class ForestWallpaperService extends WallpaperService {
    @Override
    public Engine onCreateEngine() {
        return new ForestEngine();
    }

    private class ForestEngine extends Engine {
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final Paint bgPaint = new Paint();
        private final Paint treePaint = new Paint();
        private boolean visible = false;
        private float phase = 0f;

        private final Runnable drawRunner = new Runnable() {
            @Override
            public void run() {
                drawFrame();
            }
        };

        ForestEngine() {
            bgPaint.setColor(Color.rgb(8, 18, 14));
            treePaint.setColor(Color.rgb(46, 204, 113));
            treePaint.setStyle(Paint.Style.FILL);
        }

        @Override
        public void onVisibilityChanged(boolean visible) {
            this.visible = visible;
            handler.removeCallbacks(drawRunner);
            if (visible) {
                handler.post(drawRunner);
            }
        }

        @Override
        public void onSurfaceDestroyed(SurfaceHolder holder) {
            super.onSurfaceDestroyed(holder);
            visible = false;
            handler.removeCallbacks(drawRunner);
        }

        private void drawFrame() {
            SurfaceHolder holder = getSurfaceHolder();
            Canvas canvas = null;
            try {
                canvas = holder.lockCanvas();
                if (canvas != null) {
                    canvas.drawRect(0, 0, canvas.getWidth(), canvas.getHeight(), bgPaint);
                    float sway = (float) Math.sin(phase) * 18f;
                    float baseY = canvas.getHeight() * 0.78f;
                    for (int i = 0; i < 5; i++) {
                        float x = (canvas.getWidth() / 6f) * (i + 1);
                        canvas.drawRect(x - 10 + sway, baseY - 220, x + 10 + sway, baseY, treePaint);
                    }
                }
            } finally {
                if (canvas != null) {
                    holder.unlockCanvasAndPost(canvas);
                }
            }
            phase += 0.04f;
            if (visible) {
                handler.postDelayed(drawRunner, 33L);
            }
        }
    }
}
