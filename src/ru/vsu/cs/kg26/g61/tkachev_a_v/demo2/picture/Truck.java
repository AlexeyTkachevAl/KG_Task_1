package ru.vsu.cs.kg26.g61.tkachev_a_v.demo2.picture;

import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;

public class Truck implements Drawable {
    private int x;
    private int baseY;

    private static final Color BODY        = new Color(240, 220, 125);
    private static final Color BODY_DARK   = new Color(210, 190, 100);
    private static final Color CABIN_BASE  = new Color(240, 220, 125);
    private static final Color CABIN_SHADE = new Color(215, 195, 105);
    private static final Color GLASS       = new Color(50, 85, 130);
    private static final Color GLASS_FRAME = new Color(30, 50, 80);
    private static final Color OUTLINE     = new Color(65, 65, 70);
    private static final Color TIRE        = new Color(35, 35, 38);
    private static final Color RIM         = new Color(170, 175, 180);
    private static final Color RIM_D       = new Color(90, 95, 100);
    private static final Color STEP_COLOR  = new Color(145, 150, 155);
    private static final Color STEP_OUTLINE= new Color(100, 105, 110);

    private static final Color HEADLIGHT_WHITE  = new Color(245, 250, 255);
    private static final Color HEADLIGHT_ORANGE = new Color(255, 160, 50);
    private static final Color HEADLIGHT_FRAME  = new Color(60, 60, 65);

    private static final Color BUMPER_COLOR     = new Color(130, 135, 140);
    private static final Color BUMPER_OUTLINE   = new Color(85, 90, 95);

    private static final int CABIN_W   = 150;
    private static final int CABIN_NOSE_OFFSET = 24;
    private static final int CABIN_WINDSHIELD_OFFSET = 55;

    private static final int GAP       = 8;
    private static final int CARGO_X   = CABIN_W + GAP;
    private static final int CARGO_W   = 350;
    private static final int CARGO_H   = 51;
    private static final int FRAME_Y   = 65;

    private static final int CABIN_H   = 190;
    private static final int CABIN_ROOF_OFFSET = 10;
    private static final int CABIN_SLOPE_BOTTOM = 90;

    private static final int WHEEL_R_F = 30;
    private static final int WHEEL_R_R = 32;

    private static final int FRONT_CX = 85;
    private static final int REAR_CX1 = 380;
    private static final int REAR_CX2 = 455;

    public Truck(int x, int baseY) {
        this.x = x;
        this.baseY = baseY;
    }

    public void setPosition(int newX, int newBaseY) {
        this.x = newX;
        this.baseY = newBaseY;
    }

    public int getCargoTopY()   { return baseY - FRAME_Y - CARGO_H; }
    public int getCargoStartX() { return x + CARGO_X; }
    public int getCargoEndX()   { return x + CARGO_X + CARGO_W; }

    public int getCargoCenterX() { return getCargoStartX() + CARGO_W / 2; }
    public int getCargoCenterY() { return getCargoTopY() + CARGO_H / 2; }

    @Override
    public void draw(Graphics2D g) {
        drawShadow(g);
        drawWheels(g);
        drawStep(g);
        drawCargo(g);
        drawCabin(g);
    }

    private void drawShadow(Graphics2D g) {
        int shadowY = baseY - 5;
        int shadowHeight = 20;
        RadialGradientPaint shadowPaint = new RadialGradientPaint(
                new Point(x + 250, shadowY + shadowHeight / 2),
                300,
                new float[]{0f, 1f},
                new Color[]{new Color(0, 0, 0, 80), new Color(0, 0, 0, 0)}
        );
        g.setPaint(shadowPaint);
        g.fillOval(x - 30, shadowY, 560, shadowHeight);
    }

    private void drawCargo(Graphics2D g) {
        int bx = getCargoStartX();
        int by = getCargoTopY();
        int bw = CARGO_W;
        int bh = CARGO_H;

        g.setColor(BODY);
        g.fillRect(bx, by, bw, bh);
        g.setColor(new Color(0, 0, 0, 25));
        g.fillRect(bx, by, bw, 3);
        g.setColor(BODY_DARK);
        g.fillRect(bx, by + bh - 15, bw, 15);

        g.setColor(OUTLINE);
        g.setStroke(new BasicStroke(4.0f));
        g.drawRect(bx, by, bw, bh);
    }

