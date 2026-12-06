package com.kkyelox.hava;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/** Site ile ortak renk skalası: sıcaklık (soğuk mor-mavi → sıcak kırmızı) ve yağış olasılığı. */
public final class Palette {
    private Palette() {}

    // site ile aynı duraklar (°C → renk)
    static final double[] T = {-10, 0, 8, 15, 21, 27, 34};
    static final int[] C = {0xFF818CF8, 0xFF60A5FA, 0xFF22D3EE, 0xFF34D399, 0xFFFACC15, 0xFFFB923C, 0xFFEF4444};

    static int mix(int a, int b, double f) {
        f = Math.max(0, Math.min(1, f));
        int r = (int) Math.round(((a >> 16) & 255) * (1 - f) + ((b >> 16) & 255) * f);
        int g = (int) Math.round(((a >> 8) & 255) * (1 - f) + ((b >> 8) & 255) * f);
        int bl = (int) Math.round((a & 255) * (1 - f) + (b & 255) * f);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    /** Sıcaklığın skaladaki rengi. */
    public static int temp(double t) {
        if (Double.isNaN(t)) return 0xFFFFFFFF;
        if (t <= T[0]) return C[0];
        for (int i = 1; i < T.length; i++) if (t <= T[i]) return mix(C[i - 1], C[i], (t - T[i - 1]) / (T[i] - T[i - 1]));
        return C[C.length - 1];
    }

    /** Koyu zeminde okunur açık ton (yazılar için). */
    public static int tempText(double t) { return Double.isNaN(t) ? 0xFFFFFFFF : mix(temp(t), 0xFFFFFFFF, 0.45); }

    /** Yağış olasılığı yazısı: olasılık arttıkça turkuazdan maviye-mora koyulaşan açık tonlar. */
    public static int pop(double p) {
        if (p >= 0.8) return 0xFFC7D2FE;
        if (p >= 0.6) return 0xFFBFDBFE;
        if (p >= 0.4) return 0xFFBAE6FD;
        return 0xFFA5F3FC;
    }

    /** min–max sıcaklık çubuğu: sönük iz + skalaya göre renklenmiş aralık (+ istenirse şimdiki sıcaklık noktası). */
    public static Bitmap bar(double lo, double hi, double mn, double mx, double now, float wDp) {
        float d = Resources.getSystem().getDisplayMetrics().density;
        int W = Math.max(40, Math.min(600, Math.round(wDp * d))), H = Math.max(6, Math.round(7 * d));
        Bitmap b = Bitmap.createBitmap(W, H, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        float r = H / 2f;
        p.setColor(0x33FFFFFF);
        c.drawRoundRect(new RectF(0, 0, W, H), r, r, p);
        if (!Double.isNaN(mn) && !Double.isNaN(mx) && hi > lo) {
            float x0 = (float) ((mn - lo) / (hi - lo) * W), x1 = (float) ((mx - lo) / (hi - lo) * W);
            if (x1 - x0 < H) { float m = (x0 + x1) / 2; x0 = Math.max(0, m - H / 2f); x1 = Math.min(W, x0 + H); }
            p.setShader(new LinearGradient(x0, 0, x1, 0, temp(mn), temp(mx), Shader.TileMode.CLAMP));
            c.drawRoundRect(new RectF(x0, 0, x1, H), r, r, p);
            p.setShader(null);
            if (!Double.isNaN(now)) {
                float xn = (float) ((now - lo) / (hi - lo) * W);
                xn = Math.max(r, Math.min(W - r, xn));
                p.setColor(0xFFFFFFFF);
                c.drawCircle(xn, r, r, p);
                p.setColor(0xFF0F172A);
                c.drawCircle(xn, r, r * 0.45f, p);
            }
        }
        return b;
    }
}
