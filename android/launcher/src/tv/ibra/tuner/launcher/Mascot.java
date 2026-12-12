package tv.ibra.tuner.launcher;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;

import java.util.Random;

/**
 * "نونو" — the kids' edition character, drawn in code (an original design: a round sunny buddy with an antenna star).
 * It walks in from a random side (left, right, top or bottom), hops to a spot, waves and says something, then leaves
 * by another side. It never takes focus or touches, and stands still in a corner when effects are set to off.
 */
final class Mascot extends View {

    private static final String[] SAY_AR = {"أهلاً يا بطل!", "يلا نتفرج كارتون!", "اختار شي حلو!", "أنا نونو!", "شكد حلو اليوم!", "لا تقعد قريب من الشاشة 😉"};
    private static final String[] SAY_EN = {"Hi, hero!", "Cartoon time!", "Pick something fun!", "I'm Nono!", "What a great day!", "Not too close to the screen 😉"};

    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final Random rnd = new Random();
    private final boolean animated, ar;
    private final float size;
    private final long frameMs;
    private final Typeface face;

    // one trip: from (x0,y0) to (x1,y1), wave, then to (x2,y2)
    private float x0, y0, x1, y1, x2, y2;
    private long tripStart;
    private String say;
    private boolean running;
    private static final long WALK_IN = 3200, STAY = 4800, WALK_OUT = 3000, REST = 9000;

    Mascot(Context c, Config cfg) {
        super(c);
        // a light drawing, so it moves even on weak boxes (at 25 fps there); only "effects off" stops it
        this.animated = !"off".equals(cfg.effects);
        this.frameMs = Ui.lowEnd(c) ? 40 : 0;
        this.ar = cfg.arabic();
        this.size = Ui.u(c, 150);
        this.face = Ui.typeface(c, cfg, true);
        setFocusable(false);
        setClickable(false);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
    }

    void start() {
        running = true;
        tripStart = 0;
        postInvalidateOnAnimation();
    }

    void stop() { running = false; }

    @Override protected void onDetachedFromWindow() { stop(); super.onDetachedFromWindow(); }

    private void newTrip(int w, int h) {
        float m = size;
        // keep the waving spot near the edges so the character does not cover posters for long
        int side = rnd.nextInt(4), out = (side + 1 + rnd.nextInt(3)) % 4;
        float[] in = edge(side, w, h, m), ex = edge(out, w, h, m);
        x0 = in[0]; y0 = in[1]; x2 = ex[0]; y2 = ex[1];
        x1 = m * 0.9f + rnd.nextFloat() * (w - m * 1.8f);
        y1 = rnd.nextBoolean() ? h - m * 0.85f : h * (0.55f + rnd.nextFloat() * 0.25f);
        String[] says = ar ? SAY_AR : SAY_EN;
        say = says[rnd.nextInt(says.length)];
    }

    private float[] edge(int side, int w, int h, float m) {
        switch (side) {
            case 0: return new float[]{-m, h * (0.45f + rnd.nextFloat() * 0.45f)};          // left
            case 1: return new float[]{w + m, h * (0.45f + rnd.nextFloat() * 0.45f)};       // right
            case 2: return new float[]{m + rnd.nextFloat() * (w - 2 * m), -m};               // top (drops in)
            default: return new float[]{m + rnd.nextFloat() * (w - 2 * m), h + m};          // bottom (pops up)
        }
    }

    @Override protected void onDraw(Canvas cv) {
        int w = getWidth(), h = getHeight();
        if (w == 0) return;
        if (!animated) {
            if (say == null) { say = ar ? SAY_AR[0] : SAY_EN[0]; }
            drawBuddy(cv, w - size * 0.9f, h - size * 0.75f, 0, 0.5f, true);
            return;
        }
        long now = SystemClock.uptimeMillis();
        if (tripStart == 0 || now - tripStart > WALK_IN + STAY + WALK_OUT + REST) { tripStart = now; newTrip(w, h); }
        long t = now - tripStart;
        float x, y, hop = 0, wave = 0;
        boolean talk = false;
        if (t < WALK_IN) {
            float k = ease(t / (float) WALK_IN);
            x = x0 + (x1 - x0) * k; y = y0 + (y1 - y0) * k;
            hop = (float) Math.abs(Math.sin(t / 170.0)) * size * 0.12f;
        } else if (t < WALK_IN + STAY) {
            long s = t - WALK_IN;
            x = x1; y = y1;
            wave = (float) Math.sin(s / 140.0);
            hop = (float) Math.abs(Math.sin(s / 420.0)) * size * 0.03f;
            talk = s > 300;
        } else if (t < WALK_IN + STAY + WALK_OUT) {
            float k = ease((t - WALK_IN - STAY) / (float) WALK_OUT);
            x = x1 + (x2 - x1) * k; y = y1 + (y2 - y1) * k;
            hop = (float) Math.abs(Math.sin(t / 170.0)) * size * 0.12f;
        } else {                              // resting off screen: wake up now and then, draw nothing
            if (running) postInvalidateDelayed(400);
            return;
        }
        if (x > -size * 2) drawBuddy(cv, x, y - hop, wave, (t / 900f) % 1f, talk);
        if (running) { if (frameMs > 0) postInvalidateDelayed(frameMs); else postInvalidateOnAnimation(); }
    }

    private static float ease(float k) { return k < 0.5f ? 2 * k * k : 1 - (float) Math.pow(-2 * k + 2, 2) / 2; }

