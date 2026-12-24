package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Foreground {
    private static final Color FOG_COLOR = new Color(120, 110, 160, 40);
    private static final Color HILL_COLOR = new Color(20, 30, 25);
    private static final Color GRASS_COLOR = new Color(15, 25, 20);

    private final int width;
    private final int height;
    private final int leftHillX;
    private final int leftHillY;
    private final int hillW;
    private final int hillH;
    private final int rightHillX;
    private final int rightHillY;

    private final List<int[]> grassBlades;

    public Foreground(int width, int height) {
        this.width = width;
        this.height = height;

        hillW = (int) (0.20 * width);
        hillH = (int) (0.129 * height);

        leftHillX = (int) (0.03 * width);
        leftHillY = (int) (0.82 * height);

        rightHillX = width - (int) (0.23 * width);
        rightHillY = (int) (0.82 * height);

        grassBlades = new ArrayList<>();
        Random rnd = new Random();

        int grassY = (int) (0.86 * height);
        int grassSpan = (int) (0.16 * width);
        int minH = (int) (0.043 * height);
        int spanH = (int) (0.043 * height);
        int tiltSpan = (int) (0.011 * width);
        int halfTilt = tiltSpan / 2;

        for (int i = 0; i < 12; i++) {
            int x = (int) (0.06 * width) + rnd.nextInt(Math.max(1, grassSpan));
            int hh = minH + rnd.nextInt(Math.max(1, spanH));
            int tilt = rnd.nextInt(Math.max(1, tiltSpan)) - halfTilt;
            grassBlades.add(new int[]{x, grassY, x + tilt, grassY - hh});
        }

        int rightGrassStart = width - (int) (0.22 * width);
        for (int i = 0; i < 12; i++) {
            int x = rightGrassStart + rnd.nextInt(Math.max(1, grassSpan));
            int hh = minH + rnd.nextInt(Math.max(1, spanH));
            int tilt = rnd.nextInt(Math.max(1, tiltSpan)) - halfTilt;
            grassBlades.add(new int[]{x, grassY, x + tilt, grassY - hh});
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        g.setColor(FOG_COLOR);
        g.fillOval(
                (int) (-0.10 * width),
                (int) (0.72 * height),
                (int) (width * 1.20),
                (int) (0.214 * height));

        g.setColor(HILL_COLOR);
        g.fillOval(leftHillX, leftHillY, hillW, hillH);
        g.fillOval(rightHillX, rightHillY, hillW, hillH);

        g.setColor(GRASS_COLOR);
        g.setStroke(new BasicStroke(2));
        for (int[] b : grassBlades) {
            g.drawLine(b[0], b[1], b[2], b[3]);
        }

        g.setStroke(oldStroke);
        g.setColor(oldColor);
    }
}