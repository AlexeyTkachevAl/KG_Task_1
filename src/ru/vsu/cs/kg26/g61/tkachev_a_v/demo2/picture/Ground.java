package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;

public class Ground implements Drawable {
    private final int horizon;

    public Ground(int horizon) {
        this.horizon = horizon;
    }

    @Override
    public void draw(Graphics2D g) { }

    public void draw(Graphics2D g, int currentWidth, int currentHeight) {
        g.setColor(new Color(80, 160, 80));
        g.fillRect(0, horizon, currentWidth, currentHeight - horizon);

        int roadTopY = horizon + 110;
        int roadBottomY = horizon + 190;
        g.setColor(new Color(190, 195, 200));
        g.fillRect(0, roadTopY, currentWidth, roadBottomY - roadTopY);

        g.setColor(new Color(80, 160, 80));
        g.fillRect(0, roadBottomY, currentWidth, currentHeight - roadBottomY);
    }
}