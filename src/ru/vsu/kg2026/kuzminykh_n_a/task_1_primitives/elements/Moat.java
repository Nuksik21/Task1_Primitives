package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.util.Random;

public class Moat {
    private final int cx;
    private final int cy;
    private final double sceneW;
    private final double sceneH;

    private final int outerX;
    private final int outerY;
    private final int outerW;
    private final int outerH;

    private final int waterX;
    private final int waterY;
    private final int waterW;
    private final int waterH;

    private final int[] glintXs;
    private final int[] glintYs;
    private final int[] glintWs;
    private final int glintH;

    public Moat(int cx, int cy, double sceneW, double sceneH) {
        this.cx = cx;
        this.cy = cy;
        this.sceneW = sceneW;
        this.sceneH = sceneH;

        outerW = (int) (0.80 * sceneW);
        outerH = (int) (0.186 * sceneH);
        outerX = cx - outerW / 2;
        outerY = cy - (int) (0.057 * sceneH);

        waterW = (int) (0.76 * sceneW);
        waterH = (int) (0.157 * sceneH);
        waterX = cx - waterW / 2;
        waterY = cy - (int) (0.043 * sceneH);

        int glintMinX = cx - (int) (0.36 * sceneW);
        int glintSpanX = (int) (0.72 * sceneW);
        int glintMinY = cy - (int) (0.029 * sceneH);
        int glintSpanY = (int) (0.129 * sceneH);
        int glintMinW = (int) (0.01 * sceneW);
        int glintSpanW = (int) (0.03 * sceneW);
        glintH = Math.max(1, (int) (0.003 * sceneH));

        int count = 28;
        glintXs = new int[count];
        glintYs = new int[count];
        glintWs = new int[count];

        Random rnd = new Random();
        for (int i = 0; i < count; i++) {
            glintXs[i] = glintMinX + rnd.nextInt(Math.max(1, glintSpanX));
            glintYs[i] = glintMinY + rnd.nextInt(Math.max(1, glintSpanY));
            glintWs[i] = glintMinW + rnd.nextInt(Math.max(1, glintSpanW));
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Paint oldPaint = g.getPaint();
        Shape oldClip = g.getClip();

        g.setColor(new Color(12, 20, 38));
        g.fillOval(outerX, outerY, outerW, outerH);

        g.setPaint(new GradientPaint(
                0, waterY, new Color(28, 50, 85),
                0, waterY + waterH, new Color(8, 18, 38)));
        g.fillOval(waterX, waterY, waterW, waterH);

        g.clip(new Ellipse2D.Double(waterX, waterY, waterW, waterH));
        g.setColor(new Color(200, 220, 255, 100));
        for (int i = 0; i < glintXs.length; i++) {
            g.fillRect(glintXs[i], glintYs[i], glintWs[i], glintH);
        }

        g.setClip(oldClip);
        g.setPaint(oldPaint);
        g.setColor(oldColor);
    }
}
