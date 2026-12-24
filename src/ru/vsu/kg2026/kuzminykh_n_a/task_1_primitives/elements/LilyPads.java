package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LilyPads {
    private static final Color[] PAD_COLORS = {
            new Color(40, 120, 60),
            new Color(55, 140, 75),
            new Color(30, 100, 50)
    };
    private static final Color PAD_SLIT_COLOR = new Color(20, 70, 35);
    private static final Color PETAL_COLOR = new Color(250, 245, 255);
    private static final Color PETAL_SHADE_COLOR = new Color(225, 210, 240);
    private static final Color CENTER_COLOR = new Color(255, 205, 60);
    private static final Color RIPPLE_COLOR = new Color(200, 220, 255, 80);

    private final List<Pad> pads;
    private final List<Flower> flowers;

    private static class Pad {
        final int x;
        final int y;
        final int w;
        final int h;
        final Color color;

        Pad(int x, int y, int w, int h, Color color) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.h = h;
            this.color = color;
        }
    }

    private static class Flower {
        final int x;
        final int y;
        final int radius;
        final int petals;
        final Color petalColor;

        Flower(int x, int y, int radius, int petals, Color petalColor) {
            this.x = x;
            this.y = y;
            this.radius = radius;
            this.petals = petals;
            this.petalColor = petalColor;
        }
    }

    public LilyPads(int waterCenterX, int waterCenterY,
                    int waterW, int waterH,
                    double sceneW, double sceneH) {
        pads = new ArrayList<>();
        flowers = new ArrayList<>();
        Random rnd = new Random();

        int padMinW = Math.max(8, (int) (0.022 * sceneW));
        int padSpanW = Math.max(1, (int) (0.02 * sceneW));
        double rx = waterW / 2.0;
        double ry = waterH / 2.0;


        for (int side = -1; side <= 1; side += 2) {
            int count = 2 + rnd.nextInt(2); // 2..3 листа с каждой стороны
            List<Pad> sidePads = new ArrayList<>();

            for (int i = 0; i < count; i++) {
                int pw = padMinW + rnd.nextInt(padSpanW);
                int ph = Math.max(3, (int) (pw * (0.42 + rnd.nextDouble() * 0.14)));

                double dxNorm = side * (0.55 + rnd.nextDouble() * 0.16);
                double dyNorm = -0.15 + rnd.nextDouble() * 0.35;

                int px = waterCenterX + (int) (dxNorm * rx);
                int py = waterCenterY + (int) (dyNorm * ry);

                Color color = PAD_COLORS[rnd.nextInt(PAD_COLORS.length)];
                Pad pad = new Pad(px, py, pw, ph, color);
                pads.add(pad);
                sidePads.add(pad);
            }

            if (!sidePads.isEmpty()) {
                Pad base = sidePads.get(rnd.nextInt(sidePads.size()));
                int flowerR = Math.max(4,
                        (int) (0.008 * sceneW + rnd.nextDouble() * 0.004 * sceneW));
                int petalCount = 5 + rnd.nextInt(2);
                Color petalColor = rnd.nextBoolean() ? PETAL_COLOR : PETAL_SHADE_COLOR;
                flowers.add(new Flower(base.x, base.y, flowerR, petalCount, petalColor));
            }
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        for (Pad pad : pads) {
            int x = pad.x - pad.w / 2;
            int y = pad.y - pad.h / 2;

            g.setColor(RIPPLE_COLOR);
            g.setStroke(new BasicStroke(1f));
            g.drawArc(x - 3, y - 2, pad.w + 6, pad.h + 4, 0, 180);

            g.setColor(pad.color);
            g.fillOval(x, y, pad.w, pad.h);

            g.setColor(PAD_SLIT_COLOR);
            g.drawLine(pad.x, pad.y, pad.x + pad.w / 2, pad.y);
        }

        for (Flower flower : flowers) {
            drawFlower(g, flower);
        }

        g.setStroke(oldStroke);
        g.setColor(oldColor);
    }

    private void drawFlower(Graphics2D g, Flower flower) {
        AffineTransform oldTransform = g.getTransform();

        int petalW = Math.max(2, (int) (flower.radius * 0.55));
        int petalH = Math.max(3, (int) (flower.radius * 1.05));

        g.setColor(flower.petalColor);
        for (int i = 0; i < flower.petals; i++) {
            double angle = 2 * Math.PI * i / flower.petals;
            g.setTransform(oldTransform);
            g.translate(flower.x, flower.y);
            g.rotate(angle);
            g.fillOval(-petalW / 2, -petalH, petalW, petalH);
        }

        g.setTransform(oldTransform);

        int centerR = Math.max(2, flower.radius / 3);
        g.setColor(CENTER_COLOR);
        g.fillOval(flower.x - centerR, flower.y - centerR, centerR * 2, centerR * 2);
    }
}