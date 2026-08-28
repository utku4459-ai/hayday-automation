package com.hayday.automation;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button startButton;
    private Button stopButton;
    private HayDayAutomationService automationService;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        startButton = findViewById(R.id.btn_start);
        stopButton = findViewById(R.id.btn_stop);
        
        startButton.setOnClickListener(v -> startAutomation());
        stopButton.setOnClickListener(v -> stopAutomation());
        
        checkAccessibilityPermission();
    }
    
    private void startAutomation() {
        Intent intent = new Intent(this, HayDayAutomationService.class);
        startService(intent);
        Toast.makeText(this, "Otomasyon başlatıldı!", Toast.LENGTH_SHORT).show();
    }
    
    private void stopAutomation() {
        Intent intent = new Intent(this, HayDayAutomationService.class);
        stopService(intent);
        Toast.makeText(this, "Otomasyon durduruldu!", Toast.LENGTH_SHORT).show();
    }
    
    private void checkAccessibilityPermission() {
        Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
        startActivity(intent);
    }
}
