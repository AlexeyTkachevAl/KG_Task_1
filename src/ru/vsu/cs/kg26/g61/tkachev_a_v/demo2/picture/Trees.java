package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;
import java.awt.geom.Path2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Trees implements Drawable {
    private final List<Tree> trees = new ArrayList<>();

    private static final int TREE_W = 80;
    private static final int TREE_H = 140;

    private static class Tree {
        int x, baseY;
        Tree(int x, int baseY) { this.x = x; this.baseY = baseY; }
    }

    public Trees(int horizon, int maxWidth) {
        Random rnd = new Random();
        int count = 30;
        for (int i = 0; i < count; i++) {
            int x = 20 + rnd.nextInt(maxWidth);
            int baseY = horizon + 10 + rnd.nextInt(80);
            trees.add(new Tree(x, baseY));
        }
    }

    public void draw(Graphics2D g, int currentWidth) {
        for (Tree tree : trees) {
            if (tree.x < currentWidth + 50) {
                drawPine(g, tree.x, tree.baseY, TREE_W, TREE_H);
            }
        }
    }

    @Override
    public void draw(Graphics2D g) { }

    private void drawPine(Graphics2D g, int x, int baseY, int w, int h) {
        g.setColor(new Color(110, 70, 40));
        g.fillRect(x - 5, baseY - h / 4, 10, h / 4);

        for (int i = 0; i < 3; i++) {
            int tw = w - i * 10;
            int ty = baseY - h / 4 - i * (h / 4);
            int th = h / 3;

            Path2D tri = new Path2D.Double();
            tri.moveTo(x, ty - th);
            tri.lineTo(x - tw / 2, ty);
            tri.lineTo(x + tw / 2, ty);
            tri.closePath();

            g.setColor(new Color(30 + i * 10, 90 + i * 15, 40 + i * 10));
            g.fill(tri);
        }
    }
}