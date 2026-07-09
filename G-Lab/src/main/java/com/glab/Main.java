package com.glab;

import com.glab.database.DatabaseManager;
import com.glab.view.FenetrePrincipale;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        DatabaseManager.initialiserBase();

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new FenetrePrincipale().setVisible(true));
    }
}
