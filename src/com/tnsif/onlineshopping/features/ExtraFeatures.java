package com.tnsif.onlineshopping.features;

import java.util.Scanner;

public class ExtraFeatures {

    private boolean dyslexiaMode = false;
    private boolean colorBlindMode = false;
    private boolean audioAlert = false;

    private Scanner sc = new Scanner(System.in);

    // Let user select extra features
    public void selectFeatures() {
        System.out.println("=== Select Extra Features ===");
        System.out.println("1. Dyslexia-Friendly Text Mode");
        System.out.println("2. Color-Blind Friendly Product Tags");
        System.out.println("3. Audio Alerts");
        System.out.println("4. Done");
        
        while (true) {
            System.out.print("Choose option (1-4): ");
            String input = sc.nextLine().trim();

            switch (input) {
                case "1":
                    dyslexiaMode = !dyslexiaMode;
                    System.out.println("Dyslexia-Friendly Mode: " + (dyslexiaMode ? "ON" : "OFF"));
                    break;
                case "2":
                    colorBlindMode = !colorBlindMode;
                    System.out.println("Color-Blind Friendly Tags: " + (colorBlindMode ? "ON" : "OFF"));
                    break;
                case "3":
                    audioAlert = !audioAlert;
                    System.out.println("Audio Alerts: " + (audioAlert ? "ON" : "OFF"));
                    break;
                case "4":
                    System.out.println("Feature selection complete.\n");
                    return;
                default:
                    System.out.println("Invalid input. Enter 1-4.");
            }
        }
    }

    // Display product name with selected modes
    public void displayProduct(String productName) {
        String displayName = productName;

        if (dyslexiaMode) {
            displayName = applyDyslexiaMode(displayName);
        }
        if (colorBlindMode) {
            displayName = applyColorBlindTags(displayName);
        }

        System.out.println(displayName);

        if (audioAlert) {
            playAudioAlert();
        }
    }

    // Dyslexia-friendly text simulation (spacing letters)
    private String applyDyslexiaMode(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            sb.append(c).append(' '); // add extra space
        }
        return sb.toString().toUpperCase(); // also uppercase for clarity
    }

    // Color-blind friendly tags simulation (add symbol)
    private String applyColorBlindTags(String text) {
        return "[*] " + text; // prepend a symbol for color-blind users
    }

    // Simple audio alert simulation
    private void playAudioAlert() {
        System.out.println("\007"); // beep in console (may work in some IDEs)
        // You can also integrate real audio using javax.sound.sampled if needed
    }

    // Getters for other classes if needed
    public boolean isDyslexiaMode() { return dyslexiaMode; }
    public boolean isColorBlindMode() { return colorBlindMode; }
    public boolean isAudioAlert() { return audioAlert; }
}
