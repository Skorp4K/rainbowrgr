package org.example.rainbow;

import java.awt.Color;
import java.awt.Graphics;

public class PurpleDecorator extends ColorDecorator {

    public static final Color PURPLE = new Color(128, 0, 128);

    public PurpleDecorator(ColorComponent color) {
        super(color);
    }

    @Override
    public void draw(Graphics g, int x, int y, int width, int height) {
        super.draw(g, x, y, width, height);
        g.setColor(PURPLE);
        g.fillArc(x, y, width, height, 0, 180);
    }
}