    /** Centre (cx, cy) is the middle of the body. */
    private void drawBuddy(Canvas cv, float cx, float cy, float wave, float blinkPhase, boolean talk) {
        float r = size * 0.42f;
        p.setShader(null);
        p.setStyle(Paint.Style.FILL);
        // shadow
        p.setColor(Color.argb(60, 0, 0, 0));
        cv.drawOval(new RectF(cx - r * 0.8f, cy + r * 0.95f, cx + r * 0.8f, cy + r * 1.15f), p);
        // feet
        p.setColor(0xFFF97316);
        cv.drawOval(new RectF(cx - r * 0.62f, cy + r * 0.72f, cx - r * 0.12f, cy + r * 1.02f), p);
        cv.drawOval(new RectF(cx + r * 0.12f, cy + r * 0.72f, cx + r * 0.62f, cy + r * 1.02f), p);
        // antenna with a star (wiggles while waving)
        float ax = cx + wave * r * 0.25f, ay = cy - r * 1.55f;
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(r * 0.08f);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setColor(0xFFFB923C);
        cv.drawLine(cx, cy - r * 0.9f, ax, ay + r * 0.18f, p);
        p.setStyle(Paint.Style.FILL);
        star(cv, ax, ay, r * 0.26f, 0xFFFDE047);
        // arms: one waves
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(r * 0.16f);
        p.setColor(0xFFFACC15);
        cv.drawLine(cx - r * 0.9f, cy + r * 0.1f, cx - r * 1.25f, cy + r * 0.45f, p);
        float wa = (float) Math.toRadians(-60 + wave * 25);
        cv.drawLine(cx + r * 0.9f, cy, cx + r * 0.9f + (float) Math.cos(wa) * r * 0.55f, cy + (float) Math.sin(wa) * r * 0.55f, p);
        p.setStyle(Paint.Style.FILL);
        // body
        p.setColor(0xFFFDE047);
        cv.drawCircle(cx, cy, r, p);
        p.setColor(0x33FFFFFF);
        cv.drawCircle(cx - r * 0.32f, cy - r * 0.38f, r * 0.34f, p);
        // eyes (blink now and then)
        boolean blink = blinkPhase > 0.94f;
        p.setColor(0xFF1F2937);
        if (blink) {
            p.setStrokeWidth(r * 0.07f);
            p.setStyle(Paint.Style.STROKE);
            cv.drawLine(cx - r * 0.45f, cy - r * 0.12f, cx - r * 0.15f, cy - r * 0.12f, p);
            cv.drawLine(cx + r * 0.15f, cy - r * 0.12f, cx + r * 0.45f, cy - r * 0.12f, p);
            p.setStyle(Paint.Style.FILL);
        } else {
            cv.drawCircle(cx - r * 0.3f, cy - r * 0.12f, r * 0.15f, p);
            cv.drawCircle(cx + r * 0.3f, cy - r * 0.12f, r * 0.15f, p);
            p.setColor(Color.WHITE);
            cv.drawCircle(cx - r * 0.25f, cy - r * 0.18f, r * 0.05f, p);
            cv.drawCircle(cx + r * 0.35f, cy - r * 0.18f, r * 0.05f, p);
        }
        // cheeks + smile
        p.setColor(0x66FB7185);
        cv.drawCircle(cx - r * 0.55f, cy + r * 0.18f, r * 0.13f, p);
        cv.drawCircle(cx + r * 0.55f, cy + r * 0.18f, r * 0.13f, p);
        p.setColor(0xFF1F2937);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(r * 0.07f);
        RectF mouth = new RectF(cx - r * 0.25f, cy + r * 0.02f, cx + r * 0.25f, cy + r * 0.38f);
        cv.drawArc(mouth, 20, 140, false, p);
        p.setStyle(Paint.Style.FILL);
        if (talk && say != null) bubble(cv, cx, cy - r * 1.95f, say);
    }

    private void star(Canvas cv, float cx, float cy, float r, int color) {
        path.reset();
        for (int i = 0; i < 10; i++) {
            double ang = Math.PI / 2 + i * Math.PI / 5;
            float rr = i % 2 == 0 ? r : r * 0.45f;
            float x = cx + (float) Math.cos(ang) * rr, y = cy - (float) Math.sin(ang) * rr;
            if (i == 0) path.moveTo(x, y); else path.lineTo(x, y);
        }
        path.close();
        p.setColor(color);
        cv.drawPath(path, p);
    }

    private void bubble(Canvas cv, float cx, float bottom, String text) {
        p.setTypeface(face);
        p.setTextSize(size * 0.2f);
        float tw = p.measureText(text), pad = size * 0.12f, th = size * 0.2f;
        float left = Math.max(pad, Math.min(getWidth() - tw - 3 * pad, cx - tw / 2 - pad));
        RectF b = new RectF(left, bottom - th - 2 * pad, left + tw + 2 * pad, bottom);
        p.setColor(Color.WHITE);
        cv.drawRoundRect(b, pad * 1.3f, pad * 1.3f, p);
        path.reset();
        path.moveTo(cx - pad * 0.6f, bottom - 1);
        path.lineTo(cx + pad * 0.6f, bottom - 1);
        path.lineTo(cx, bottom + pad * 0.9f);
        path.close();
        cv.drawPath(path, p);
        p.setColor(0xFF1F2937);
        cv.drawText(text, b.left + pad, b.bottom - pad - p.descent() * 0.4f, p);
    }
}
