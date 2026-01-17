package com.absensi;

import com.absensi.view.FormAbsensi;

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new FormAbsensi().setVisible(true);
        });
    }
}
