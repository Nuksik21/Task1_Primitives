package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.util.Random;

public class Reeds {
    private static final Color STEM_COLOR = new Color(25, 55, 35);
    private static final Color HEAD_COLOR = new Color(90, 60, 30);

    private final int[] baseXs;
    private final int[] baseYs;
    private final int[] topXs;
    private final int[] topYs;
    private final int headW;
    private final int headH;

    public Reeds(int waterCenterX, int waterCenterY,
                 int waterW, int waterH,
                 double sceneW, double sceneH) {
        Random rnd = new Random();
        int count = 22 + rnd.nextInt(15); // 22..36 камышей

        baseXs = new int[count];
        baseYs = new int[count];
        topXs = new int[count];
        topYs = new int[count];

        double rx = waterW / 2.0;
        double ry = waterH / 2.0;

        // Верхняя дуга овала воды: углы от π до 2π (без самых краёв)
        double startAngle = Math.PI + 0.18;
        double endAngle = 2 * Math.PI - 0.18;
        double span = endAngle - startAngle;

        headW = Math.max(3, (int) (0.008 * sceneW));
        headH = Math.max(4, (int) (0.014 * sceneH));

        for (int i = 0; i < count; i++) {
            double a = startAngle + rnd.nextDouble() * span;
            int bx = (int) (waterCenterX + rx * Math.cos(a));
            int by = (int) (waterCenterY + ry * Math.sin(a));

            int stemH = (int) ((0.03 + rnd.nextDouble() * 0.045) * sceneH);
            int tilt = (int) ((rnd.nextDouble() - 0.5) * 0.012 * sceneW);

            baseXs[i] = bx;
            baseYs[i] = by;
            topXs[i] = bx + tilt;
            topYs[i] = by - stemH;
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        for (int i = 0; i < baseXs.length; i++) {
            g.setColor(STEM_COLOR);
            g.drawLine(baseXs[i], baseYs[i], topXs[i], topYs[i]);

            g.setColor(HEAD_COLOR);
            g.fillOval(topXs[i] - headW / 2, topYs[i] - headH, headW, headH);
        }

        g.setStroke(oldStroke);
        g.setColor(oldColor);
    }
}
