package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;

public class Sky implements Drawable {
    private final int horizon;

    public Sky(int horizon) {
        this.horizon = horizon;
    }

    @Override
    public void draw(Graphics2D g) {
    }

    public void draw(Graphics2D g, int currentWidth, int currentHeight) {
        GradientPaint sky = new GradientPaint(
                0, 0, new Color(135, 206, 235),
                0, currentHeight, new Color(176, 224, 230));
        g.setPaint(sky);
        g.fillRect(0, 0, currentWidth, currentHeight);
    }
}