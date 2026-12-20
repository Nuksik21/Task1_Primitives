package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;

public class Sun {
    private double x;

    private double y;

    private int r;

    private int l;

    private int n;

    private double phi;

    private Color c;

    public Sun(double x, double y, int r, int l, int n, double phi, Color c) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.l = l;
        this.n = n;
        this.phi = phi;
        this.c = c;
    }

    public Sun(double x, double y, int r, int l, int n, Color c) {
        this(x, y, r, l, n, 0, c);
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        g.setColor(c);
        g.fillOval((int)x - r, (int)y - r, r + r, r + r);

        double da = 2 * Math.PI / n;
        for (int i = 0; i < n; i++) {
            double a = da * i + phi;
            double x1 = x + r * Math.cos(a);
            double y1 = y + r * Math.sin(a);
            double x2 = x + (r + l) * Math.cos(a);
            double y2 = y + (r + l) * Math.sin(a);
            g.drawLine((int) x1, (int) y1, (int) x2, (int) y2);
        }
        g.setColor(oldColor);
    }
}
