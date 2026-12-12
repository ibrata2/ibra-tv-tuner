package tv.ibra.tuner.launcher;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

/**
 * The strip under the top bar. What it shows depends on who the home screen is for ({@link Config#audience}):
 *   general, sports : today's matches with kick-off time and the channel they are usually on
 *   shia, sunni     : a live countdown to the next prayer (named the way each school says it), Hijri date, next occasion
 *   girls           : tonight's Arabic, Egyptian and Turkish series
 *   kids            : a greeting and today's cartoons (the moving character is {@link Mascot})
 */
final class Spot {

    interface Host {
        void openCategory(String cat);
        void openPrayer();
    }

    private final Activity a;
    private final Config cfg;
    private final Host host;
    private final boolean ar;
    private LinearLayout chips;
    private TextView countName, countTime, side1, side2, emptyV;

    Spot(Activity a, Config cfg, Host host) {
        this.a = a;
        this.cfg = cfg;
        this.host = host;
        this.ar = cfg.arabic();
    }

    private String s(String x, String y) { return ar ? x : y; }
    private int u(float v) { return Ui.u(a, v); }

    static String kind(Config cfg) {
        String au = cfg.audience;
        if ("shia".equals(au) || "sunni".equals(au)) return "prayer";
        if ("girls".equals(au)) return "series";
        if ("kids".equals(au)) return "kids";
        return "matches";
    }

    /** True when the strip needs today's football (so the feed refreshes it even if the category is hidden). */
    static boolean wantsMatches(Config cfg) { return cfg.showSpot && "matches".equals(kind(cfg)); }

    View build() {
        String k = kind(cfg);
        LinearLayout bar = new LinearLayout(a);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setClipChildren(false);
        bar.setClipToPadding(false);
        bar.setPadding(u(22), u(10), u(22), u(10));
        bar.setBackground(Ui.glass(a, cfg, 26));
        bar.setTag("spot");

        if ("prayer".equals(k)) buildPrayer(bar);
        else buildChips(bar, k);
        update();
        return bar;
    }

    // ------------------------------------------------------------------ prayer countdown

