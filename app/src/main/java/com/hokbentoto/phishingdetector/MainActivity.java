package com.hokbentoto.phishingdetector;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status, progress, activity;
    private Button start, stop;
    private int green = Color.rgb(22,163,106);
    private int white = Color.WHITE;
    private int muted = Color.rgb(166,182,204);
    private int navy = Color.rgb(16,24,39);

    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(navy);
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(24,28,24,24); root.setBackgroundColor(navy);
        scroll.addView(root); setContentView(scroll);
        TextView title = text("PHISHING DETECTOR", 24, white, true); root.addView(title);
        root.addView(text("GOOGLE SEARCH MONITORING  •  HOKBENTOTO", 11, muted, true));
        space(24);
        panel("MONITORING STATUS", "READY");
        status = (TextView) root.getChildAt(root.getChildCount()-1);
        space(14);
        panel("SCAN PROGRESS", "0 / 10 RANK");
        progress = (TextView) root.getChildAt(root.getChildCount()-1);
        space(18);
        start = new Button(this); start.setText("▶  START SCANNING"); start.setTextColor(white); start.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green)); root.addView(start, match());
        stop = new Button(this); stop.setText("■  STOP"); stop.setEnabled(false); root.addView(stop, match());
        space(18);
        root.addView(text("HASIL PEMERIKSAAN", 16, white, true));
        activity = text("Belum ada hasil. Mesin scanner server belum dikonfigurasi.", 13, muted, false); root.addView(activity);
        start.setOnClickListener(v -> {
            status.setText("SIAP DIHUBUNGKAN");
            progress.setText("0 / 10 RANK");
            activity.setText("Antarmuka APK aktif. Untuk pemindaian Google sungguhan, hubungkan server scanner dan API pencarian terlebih dahulu. Belum ada website yang dipindai atau dinyatakan phishing.");
            start.setEnabled(false); stop.setEnabled(true);
        });
        stop.setOnClickListener(v -> { status.setText("STOPPED"); activity.setText("Pemindaian dihentikan. Belum ada sesi scanner server yang berjalan."); start.setEnabled(true); stop.setEnabled(false); });
    }
    private void panel(String label, String value) {
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(18,16,18,16); box.setBackgroundColor(Color.rgb(30,43,64));
        TextView a = text(label, 11, muted, true); TextView b = text(value, 23, white, true); box.addView(a); box.addView(b); root.addView(box, match());
    }
    private TextView text(String s, int size, int color, boolean bold) { TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); if(bold)t.setTypeface(null, Typeface.BOLD); t.setPadding(0,5,0,5); return t; }
    private void space(int h) { View v = new View(this); root.addView(v, new LinearLayout.LayoutParams(1,h)); }
    private LinearLayout.LayoutParams match() { return new LinearLayout.LayoutParams(-1,-2); }
}
