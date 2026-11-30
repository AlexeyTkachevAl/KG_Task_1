package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;

public class TextLabel implements Drawable {
    private String text;
    private int centerX;
    private int centerY;

    public TextLabel(String text, int centerX, int centerY) {
        this.text = text;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public void setPosition(int x, int y) {
        this.centerX = x;
        this.centerY = y;
    }

    @Override
    public void draw(Graphics2D g) {
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        FontMetrics fm = g.getFontMetrics();
        int textWidth   = fm.stringWidth(text);
        int textAscent  = fm.getAscent();
        int textDescent = fm.getDescent();

        int x = centerX - textWidth / 2;
        int y = centerY + textAscent / 2 - textDescent / 2;

        g.setColor(new Color(40, 40, 40));
        g.drawString(text, x, y);
    }
}