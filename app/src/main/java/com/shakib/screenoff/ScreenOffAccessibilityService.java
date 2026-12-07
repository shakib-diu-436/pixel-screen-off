package com.shakib.screenoff;

import android.accessibilityservice.AccessibilityService;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityEvent;

import java.lang.ref.WeakReference;

public class ScreenOffAccessibilityService extends AccessibilityService {
    private static volatile WeakReference<ScreenOffAccessibilityService> activeInstance =
            new WeakReference<>(null);
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        activeInstance = new WeakReference<>(this);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override
    public void onInterrupt() {
    }

    @Override
    public boolean onUnbind(android.content.Intent intent) {
        activeInstance = new WeakReference<>(null);
        return super.onUnbind(intent);
    }

    @Override
    public void onDestroy() {
        activeInstance = new WeakReference<>(null);
        super.onDestroy();
    }

    public static boolean isReady() {
        return activeInstance.get() != null;
    }

    public static boolean isServiceEnabled(Context context) {
        String expected = new ComponentName(context, ScreenOffAccessibilityService.class)
                .flattenToString();
        String enabled = Settings.Secure.getString(
                context.getContentResolver(),
                Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        );
        if (TextUtils.isEmpty(enabled)) {
            return false;
        }
        TextUtils.SimpleStringSplitter splitter = new TextUtils.SimpleStringSplitter(':');
        splitter.setString(enabled);
        while (splitter.hasNext()) {
            if (splitter.next().equalsIgnoreCase(expected)) {
                return true;
            }
        }
        return false;
    }

    public static boolean lockScreenAfterExit() {
        ScreenOffAccessibilityService service = activeInstance.get();
        if (service == null) {
            return false;
        }
        mainHandler.postDelayed(() -> {
            ScreenOffAccessibilityService s = activeInstance.get();
            if (s != null) {
                s.performGlobalAction(AccessibilityService.GLOBAL_ACTION_LOCK_SCREEN);
            }
        }, 70L);
        return true;
    }
}
