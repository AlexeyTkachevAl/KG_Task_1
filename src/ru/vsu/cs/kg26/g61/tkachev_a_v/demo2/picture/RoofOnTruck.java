package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;
import java.awt.geom.Path2D;

public class RoofOnTruck implements Drawable {
    private final Truck truck;

    private static final Color ROOF_FRONT = new Color(120, 135, 155);
    private static final Color ROOF_SIDE  = new Color(85, 100, 115);
    private static final Color ROOF_LINE  = new Color(70, 85, 100);
    private static final Color OUTLINE    = new Color(65, 65, 70);

    public RoofOnTruck(Truck truck) {
        this.truck = truck;
    }

    @Override
    public void draw(Graphics2D g) {
        int baseY = truck.getCargoTopY();
        int leftX  = truck.getCargoStartX() - 2;
        int rightX = truck.getCargoEndX() + 10;

        int w = rightX - leftX;
        int centerX = leftX + w / 2;

        int roofH = 70;
        int peakX = centerX;
        int peakY = baseY - roofH;
        int thickness = 15;

        Path2D roofTriangle = new Path2D.Double();
        roofTriangle.moveTo(leftX, baseY);
        roofTriangle.lineTo(peakX, peakY);
        roofTriangle.lineTo(rightX, baseY);
        roofTriangle.closePath();

        g.setColor(ROOF_FRONT);
        g.fill(roofTriangle);

        Path2D roofThickness = new Path2D.Double();
        roofThickness.moveTo(leftX, baseY);
        roofThickness.lineTo(rightX, baseY);
        roofThickness.lineTo(rightX, baseY + thickness);
        roofThickness.lineTo(leftX, baseY + thickness);
        roofThickness.closePath();

        g.setColor(ROOF_SIDE);
        g.fill(roofThickness);

        g.setColor(ROOF_LINE);
        g.setStroke(new BasicStroke(1.2f));

        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            double t = i / (double) (rows + 1);
            int y = (int) (baseY + (peakY - baseY) * t);
            int x1 = (int) (leftX + (peakX - leftX) * t);
            int x2 = (int) (rightX + (peakX - rightX) * t);
            g.drawLine(x1, y, x2, y);
        }

        int cols = 6;
        for (int i = 1; i < cols; i++) {
            double t = i / (double) cols;
            int xTop = (int) (leftX + w * t);
            int yTop = (int) (baseY + (peakY - baseY) * (1 - Math.abs(t - 0.5) * 2));
            g.drawLine(xTop, yTop, xTop, baseY);
        }

        g.setColor(OUTLINE);
        g.setStroke(new BasicStroke(1.5f));
        g.draw(roofTriangle);
        g.draw(roofThickness);

        int shadowY = baseY + thickness;
        GradientPaint roofShadowPaint = new GradientPaint(
                0, shadowY, new Color(0, 0, 0, 60),
                0, shadowY + 15, new Color(0, 0, 0, 0));
        g.setPaint(roofShadowPaint);
        g.fillRect(leftX, shadowY, w, 15);
    }
}