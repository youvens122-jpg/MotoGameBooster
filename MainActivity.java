package com.motobooster;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root;
    int blue = Color.rgb(21,101,192);
    public void onCreate(Bundle b) { super.onCreate(b); build(); }
    void build() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(24,28,24,24); root.setBackgroundColor(Color.rgb(245,247,250));
        scroll.addView(root); setContentView(scroll);
        TextView title = new TextView(this); title.setText("Moto Game Booster"); title.setTextSize(27); title.setTextColor(Color.rgb(16,42,67)); title.setTypeface(null,1); root.addView(title);
        TextView sub = new TextView(this); sub.setText("Simple tools to prepare your phone for gaming"); sub.setTextSize(15); sub.setTextColor(Color.DKGRAY); sub.setPadding(0,8,0,20); root.addView(sub);
        button("Open Roblox", v -> openRoblox());
        button("Phone gaming settings", v -> show("For smoother play, close unused apps, turn on Do Not Disturb, and use a stable Wi-Fi connection. Lower Roblox graphics in the in-game settings if needed."));
        button("Free up storage", v -> { try { startActivity(new Intent(android.provider.Settings.ACTION_INTERNAL_STORAGE_SETTINGS)); } catch(Exception e) { startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS)); } });
        button("Cooling tips", v -> show("Avoid playing while charging when possible. Remove thick phone cases, keep the phone out of direct sunlight, and pause if it gets hot."));
        button("Quick checklist", v -> show("Before playing:\n\n• Close apps you are not using\n• Keep some storage free\n• Use a reliable Wi-Fi connection\n• Lower Roblox graphics if FPS drops\n• Let the phone cool down"));
        TextView note = new TextView(this); note.setText("Note: This app cannot change Android CPU/GPU limits or guarantee higher FPS. It provides shortcuts and practical tips only."); note.setTextSize(13); note.setTextColor(Color.DKGRAY); note.setPadding(4,20,4,8); root.addView(note);
    }
    interface Click { void run(View v); }
    void button(String s, Click c) { Button b = new Button(this); b.setText(s); b.setAllCaps(false); b.setTextSize(16); b.setOnClickListener(v -> c.run(v)); LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=12; root.addView(b,p); }
    void show(String s) { new AlertDialog.Builder(this).setMessage(s).setPositiveButton("OK",null).show(); }
    void openRoblox() { Intent i = getPackageManager().getLaunchIntentForPackage("com.roblox.client"); if(i != null) startActivity(i); else show("Roblox is not installed. Install Roblox from Google Play, then try again."); }
}
