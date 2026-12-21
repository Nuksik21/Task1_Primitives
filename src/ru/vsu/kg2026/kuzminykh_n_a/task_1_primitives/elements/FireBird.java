package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.util.Random;

public class FireBird {
    private final int bx;
    private final int by;
    private final double scale;

    private final int[] sparkleXs;
    private final int[] sparkleYs;
    private final int[] sparkleSizes;
    private final int[] sparkleAlphas;

    public FireBird(int bx, int by, double scale) {
        this.bx = bx;
        this.by = by;
        this.scale = scale;

        int count = 18;
        sparkleXs = new int[count];
        sparkleYs = new int[count];
        sparkleSizes = new int[count];
        sparkleAlphas = new int[count];

        Random rnd = new Random();
        for (int i = 0; i < count; i++) {
            sparkleXs[i] = -40 - rnd.nextInt(200);
            sparkleYs[i] = -80 + rnd.nextInt(200);
            sparkleSizes[i] = 1 + rnd.nextInt(3);
            sparkleAlphas[i] = 140 + rnd.nextInt(110);
        }
    }

    public void draw(Graphics2D g) {
        AffineTransform oldTransform = g.getTransform();
        Color oldColor = g.getColor();
        Paint oldPaint = g.getPaint();
        Stroke oldStroke = g.getStroke();

        g.translate(bx, by);
        g.scale(scale, scale);

        Color bodyHi  = new Color(255, 220, 90);
        Color bodyLo  = new Color(230, 140, 30);
        Color bellyC  = new Color(255, 240, 180);
        Color feather = new Color(245, 150, 40);
        Color beakC   = new Color(240, 140, 40);
        Color crestC  = new Color(240, 90, 40);

        // Ореол
        for (int i = 8; i >= 1; i--) {
            int gr = 130 + i * 18;
            g.setColor(new Color(255, 180, 60, 6));
            g.fillOval(20 - gr / 2, -20 - gr / 2, gr, gr);
        }

        // Хвост (перья)
        drawFeather(g, -20, -15, -230, -70, -180, -140, feather);
        drawFeather(g, -20, -10, -250, -30, -210, -100, feather);
        drawFeather(g, -20, -5,  -260,   5, -230,  -50, feather);
        drawFeather(g, -20,   5, -250,  45, -220,   -5, feather);
        drawFeather(g, -20,  12, -220,  85, -180,   35, feather);
        drawFeather(g, -20,  18, -180, 105, -140,   65, feather);

        // Тело
        Path2D body = new Path2D.Double();
        body.moveTo(-40, 0);
        body.curveTo(-30, -35, 40, -35, 60, -10);
        body.curveTo(70, 5, 65, 25, 40, 30);
        body.curveTo(-10, 35, -45, 25, -40, 0);
        body.closePath();
        g.setPaint(new GradientPaint(0, -35, bodyHi, 0, 30, bodyLo));
        g.fill(body);

        // Брюшко
        g.setColor(bellyC);
        Path2D belly = new Path2D.Double();
        belly.moveTo(-25, 5);
        belly.curveTo(-10, -5, 30, -5, 50, 10);
        belly.curveTo(55, 20, 30, 28, -20, 22);
        belly.closePath();
        g.fill(belly);

        // Крыло
        Path2D wing = new Path2D.Double();
        wing.moveTo(-10, -10);
        wing.curveTo(10, -32, 45, -28, 58, -5);
        wing.curveTo(40, 8, 10, 10, -10, -10);
        wing.closePath();
        g.setPaint(new GradientPaint(-10, -20, new Color(255, 190, 70),
                58, 5, new Color(230, 100, 30)));
        g.fill(wing);

        g.setColor(new Color(180, 70, 20));
        g.setStroke(new BasicStroke(1.5f));
        g.drawLine(-5,  -8, 48, -3);
        g.drawLine(-8,  -3, 42,  3);
        g.drawLine(-10,  2, 32,  8);
        g.setStroke(new BasicStroke(1f));

        // Голова
        Path2D head = new Path2D.Double();
        head.moveTo(55, -20);
        head.curveTo(60, -36, 86, -40, 96, -26);
        head.curveTo(102, -15, 92, -4, 70, -4);
        head.curveTo(60, -4, 55, -12, 55, -20);
        head.closePath();
        g.setColor(bodyHi);
        g.fill(head);

        // Клюв
        g.setColor(beakC);
        Path2D beak = new Path2D.Double();
        beak.moveTo(92, -24);
        beak.lineTo(114, -18);
        beak.lineTo(92, -13);
        beak.closePath();
        g.fill(beak);

        // Глаз
        g.setColor(Color.BLACK);
        g.fillOval(78, -26, 6, 6);
        g.setColor(Color.WHITE);
        g.fillOval(79, -25, 2, 2);

        // Хохолок
        g.setColor(crestC);
        for (int i = 0; i < 3; i++) {
            int sx = 66 + i * 8;
            int sy = -34;
            Path2D cr = new Path2D.Double();
            cr.moveTo(sx, sy);
            cr.quadTo(sx + 4 - i * 3, sy - 16 - i * 4,
                    sx - 12 - i * 6, sy - 22 - i * 6);
            cr.lineTo(sx - 6 - i * 5, sy - 18 - i * 5);
            cr.quadTo(sx + 2 - i * 3, sy - 9, sx + 4, sy);
            cr.closePath();
            g.fill(cr);
        }

        // Лапки
        g.setColor(new Color(200, 100, 30));
        g.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.drawLine(15,  28, 10, 45);
        g.drawLine(10,  45,  0, 48);
        g.drawLine(-10, 28, -15, 45);
        g.drawLine(-15, 45, -25, 48);
        g.setStroke(new BasicStroke(1f));

        // Искры
        for (int i = 0; i < sparkleXs.length; i++) {
            g.setColor(new Color(255, 220, 100, sparkleAlphas[i]));
            g.fillOval(sparkleXs[i], sparkleYs[i], sparkleSizes[i], sparkleSizes[i]);
        }

        g.setTransform(oldTransform);
        g.setColor(oldColor);
        g.setPaint(oldPaint);
        g.setStroke(oldStroke);
    }

    private void drawFeather(Graphics2D g, int x1, int y1, int x2, int y2,
                             int cx, int cy, Color color) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        double len = Math.sqrt(dx * dx + dy * dy);
        double nx = -dy / len;
        double ny = dx / len;
        double width = 12;

        Path2D p = new Path2D.Double();
        p.moveTo(x1, y1);
        p.quadTo(cx + nx * width, cy + ny * width, x2, y2);
        p.quadTo(cx - nx * width, cy - ny * width, x1, y1);
        p.closePath();

        g.setColor(color);
        g.fill(p);

        g.setColor(new Color(255, 245, 200, 160));
        g.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        Path2D core = new Path2D.Double();
        core.moveTo(x1, y1);
        core.quadTo(cx, cy, x2, y2);
        g.draw(core);
        g.setStroke(new BasicStroke(1f));
    }
}