    private void buildPrayer(LinearLayout bar) {
        final LinearLayout main = new LinearLayout(a);
        main.setOrientation(LinearLayout.HORIZONTAL);
        main.setGravity(Gravity.CENTER_VERTICAL);
        main.setPadding(u(18), u(6), u(18), u(6));
        main.setTag("spot:prayer");
        GradientDrawable g = Ui.pill(a, Ui.alpha(Ui.accent(cfg), 0.16f), Ui.alpha(Ui.accent(cfg), 0.55f), 22);
        main.setBackground(g);
        Ui.focusable(a, cfg, main, g, 1.03f, null);
        main.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { host.openPrayer(); } });
        main.addView(Ui.icon(a, "i_mosque", Ui.accent(cfg), 54));
        LinearLayout t = new LinearLayout(a);
        t.setOrientation(LinearLayout.VERTICAL);
        t.setPadding(u(16), 0, u(22), 0);
        countName = Ui.tv(a, cfg, "", 24, true);
        t.addView(countName);
        TextView sub = Ui.tv(a, cfg, cfg.shiaSchool() ? s("المذهب الجعفري", "Ja'fari") : s("أهل السنة والجماعة", "Sunni"), 17, false);
        sub.setTextColor(Ui.muted(cfg));
        sub.setPadding(0, u(4), 0, 0);
        t.addView(sub);
        main.addView(t);
        countTime = Ui.tv(a, cfg, "", 52, true);
        countTime.setTextDirection(View.TEXT_DIRECTION_LTR);
        countTime.setTextColor(Ui.accent(cfg));
        countTime.setLetterSpacing(0.04f);
        main.addView(countTime);
        bar.addView(main);

        bar.addView(new View(a), new LinearLayout.LayoutParams(0, 1, 1));
        LinearLayout info = new LinearLayout(a);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        side1 = Ui.tv(a, cfg, "", 23, true);
        side2 = Ui.tv(a, cfg, "", 20, false);
        side2.setTextColor(Ui.muted(cfg));
        side2.setPadding(0, u(6), 0, 0);
        info.addView(side1);
        info.addView(side2);
        bar.addView(info);
    }

    // ------------------------------------------------------------------ chips (matches / series / kids)

    private void buildChips(LinearLayout bar, String k) {
        String title = "matches".equals(k) ? s("مباريات اليوم", "Today's matches")
                : "series".equals(k) ? s("مسلسلات الليلة", "Tonight's series") : greeting();
        String icon = "matches".equals(k) ? "i_ball" : "series".equals(k) ? "i_series" : "i_star";
        LinearLayout head = new LinearLayout(a);
        head.setOrientation(LinearLayout.VERTICAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout tl = Ui.iconText(a, cfg, icon, title, 26, 34, Ui.text(cfg));
        tl.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        head.addView(tl);
        TextView sub = Ui.tv(a, cfg, "matches".equals(k) ? s("الوقت بتوقيتك · القناة المعتادة", "your time · usual channel")
                : "series".equals(k) ? s("عربي · مصري · تركي", "Arabic · Egyptian · Turkish") : s("كارتون اليوم", "Today's cartoons"), 17, false);
        sub.setTextColor(Ui.muted(cfg));
        sub.setPadding(u(46), u(4), 0, 0);
        head.addView(sub);
        bar.addView(head, new LinearLayout.LayoutParams(u(330), -2));

        FrameLayout box = new FrameLayout(a);
        box.setClipChildren(true);
        HorizontalScrollView hs = new HorizontalScrollView(a);
        hs.setHorizontalScrollBarEnabled(false);
        hs.setClipToPadding(false);
        hs.setPadding(u(8), u(8), u(8), u(8));
        chips = new LinearLayout(a);
        chips.setOrientation(LinearLayout.HORIZONTAL);
        chips.setClipChildren(false);
        hs.addView(chips, new FrameLayout.LayoutParams(-2, -1));
        box.addView(hs, new FrameLayout.LayoutParams(-1, -1));
        emptyV = Ui.tv(a, cfg, "", 21, false);
        emptyV.setTextColor(Ui.muted(cfg));
        emptyV.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        box.addView(emptyV, new FrameLayout.LayoutParams(-1, -1));
        bar.addView(box, new LinearLayout.LayoutParams(0, -1, 1));
    }

    private String greeting() {
        int h = Calendar.getInstance(TimeZone.getTimeZone(cfg.tz)).get(Calendar.HOUR_OF_DAY);
        if (!ar) return h < 12 ? "Good morning, hero!" : h < 18 ? "Hi there, hero!" : "Good evening, hero!";
        return h < 12 ? "صباح الخير يا بطل!" : h < 18 ? "أهلاً يا بطل!" : "مساء الخير يا بطل!";
    }

    /** Refills the chips from cached data (call after a feed refresh). */
    void fill() {
        if (chips == null) return;
        String k = kind(cfg);
        chips.removeAllViews();
        List<Content.Item> list = new ArrayList<Content.Item>();
        final String openCat;
        if ("matches".equals(k)) {
            for (Content.Item it : Content.football(a, cfg)) if (!"FT".equals(it.year) && !"انتهت".equals(it.year)) list.add(it);
            openCat = "football";
        } else if ("series".equals(k)) {
            for (String c : new String[]{"turkish", "egyptian", "arabic"}) list.addAll(Content.limit(Content.items(a, cfg, c), 6));
            openCat = cfg.contentCats.isEmpty() ? "turkish" : cfg.contentCats.get(0);
        } else {
            list.addAll(Content.limit(Content.items(a, cfg, "kids"), 12));
            openCat = "kids";
        }
        for (int i = 0; i < list.size() && i < 14; i++) chips.addView(chip(list.get(i), k, openCat));
        if (list.isEmpty()) {
            emptyV.setText("matches".equals(k) ? s("ماكو مباريات اليوم بالدوريات الكبيرة، أو بعدها تتحمّل.", "No big-league matches today, or still loading.")
                    : s("تتحدّث القائمة من الإنترنت…", "Updating from the internet…"));
            emptyV.setVisibility(View.VISIBLE);
        } else emptyV.setVisibility(View.GONE);
    }

    private View chip(Content.Item it, String k, final String openCat) {
        LinearLayout c = new LinearLayout(a);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setGravity(Gravity.CENTER_VERTICAL | Gravity.START);
        c.setTag("spot:" + it.id);
        c.setPadding(u(20), u(8), u(20), u(8));
        boolean live = "match".equals(it.kind) && it.isNew;
        GradientDrawable g = Ui.pill(a, live ? Ui.alpha(Ui.accent(cfg), 0.30f) : Ui.glassFill(cfg), Ui.glassStroke(cfg), 20);
        c.setBackground(g);
        String top, bottom;
        if ("match".equals(it.kind)) {
            top = it.title;
            bottom = it.year + (it.overview.isEmpty() ? "" : "  ·  " + it.overview);
        } else {
            top = it.title;
            bottom = it.subtitle;
        }
        TextView t1 = Ui.tv(a, cfg, top, 22, true);
        t1.setSingleLine(true);
        t1.setMaxWidth(u(420));
        t1.setEllipsize(android.text.TextUtils.TruncateAt.END);
        c.addView(t1);
        TextView t2 = Ui.tv(a, cfg, bottom, 17, false);
        t2.setSingleLine(true);
        t2.setMaxWidth(u(420));
        t2.setEllipsize(android.text.TextUtils.TruncateAt.END);
        t2.setTextColor(live ? Ui.accent(cfg) : Ui.muted(cfg));
        t2.setPadding(0, u(4), 0, 0);
        c.addView(t2);
        Ui.focusable(a, cfg, c, g, 1.06f, null);
        c.setOnClickListener(new View.OnClickListener() { @Override public void onClick(View v) { host.openCategory(openCat); } });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -1);
        lp.setMarginEnd(u(14));
        c.setLayoutParams(lp);
        return c;
    }

    // ------------------------------------------------------------------ every second (countdown) / minute

    void update() {
        if (countTime == null) { if (chips != null && chips.getChildCount() == 0) fill(); return; }
        TimeZone tz = TimeZone.getTimeZone(cfg.tz);
        long now = System.currentTimeMillis();
        boolean sh = cfg.shiaSchool();
        Prayer.Next n = Prayer.next(now, cfg.lat, cfg.lon, tz, cfg.prayerMethod, cfg.prayerOffsets, cfg.prayerCombined);
        if (n == null) return;
        String name = Prayer.name(n.index, ar, cfg.prayerCombined, sh);
        countName.setText(ar ? "باقي على صلاة " + name : "Until " + name);
        long left = Math.max(0, (n.atMillis - now) / 1000);
        countTime.setText(String.format(java.util.Locale.US, "%02d:%02d:%02d", left / 3600, (left / 60) % 60, left % 60));
        Calendar today = Calendar.getInstance(tz);
        side1.setText(Prayer.hijriText(today, cfg.hijriOffset, ar));
        Prayer.Occasion o = Prayer.upcoming(today, cfg.hijriOffset, sh, ar);
        if (o == null) side2.setText("");
        else if (o.inDays == 0) side2.setText(s("اليوم: ", "Today: ") + o.name);
        else if (o.inDays == 1) side2.setText(s("غداً: ", "Tomorrow: ") + o.name);
        else side2.setText(ar ? "باقي " + days(o.inDays) + " على " + o.name : o.inDays + " days to " + o.name);
    }

    private static String days(int n) {
        if (n == 2) return "يومين";
        if (n >= 3 && n <= 10) return n + " أيام";
        return n + " يوم";
    }

    boolean ticksEverySecond() { return countTime != null; }
}
