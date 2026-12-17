package org.example.rainbow;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class RainbowDisplay extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final int INNER_RADIUS = 150;

    private static final int ARC_STEP = 50;

    private static final int COLOR_COUNT = 7;

    public RainbowDisplay() {
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() + 100;

        ColorComponent red = new RedColor();
        ColorComponent orange = new OrangeDecorator(red);
        ColorComponent yellow = new YellowDecorator(orange);
        ColorComponent green = new GreenDecorator(yellow);

        ColorComponent blue = new BlueColor();
        ColorComponent cyan = new CyanDecorator(blue);
        ColorComponent purple = new PurpleDecorator(blue);

        ColorComponent[] colors = {red, orange, yellow, green, cyan, blue, purple};

        for (int i = 0; i < colors.length; i++) {
            int arcRadius = INNER_RADIUS + (COLOR_COUNT - 1 - i) * ARC_STEP;

            int arcX = centerX - arcRadius;
            int arcY = centerY - arcRadius;
            int arcWidth = arcRadius * 2;
            int arcHeight = arcRadius * 2;

            colors[i].draw(g2, arcX, arcY, arcWidth, arcHeight);
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 400);
    }
}
