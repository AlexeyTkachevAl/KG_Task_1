package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Clouds implements Drawable {
    private final List<Cloud> clouds = new ArrayList<>();

    private static class Cloud {
        int x, y;
        double scale;
        Cloud(int x, int y, double scale) {
            this.x = x; this.y = y; this.scale = scale;
        }
    }

    public Clouds(int maxWidth) {
        Random rnd = new Random();
        int count = 20;
        for (int i = 0; i < count; i++) {
            int cx = 80 + rnd.nextInt(maxWidth - 160);
            int cy = 50 + rnd.nextInt(180);
            double scale = 0.6 + rnd.nextDouble() * 0.7;
            clouds.add(new Cloud(cx, cy, scale));
        }
    }

    public void draw(Graphics2D g, int currentWidth) {
        for (Cloud c : clouds) {
            if (c.x < currentWidth + 100) {
                drawCloud(g, c.x, c.y, c.scale);
            }
        }
    }

    @Override
    public void draw(Graphics2D g) { }

    private void drawCloud(Graphics2D g, int x, int y, double scale) {
        int r = (int) (35 * scale);
        g.setColor(Color.WHITE);

        Path2D cloud = new Path2D.Double();
        cloud.moveTo(x - r * 2.2, y - r * 0.9);
        cloud.curveTo(x - r * 3.4, y - r * 0.9, x - r * 3.4, y, x - r * 2.6, y);
        cloud.lineTo(x + r * 2.6, y);
        cloud.curveTo(x + r * 3.4, y, x + r * 3.4, y - r * 0.9, x + r * 2.2, y - r * 0.9);
        cloud.curveTo(x + r * 2.5, y - r * 1.5, x + r * 2.0, y - r * 2.2, x + r * 1.4, y - r * 1.8);
        cloud.curveTo(x + r * 1.2, y - r * 3.2, x + r * 0.2, y - r * 3.2, x - r * 0.2, y - r * 2.0);
        cloud.curveTo(x - r * 0.5, y - r * 2.5, x - r * 1.5, y - r * 2.5, x - r * 2.2, y - r * 0.9);
        cloud.closePath();

        g.fill(cloud);
    }
}