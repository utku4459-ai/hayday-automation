package com.hayday.automation;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

public class HayDayAutomationService extends AccessibilityService {
    private static final String TAG = "HayDayAutomation";
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private volatile boolean isRunning = false;
    private static final long CHECK_INTERVAL = 2000; // 2 saniye
    
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (isRunning) {
            checkAndBuyItems();
        }
    }
    
    @Override
    public void onInterrupt() {
        Log.d(TAG, "Servis durduruldu");
    }
    
    public void startAutomation() {
        isRunning = true;
        Log.d(TAG, "Otomasyon başlatıldı");
        scheduleCheck();
    }
    
    public void stopAutomation() {
        isRunning = false;
        Log.d(TAG, "Otomasyon durduruldu");
    }
    
    private void scheduleCheck() {
        if (!isRunning) return;
        mainHandler.postDelayed(() -> {
            checkAndBuyItems();
            scheduleCheck();
        }, CHECK_INTERVAL);
    }
    
    private void checkAndBuyItems() {
        try {
            // Gazetede civata, civata bandı gibi ürünleri ara
            String[] targetItems = {"Bolt", "Nails", "Band"}; // İngilizce başlıklar
            
            for (String item : targetItems) {
                if (findAndClickItem(item)) {
                    Log.d(TAG, "Satın alındı: " + item);
                    Thread.sleep(500);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    private boolean findAndClickItem(String itemName) {
        // Accessibility node traversal ile ürün arama
        return searchAndClick(getRootInActiveWindow(), itemName);
    }
    
    private boolean searchAndClick(android.view.accessibility.AccessibilityNodeInfo node, String itemName) {
        if (node == null) return false;
        
        if (node.getText() != null && 
            node.getText().toString().toLowerCase().contains(itemName.toLowerCase())) {
            node.performAction(android.view.accessibility.AccessibilityNodeInfo.ACTION_CLICK);
            return true;
        }
        
        for (int i = 0; i < node.getChildCount(); i++) {
            if (searchAndClick(node.getChild(i), itemName)) {
                return true;
            }
        }
        
        return false;
    }
}
