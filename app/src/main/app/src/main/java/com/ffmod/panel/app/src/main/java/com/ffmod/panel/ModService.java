package com.ffmod.panel;
import android.app.Service; import android.content.Intent; import android.graphics.Color;
import android.graphics.PixelFormat; import android.os.IBinder; import android.view.Gravity;
import android.view.WindowManager; import android.widget.LinearLayout; import android.widget.Switch; import android.widget.TextView;
public class ModService extends Service {
    static { System.loadLibrary("hook"); }
    public native void initHook(); public native void toggleAimbot(boolean s);
    private WindowManager wm; private LinearLayout layout;
    @Override public void onCreate() {
        super.onCreate(); wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        layout = new LinearLayout(this); layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.parseColor("#DD111111")); layout.setPadding(40, 40, 40, 40);
        TextView t = new TextView(this); t.setText("FF PANEL"); t.setTextColor(Color.GREEN); t.setTextSize(20); layout.addView(t);
        Switch s = new Switch(this); s.setText("Aimbot Headlock"); s.setTextColor(Color.WHITE);
        s.setOnCheckedChangeListener((v, c) -> toggleAimbot(c)); layout.addView(s);
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START; lp.x = 100; lp.y = 200;
        wm.addView(layout, lp); initHook();
    }
    @Override public IBinder onBind(Intent i) { return null; }
}