    private void drawCabin(Graphics2D g) {
        int cTop = baseY - CABIN_H;
        int cBot = baseY - WHEEL_R_F - 5;
        int cTopRoof = cTop + CABIN_ROOF_OFFSET;

        int noseX          = x + CABIN_NOSE_OFFSET;
        int windshieldTopX = x + CABIN_WINDSHIELD_OFFSET;
        int backX          = x + CABIN_W;

        int slopeTopX = windshieldTopX;
        int slopeTopY = cTopRoof;
        int slopeBotX = noseX;
        int slopeBotY = cTop + CABIN_SLOPE_BOTTOM;

        int cornerRadius = 8;
        double slopeLen = Math.hypot(slopeTopX - slopeBotX, slopeTopY - slopeBotY);
        double slopeUx = (slopeTopX - slopeBotX) / slopeLen;
        double slopeUy = (slopeTopY - slopeBotY) / slopeLen;

        int startCurveX = (int) Math.round(slopeTopX - slopeUx * cornerRadius);
        int startCurveY = (int) Math.round(slopeTopY - slopeUy * cornerRadius);
        int endCurveX = slopeTopX + cornerRadius;
        int endCurveY = slopeTopY;

        Path2D cabin = new Path2D.Double();
        cabin.moveTo(noseX, cBot);
        cabin.lineTo(slopeBotX, slopeBotY);
        cabin.lineTo(startCurveX, startCurveY);
        cabin.quadTo(slopeTopX, slopeTopY, endCurveX, endCurveY);
        cabin.lineTo(backX - 5, cTopRoof);
        cabin.curveTo(backX, cTopRoof, backX, cTopRoof + 10, backX, cTopRoof + 15);
        cabin.lineTo(backX, cBot);
        cabin.closePath();

        int archCx = x + FRONT_CX;
        int archCy = baseY - WHEEL_R_F + 4;
        int archR  = WHEEL_R_F + 6;

        Area cabinArea = new Area(cabin);
        Ellipse2D arch = new Ellipse2D.Double(
                archCx - archR, archCy - archR, archR * 2, archR * 2);
        cabinArea.subtract(new Area(arch));

        GradientPaint cabGrad = new GradientPaint(x, cTop, CABIN_BASE, x, cBot, CABIN_SHADE);
        g.setPaint(cabGrad);
        g.fill(cabinArea);

        g.setColor(new Color(180, 160, 80));
        g.setStroke(new BasicStroke(1.5f));
        g.draw(cabinArea);

        double tStart = 1.0 / 7.0;
        double tEnd   = 6.0 / 7.0;

        int wsTopX = (int) Math.round(slopeTopX + (slopeBotX - slopeTopX) * tStart);
        int wsTopY = (int) Math.round(slopeTopY + (slopeBotY - slopeTopY) * tStart);
        int wsBotX = (int) Math.round(slopeTopX + (slopeBotX - slopeTopX) * tEnd);
        int wsBotY = (int) Math.round(slopeTopY + (slopeBotY - slopeTopY) * tEnd);

        double dx = slopeBotX - slopeTopX;
        double dy = slopeBotY - slopeTopY;
        double len = Math.hypot(dx, dy);

        double nx = dy / len;
        double ny = -dx / len;

        int glassDepth = 5;
        int wsInTopX = (int) Math.round(wsTopX + nx * glassDepth);
        int wsInTopY = (int) Math.round(wsTopY + ny * glassDepth);
        int wsInBotX = (int) Math.round(wsBotX + nx * glassDepth);
        int wsInBotY = (int) Math.round(wsBotY + ny * glassDepth);

        Path2D wsFrame = new Path2D.Double();
        wsFrame.moveTo(wsTopX, wsTopY);
        wsFrame.lineTo(wsBotX, wsBotY);
        wsFrame.lineTo(wsInBotX, wsInBotY);
        wsFrame.lineTo(wsInTopX, wsInTopY);
        wsFrame.closePath();

        g.setColor(GLASS_FRAME);
        g.fill(wsFrame);

        double innerOffset = 1.5;
        int gTopX = (int) Math.round(wsTopX + nx * innerOffset);
        int gTopY = (int) Math.round(wsTopY + ny * innerOffset);
        int gBotX = (int) Math.round(wsBotX + nx * innerOffset);
        int gBotY = (int) Math.round(wsBotY + ny * innerOffset);
        int gInTopX = (int) Math.round(wsTopX + nx * (glassDepth - innerOffset));
        int gInTopY = (int) Math.round(wsTopY + ny * (glassDepth - innerOffset));
        int gInBotX = (int) Math.round(wsBotX + nx * (glassDepth - innerOffset));
        int gInBotY = (int) Math.round(wsBotY + ny * (glassDepth - innerOffset));

        Path2D wsGlass = new Path2D.Double();
        wsGlass.moveTo(gTopX, gTopY);
        wsGlass.lineTo(gBotX, gBotY);
        wsGlass.lineTo(gInBotX, gInBotY);
        wsGlass.lineTo(gInTopX, gInTopY);
        wsGlass.closePath();

        g.setColor(GLASS);
        g.fill(wsGlass);

        int vertTop = slopeBotY;
        int vertBot = cBot;
        int vertLen = vertBot - vertTop;

        int hlTopY = vertTop + vertLen / 4 - 8;
        int hlBotY = vertTop + 3 * vertLen / 4 - 8;
        int hlH    = hlBotY - hlTopY;
        int midY   = hlTopY + hlH / 2;

        int hlW = (int) Math.round(glassDepth * 1.5);
        int hlX = noseX;

        g.setColor(HEADLIGHT_FRAME);
        g.fillRoundRect(hlX, hlTopY, hlW, hlH, 3, 3);

        g.setColor(HEADLIGHT_WHITE);
        g.fillRoundRect(hlX + 1, hlTopY + 1, hlW - 2, (midY - hlTopY) - 1, 2, 2);

        g.setColor(HEADLIGHT_ORANGE);
        g.fillRoundRect(hlX + 1, midY + 1, hlW - 2, (hlBotY - midY) - 2, 2, 2);

        g.setColor(HEADLIGHT_FRAME);
        g.fillRect(hlX, midY, hlW, 1);

        int bumperTopY = hlBotY + 12;
        int bumperLeftX = noseX - 4;
        int bumperBotY = cBot + 10;
        int cornerR = 3;

        double dyTop = bumperTopY - archCy;
        double dyBot = bumperBotY - archCy;

        if (Math.abs(dyTop) > archR) dyTop = Math.signum(dyTop) * archR;
        if (Math.abs(dyBot) > archR) dyBot = Math.signum(dyBot) * archR;

        int arcTopX = archCx - (int) Math.sqrt(archR * archR - dyTop * dyTop);

        Path2D bumper = new Path2D.Double();
        bumper.moveTo(bumperLeftX + cornerR, bumperTopY);
        bumper.lineTo(arcTopX, bumperTopY);

        for (int i = 1; i <= 4; i++) {
            double t = i / 4.0;
            double y = bumperTopY + (bumperBotY - bumperTopY) * t;
            double dyArc = y - archCy;
            if (Math.abs(dyArc) > archR) dyArc = Math.signum(dyArc) * archR;
            int xArc = archCx - (int) Math.sqrt(archR * archR - dyArc * dyArc);
            bumper.lineTo(xArc, (int) y);
        }

        bumper.lineTo(bumperLeftX + cornerR, bumperBotY);
        bumper.quadTo(bumperLeftX, bumperBotY, bumperLeftX, bumperBotY - cornerR);
        bumper.lineTo(bumperLeftX, bumperTopY + cornerR);
        bumper.quadTo(bumperLeftX, bumperTopY, bumperLeftX + cornerR, bumperTopY);
        bumper.closePath();

        g.setColor(BUMPER_COLOR);
        g.fill(bumper);
        g.setColor(BUMPER_OUTLINE);
        g.setStroke(new BasicStroke(1.0f));
        g.draw(bumper);

        int inset = 8;
        int slopeInset = 10;
        int topOffset = 6;
        int slopeDrop = 10;

        int doorLeftX = noseX + hlW + 12;
        double tLeft = (doorLeftX - (slopeBotX + nx * slopeInset)) / dx;
        int doorLeftTopY = (int) Math.round(slopeBotY + ny * slopeInset + tLeft * dy) + slopeDrop;
        int doorLeftBotY = bumperTopY - inset;

        int doorTopY = cTopRoof + inset + topOffset;
        int doorTopRightX = backX - inset - 8;
        double tTop = (doorTopY - (slopeTopY + ny * slopeInset)) / dy;
        int doorSlopeTopX = (int) Math.round(slopeTopX + nx * slopeInset + tTop * dx);
        int doorSlopeTopY = doorTopY;

        int doorRightX = backX - inset - 8;
        int doorRightBotY = cBot - inset;

        g.setColor(OUTLINE);
        g.setStroke(new BasicStroke(1.5f));

        g.drawLine(doorLeftX, doorLeftBotY, doorLeftX, doorLeftTopY);
        g.drawLine(doorLeftX, doorLeftTopY, doorSlopeTopX, doorSlopeTopY);
        g.drawLine(doorSlopeTopX, doorTopY, doorTopRightX, doorTopY);
        g.drawLine(doorTopRightX, doorTopY, doorRightX, doorRightBotY);

        double dyLeft = doorLeftBotY - archCy;
        if (Math.abs(dyLeft) > archR) dyLeft = Math.signum(dyLeft) * archR;
        int arcLeftX = archCx - (int) Math.sqrt(archR * archR - dyLeft * dyLeft);

        double dyRight = doorRightBotY - archCy;
        if (Math.abs(dyRight) > archR) dyRight = Math.signum(dyRight) * archR;
        int arcRightX = archCx + (int) Math.sqrt(archR * archR - dyRight * dyRight);

        g.drawLine(doorLeftX, doorLeftBotY, arcLeftX, doorLeftBotY);

        int steps = 10;
        int prevX = arcLeftX;
        int prevY = doorLeftBotY;
        for (int i = 1; i <= steps; i++) {
            double t = i / (double) steps;
            int xPar = (int) Math.round(arcLeftX + (arcRightX - arcLeftX) * t);
            double dxPar = xPar - archCx;
            double dyPar = -Math.sqrt(Math.max(0, archR * archR - dxPar * dxPar));
            int yPar = archCy + (int) dyPar;
            g.drawLine(prevX, prevY, xPar, yPar);
            prevX = xPar;
            prevY = yPar;
        }

        g.drawLine(arcRightX, doorRightBotY, doorRightX, doorRightBotY);

        int glassGap = 45;
        int glassTopDrop = 70;
        int glassSlopeLen = 50;
        int glassLeftExtend = 8;

        double tGlassBot = glassGap / (double) dx;
        int gSlopeBotXReal = doorLeftX + glassGap - glassLeftExtend;
        int gSlopeBotYReal = (int) Math.round(doorLeftTopY + tGlassBot * dy) + glassTopDrop;

        double glassDx = dx / len * glassSlopeLen;
        double glassDy = dy / len * glassSlopeLen;
        int gSlopeTopX = (int) Math.round(gSlopeBotXReal + glassDx);
        int gSlopeTopY = (int) Math.round(gSlopeBotYReal + glassDy);

        int gTopWidth = (int) Math.round((doorTopRightX - doorSlopeTopX) * 2.0 / 3.0) + glassLeftExtend;
        int gTopRightX = gSlopeTopX + gTopWidth;

        int gRightBotY = gSlopeBotYReal;

        Path2D glassDoor = new Path2D.Double();
        glassDoor.moveTo(gSlopeBotXReal, gSlopeBotYReal);
        glassDoor.lineTo(gSlopeTopX, gSlopeTopY);
        glassDoor.lineTo(gTopRightX, gSlopeTopY);
        glassDoor.lineTo(gTopRightX, gRightBotY);
        glassDoor.lineTo(gSlopeBotXReal, gRightBotY);
        glassDoor.closePath();

        g.setColor(GLASS);
        g.fill(glassDoor);

        g.setColor(OUTLINE);
        g.setStroke(new BasicStroke(2.5f));
        g.draw(glassDoor);

        int lineThickness = 3;
        g.setColor(OUTLINE);
        g.setStroke(new BasicStroke(lineThickness, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER));
        g.drawLine(gSlopeBotXReal, gSlopeTopY, gSlopeBotXReal, gRightBotY - lineThickness / 2);
    }

