package com.shakib.screenoff;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class TapToSleepActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (ScreenOffAccessibilityService.isReady()
                && ScreenOffAccessibilityService.lockScreenAfterExit()) {
            finishAndRemoveTask();
            overridePendingTransition(0, 0);
        } else {
            startActivity(new Intent(this, SetupActivity.class));
            finish();
            overridePendingTransition(0, 0);
        }
    }
}
