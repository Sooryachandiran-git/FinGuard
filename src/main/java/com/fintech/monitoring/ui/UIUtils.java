package com.fintech.monitoring.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Utility class to apply a consistent light theme across the Swing UI.
 * Uses the Nimbus Look‑And‑Feel with custom colors to keep the interface bright
 * and modern. All UI components should call {@code UIUtils.applyLightTheme()}
 * before they are created.
 */
public class UIUtils {
    public static void applyLightTheme() {
        try {
            // Set Nimbus Look‑And‑Feel (light by default)
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
            // Override some defaults for a cleaner light appearance
            UIManager.put("control", new Color(240, 240, 240)); // background of panels
            UIManager.put("info", new Color(240, 240, 240));
            UIManager.put("nimbusBase", new Color(50, 50, 50));
            UIManager.put("nimbusAlertYellow", new Color(255, 220, 0));
            UIManager.put("nimbusDisabledText", new Color(150, 150, 150));
            UIManager.put("nimbusFocus", new Color(115, 164, 209));
            UIManager.put("nimbusGreen", new Color(176, 179, 50));
            UIManager.put("nimbusInfoBlue", new Color(66, 139, 221));
            UIManager.put("nimbusLightBackground", new Color(255, 255, 255));
            UIManager.put("nimbusOrange", new Color(191, 98, 4));
            UIManager.put("nimbusRed", new Color(169, 46, 34));
            UIManager.put("nimbusSelectedText", new Color(255, 255, 255));
            UIManager.put("nimbusSelectionBackground", new Color(57, 105, 138));
            UIManager.put("text", Color.BLACK);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