    private void drawStep(Graphics2D g) {
        int cBot = baseY - WHEEL_R_F - 5;
        int cargoBottom = getCargoTopY() + CARGO_H;

        int stepTopY = Math.min(cBot, cargoBottom);
        int stepBotY = Math.max(cBot, cargoBottom);
        int h = stepBotY - stepTopY;


        int stepLeft = x + CABIN_NOSE_OFFSET;
        int stepRight = getCargoEndX();
        int w = stepRight - stepLeft;

        Rectangle2D stepRect = new Rectangle2D.Double(stepLeft, stepTopY, w, h);
        Area stepArea = new Area(stepRect);

        int frontArchR = WHEEL_R_F + 6;
        int frontCx = x + FRONT_CX;
        int frontCy = baseY - WHEEL_R_F + 4;
        stepArea.subtract(new Area(new Ellipse2D.Double(
                frontCx - frontArchR, frontCy - frontArchR,
                frontArchR * 2, frontArchR * 2)));

        int rearArchR = WHEEL_R_R + 6;
        int rearCy = baseY - WHEEL_R_R + 4;

        int rearCx1 = x + REAR_CX1;
        stepArea.subtract(new Area(new Ellipse2D.Double(
                rearCx1 - rearArchR, rearCy - rearArchR,
                rearArchR * 2, rearArchR * 2)));

        int rearCx2 = x + REAR_CX2;
        stepArea.subtract(new Area(new Ellipse2D.Double(
                rearCx2 - rearArchR, rearCy - rearArchR,
                rearArchR * 2, rearArchR * 2)));

        g.setColor(STEP_COLOR);
        g.fill(stepArea);

        g.setColor(STEP_OUTLINE);
        g.setStroke(new BasicStroke(1.0f));
        g.draw(stepArea);
    }

