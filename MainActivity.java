package com.brawlcontrol.menu;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(8, 10, 14);
    private final int PANEL = Color.rgb(20, 19, 30);
    private final int PURPLE = Color.rgb(183, 100, 255);
    private final int GREEN = Color.rgb(125, 255, 145);
    private LinearLayout content, tabs;
    private String current = "ALL";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(18), dp(16), dp(12));
        root.setBackgroundColor(BG);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setOrientation(LinearLayout.HORIZONTAL);

        TextView brand = text("BRAWL CONTROL", 21, Color.WHITE, true);
        header.addView(brand, new LinearLayout.LayoutParams(0, -2, 1));
        TextView version = text("V1.0", 11, GREEN, true);
        header.addView(version);
        root.addView(header);

        TextView subtitle = text("PURPLE × GREEN  /  TRAINING MENU", 10, PURPLE, true);
        subtitle.setPadding(0, dp(5), 0, dp(18));
        root.addView(subtitle);

        tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        String[] names = {"ALL", "COMBAT", "VISUAL", "TOOLS", "SECURITY"};
        for (String name : names) {
            TextView tab = text(name, 9, Color.WHITE, true);
            tab.setGravity(Gravity.CENTER);
            tab.setPadding(dp(8), dp(12), dp(8), dp(12));
            tab.setBackground(round(PANEL, PURPLE, 1, 10));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1);
            lp.setMargins(dp(2), 0, dp(2), dp(10));
            tabs.addView(tab, lp);
            tab.setOnClickListener(v -> showPage(name));
        }
        root.addView(tabs);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        TextView footer = text("STANDALONE DEMO  •  NO GAME CONNECTION", 9, GREEN, true);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(14), 0, dp(2));
        root.addView(footer);

        setContentView(root);
        showPage("ALL");
    }

    private void showPage(String page) {
        current = page;
        content.removeAllViews();
        String[][] rows;
        switch (page) {
            case "COMBAT":
                rows = new String[][] {
                    {"Aim Trainer", "Local precision practice"},
                    {"Dodge Trainer", "Reaction-time exercise"},
                    {"Target Practice", "Tap targets in this demo"}
                }; break;
            case "VISUAL":
                rows = new String[][] {
                    {"Training Overlay", "Demo-only visual guide"},
                    {"Target Markers", "Fictional targets in this app"},
                    {"Color Theme", "Purple and green neon"}
                }; break;
            case "TOOLS":
                rows = new String[][] {
                    {"Reaction Test", "Measure your response time"},
                    {"Session Counter", "Track practice sessions"},
                    {"Local Notes", "Keep personal training notes"}
                }; break;
            case "SECURITY":
                rows = new String[][] {
                    {"App Integrity", "Demo status: local only"},
                    {"Audit Log", "No external process inspection"},
                    {"Privacy Guard", "No account credentials collected"}
                }; break;
            default:
                rows = new String[][] {
                    {"Aim Trainer", "Local precision practice"},
                    {"Dodge Trainer", "Reaction-time exercise"},
                    {"Target Practice", "Tap targets in this demo"},
                    {"Visual Guides", "Independent training visuals"},
                    {"App Integrity", "Check this demo's local settings"},
                    {"Privacy Guard", "No game access or credentials"}
                };
        }

        TextView heading = text(page + " MODULES", 12, PURPLE, true);
        heading.setPadding(0, dp(5), 0, dp(12));
        content.addView(heading);

        for (String[] item : rows) addModule(item[0], item[1]);

        if (page.equals("COMBAT") || page.equals("ALL")) {
            Button practice = new Button(this);
            practice.setText("OPEN AIM TRAINER");
            practice.setTextColor(Color.BLACK);
            practice.setAllCaps(false);
            practice.setBackground(round(GREEN, GREEN, 0, 12));
            practice.setOnClickListener(v -> openTrainer());
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(52));
            lp.setMargins(0, dp(12), 0, dp(16));
            content.addView(practice, lp);
        }
    }

    private void addModule(String name, String description) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(dp(14), dp(12), dp(12), dp(12));
        card.setBackground(round(PANEL, 0xFF342746, 1, 12));

        LinearLayout labels = new LinearLayout(this);
        labels.setOrientation(LinearLayout.VERTICAL);
        labels.addView(text(name, 14, Color.WHITE, true));
        TextView desc = text(description, 10, 0xFFAAA2B8, false);
        desc.setPadding(0, dp(5), 0, 0);
        labels.addView(desc);
        card.addView(labels, new LinearLayout.LayoutParams(0, -2, 1));

        Switch toggle = new Switch(this);
        toggle.setChecked(false);
        toggle.setText(" ");
        toggle.setOnCheckedChangeListener((button, checked) ->
            Toast.makeText(this, checked ? "Demo ativada" : "Demo desativada",
                Toast.LENGTH_SHORT).show());
        card.addView(toggle);

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 0, 0, dp(9));
        content.addView(card, lp);
    }

    private void openTrainer() {
        content.removeAllViews();
        TextView title = text("AIM TRAINER", 18, GREEN, true);
        content.addView(title);
        TextView info = text("Treino independente: toque nos alvos que aparecem. Nada é enviado ao Brawl Stars.", 12, Color.LTGRAY, false);
        info.setPadding(0, dp(8), 0, dp(14));
        content.addView(info);

        FrameLayout arena = new FrameLayout(this);
        arena.setBackground(round(0xFF10131B, PURPLE, 1, 12));
        TextView target = text("✦", 34, GREEN, true);
        target.setGravity(Gravity.CENTER);
        FrameLayout.LayoutParams tp = new FrameLayout.LayoutParams(dp(60), dp(60));
        tp.gravity = Gravity.CENTER;
        arena.addView(target, tp);
        target.setOnClickListener(v -> {
            FrameLayout.LayoutParams p = (FrameLayout.LayoutParams) target.getLayoutParams();
            p.gravity = Gravity.TOP | Gravity.LEFT;
            p.leftMargin = dp((int)(Math.random() * 180));
            p.topMargin = dp((int)(Math.random() * 230));
            target.setLayoutParams(p);
            Toast.makeText(this, "Acerto no treino!", Toast.LENGTH_SHORT).show();
        });
        content.addView(arena, new LinearLayout.LayoutParams(-1, dp(330)));
        Button back = new Button(this);
        back.setText("VOLTAR AO MENU");
        back.setOnClickListener(v -> showPage("ALL"));
        content.addView(back);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private GradientDrawable round(int color, int stroke, int width, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (width > 0) d.setStroke(dp(width), stroke);
        return d;
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
