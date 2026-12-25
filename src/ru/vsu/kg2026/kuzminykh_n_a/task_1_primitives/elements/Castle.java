package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;

public class Castle implements Updatable {
    private static final Color WALL_COLOR = new Color(85, 80, 100);
    private static final Color ROOF_COLOR = new Color(95, 40, 65);
    private static final Color OUTLINE_COLOR = new Color(25, 20, 40);

    private final int cx;
    private final int baseY;
    private final double sceneW;
    private final double sceneH;
    private final int spread;
    private final Tower leftTower;
    private final Tower rightTower;
    private final Tower centerTower;

    public Castle(int cx, int baseY, double sceneW, double sceneH, int spread) {
        this.cx = cx;
        this.baseY = baseY;
        this.sceneW = sceneW;
        this.sceneH = sceneH;
        this.spread = spread;

        int sideTW = (int) (0.05 * sceneW);
        int sideTH = (int) (0.20 * sceneH);
        int sideTY = baseY - (int) (0.057 * sceneH);

        int leftX = cx - spread / 2 - sideTW / 2;
        int rightX = cx + spread / 2 - sideTW / 2;

        int centerTW = (int) (0.06 * sceneW);
        int centerTH = (int) (0.286 * sceneH);
        int centerTY = baseY - (int) (0.186 * sceneH);
        int centerX = cx - centerTW / 2;

        leftTower = new Tower(leftX, sideTY, sideTW, sideTH,
                sceneW, sceneH, WALL_COLOR, ROOF_COLOR, OUTLINE_COLOR);
        rightTower = new Tower(rightX, sideTY, sideTW, sideTH,
                sceneW, sceneH, WALL_COLOR, ROOF_COLOR, OUTLINE_COLOR);
        centerTower = new Tower(centerX, centerTY, centerTW, centerTH,
                sceneW, sceneH, WALL_COLOR, ROOF_COLOR, OUTLINE_COLOR);
    }

    @Override
    public void update(double dt) {
        leftTower.update(dt);
        rightTower.update(dt);
        centerTower.update(dt);
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();

        int wallHalf = spread / 2 - (int) (0.005 * sceneW);
        int wallW = wallHalf * 2;
        int wallY = baseY - (int) (0.086 * sceneH);
        int wallH = (int) (0.143 * sceneH);

        g.setColor(WALL_COLOR);
        g.fillRect(cx - wallHalf, wallY, wallW, wallH);
        g.setColor(OUTLINE_COLOR);
        g.drawRect(cx - wallHalf, wallY, wallW, wallH);

        int merlonPeriod = Math.max(1, (int) (0.02 * sceneW));
        int merlonW = (int) (0.012 * sceneW);
        int merlonH = (int) (0.026 * sceneH);
        int merlonCount = Math.max(4, wallW / merlonPeriod);
        int startX = cx - wallHalf;
        for (int i = 0; i < merlonCount; i++) {
            int bx = startX + i * merlonPeriod;
            g.setColor(WALL_COLOR);
            g.fillRect(bx, wallY - merlonH, merlonW, merlonH);
            g.setColor(OUTLINE_COLOR);
            g.drawRect(bx, wallY - merlonH, merlonW, merlonH);
        }

        int gw = (int) (0.05 * sceneW);
        int gh = (int) (0.071 * sceneH);
        int gx = cx - gw / 2;
        int gy = baseY - (int) (0.014 * sceneH);

        g.setColor(new Color(28, 20, 28));
        g.fillRect(gx, gy + gh / 2, gw, gh / 2);
        g.fillArc(gx, gy, gw, gh, 0, 180);

        g.setColor(new Color(200, 170, 100));
        g.drawLine(cx, gy, cx, gy + gh);
        g.drawLine(gx, gy + gh / 2, gx + gw, gy + gh / 2);
        g.drawArc(gx, gy, gw, gh, 0, 180);

        leftTower.draw(g);
        rightTower.draw(g);
        centerTower.draw(g);

        g.setColor(oldColor);
    }
}