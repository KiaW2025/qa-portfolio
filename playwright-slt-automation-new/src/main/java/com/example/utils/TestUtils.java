package com.example.utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestUtils {
    public static String getTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
    }
    
    public static void createDirectory(String path) {
        File directory = new File(path);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (created) {
                System.out.println("📁 Created directory: " + path);
            }
        }
    }
    
    public static void logInfo(String message) {
        System.out.println("ℹ️ " + message);
    }
    
    public static void logSuccess(String message) {
        System.out.println("✅ " + message);
    }
    
    public static void logError(String message) {
        System.err.println("❌ " + message);
    }
    
    public static void logWarning(String message) {
        System.out.println("⚠️ " + message);
    }
}