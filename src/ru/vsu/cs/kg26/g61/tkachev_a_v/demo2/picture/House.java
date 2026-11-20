package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;

public class House implements Drawable {
    private final int baseY;

    private static final int C_X = 180, C_W = 300, C_H = 280;
    private static final int L_X = 60,  L_W = 120, L_H = 170;
    private static final int R_X = 480, R_W = 140, R_H = 170;

    private static final Color WALL       = new Color(235, 225, 160);
    private static final Color WALL_DARK  = new Color(215, 205, 140);
    private static final Color WALL_TOP   = new Color(245, 235, 175);
    private static final Color WALL_SIDE  = new Color(190, 180, 120);
    private static final Color FRAME      = new Color(120, 120, 120);
    private static final Color GLASS      = new Color(45, 80, 130);

    private static final Color PLINTH     = new Color(140, 140, 145);
    private static final Color PLINTH_DARK= new Color(110, 110, 115);

    public House(int baseY) {
        this.baseY = baseY;
    }

    @Override
    public void draw(Graphics2D g) {
        drawBlock(g, L_X, baseY - L_H, L_W, L_H, WALL_DARK);
        drawBlock(g, R_X, baseY - R_H, R_W, R_H, WALL_DARK);
        drawBlock(g, C_X, baseY - C_H, C_W, C_H, WALL);

        g.setColor(WALL_TOP);
        g.fillRect(C_X, baseY - C_H, C_W, 6);
        g.setColor(new Color(160, 150, 110));
        g.fillRect(C_X, baseY - C_H, C_W, 2);

        int winW = 45, winH = 80;
        int winY = baseY - C_H + 40;
        int gap  = 40;
        int totalW = winW * 2 + gap;
        int win1X = C_X + (C_W - totalW) / 2;
        int win2X = win1X + winW + gap;
        drawWindow(g, win1X, winY, winW, winH);
        drawWindow(g, win2X, winY, winW, winH);

        int lWinW = 90, lWinH = 100;
        int lWinX = L_X + (L_W - lWinW) / 2;
        int lWinY = baseY - L_H + 35;
        drawWindow(g, lWinX, lWinY, lWinW, lWinH);

        int rWinW = 90, rWinH = 100;
        int rWinX = R_X + (R_W - rWinW) / 2 - 10;
        int rWinY = baseY - R_H + 35;
        drawWindow(g, rWinX, rWinY, rWinW, rWinH);

        int doorW = 40, doorH = 90;
        int doorX = C_X + (C_W - doorW) / 2;
        g.setColor(new Color(110, 100, 85));
        g.fillRect(doorX, baseY - doorH, doorW, doorH);
        g.setColor(new Color(80, 70, 55));
        g.fillRect(doorX, baseY - doorH, doorW, 3);

        int plinthLeft = L_X - 5;
        int plinthRight = R_X + R_W + 5;
        int plinthWidth = plinthRight - plinthLeft;

        int plinthHeight = 35;
        int plinthY = baseY - 25;

        g.setColor(PLINTH);
        g.fillRect(plinthLeft, plinthY, plinthWidth, plinthHeight);

        g.setColor(PLINTH_DARK);
        g.fillRect(plinthLeft, plinthY, plinthWidth, 3);
    }

    private void drawBlock(Graphics2D g, int x, int y, int w, int h, Color color) {
        g.setColor(WALL_SIDE);
        g.fillRect(x + w - 8, y + 8, 8, h);
        g.setColor(color);
        g.fillRect(x, y, w, h);
        g.setColor(WALL_TOP);
        g.fillRect(x, y, w, 4);
    }

    private void drawWindow(Graphics2D g, int x, int y, int w, int h) {
        g.setColor(new Color(0, 0, 0, 30));
        g.fillRect(x + 4, y + 4, w, h);

        g.setColor(FRAME);
        g.fillRect(x - 2, y - 2, w + 4, h + 4);

        g.setColor(GLASS);
        g.fillRect(x, y, w, h);

        g.setColor(FRAME);
        g.fillRect(x + w / 2 - 1, y, 2, h);
        g.fillRect(x, y + h / 2 - 1, w, 2);
    }
}