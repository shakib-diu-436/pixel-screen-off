package com.shakib.screenoff;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class SetupActivity extends AppCompatActivity {
    private TextView tvStatus;
    private MaterialButton btnEnable;
    private MaterialButton btnTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setup);

        tvStatus = findViewById(R.id.tvStatus);
        btnEnable = findViewById(R.id.btnEnable);
        btnTest = findViewById(R.id.btnTest);

        btnEnable.setOnClickListener(v -> {
            Toast.makeText(this, "Turn on \"One-Tap Screen Off\"", Toast.LENGTH_LONG).show();
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
        });

        btnTest.setOnClickListener(v -> {
            if (ScreenOffAccessibilityService.isReady()) {
                finishAndRemoveTask();
                overridePendingTransition(0, 0);
                ScreenOffAccessibilityService.lockScreenAfterExit();
            } else {
                Toast.makeText(this, "Enable Accessibility Service first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        boolean enabled = ScreenOffAccessibilityService.isReady()
                || ScreenOffAccessibilityService.isServiceEnabled(this);
        if (enabled) {
            tvStatus.setText("Active! Tapping the Screen Off app icon will turn off the display immediately.");
            btnEnable.setText("Accessibility Settings");
            btnTest.setVisibility(View.VISIBLE);
        } else {
            tvStatus.setText("Enable \"One-Tap Screen Off\" in Accessibility so tapping the app icon turns the screen off immediately.");
            btnEnable.setText("Enable Accessibility Service");
            btnTest.setVisibility(View.GONE);
        }
    }
}