    private void drawWheels(Graphics2D g) {
        int fCy = baseY - WHEEL_R_F + 4;
        int rCy = baseY - WHEEL_R_R + 4;

        drawWheel(g, x + FRONT_CX, fCy, WHEEL_R_F);
        drawWheel(g, x + REAR_CX1, rCy, WHEEL_R_R);
        drawWheel(g, x + REAR_CX2, rCy, WHEEL_R_R);
    }

    private void drawWheel(Graphics2D g, int cx, int cy, int r) {
        RadialGradientPaint wheelShadowPaint = new RadialGradientPaint(
                new Point(cx, cy + r),
                r,
                new float[]{0f, 1f},
                new Color[]{new Color(0, 0, 0, 100), new Color(0, 0, 0, 0)}
        );
        g.setPaint(wheelShadowPaint);
        g.fillOval(cx - r - 5, cy + r - 5, (r + 5) * 2, 12);

        g.setColor(TIRE);
        g.fillOval(cx - r, cy - r, r * 2, r * 2);

        int rimR = (int) (r * 0.60);
        g.setColor(RIM_D);
        g.fillOval(cx - rimR, cy - rimR, rimR * 2, rimR * 2);
        g.setColor(RIM);
        g.fillOval(cx - rimR + 2, cy - rimR + 2, rimR * 2 - 4, rimR * 2 - 4);

        int hubR = (int) (r * 0.22);
        g.setColor(RIM_D);
        g.fillOval(cx - hubR, cy - hubR, hubR * 2, hubR * 2);
        g.setColor(new Color(210, 215, 220));
        g.fillOval(cx - hubR + 1, cy - hubR + 1, hubR * 2 - 2, hubR * 2 - 2);

        g.setColor(new Color(255, 255, 255, 80));
        g.setStroke(new BasicStroke(2));
        g.drawArc(cx - rimR + 4, cy - rimR + 4, rimR * 2 - 8, rimR * 2 - 8, 50, 60);
    }
}