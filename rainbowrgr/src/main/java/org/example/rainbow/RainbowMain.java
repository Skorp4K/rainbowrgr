package org.example.rainbow;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public final class RainbowMain {

    private RainbowMain() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Радуга — Декоратор");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            RainbowDisplay rainbow = new RainbowDisplay();
            frame.add(rainbow);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
