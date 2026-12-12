package com.example;

import com.microsoft.playwright.Playwright;

public class InstallBrowsers {
    public static void main(String[] args) {
        System.out.println("Installing Playwright browsers...");
        try (Playwright playwright = Playwright.create()) {
            System.out.println("✅ Playwright browsers installed successfully!");
            System.out.println("Browsers are ready for use.");
        } catch (Exception e) {
            System.err.println("❌ Failed to install browsers: " + e.getMessage());
            e.printStackTrace();
        }
    }
}