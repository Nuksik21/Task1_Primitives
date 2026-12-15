package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;

public class Sun {
    private int x, y, r, R, n;
    private Color c;

    public Sun(int x, int y, int r, int rayLength, int n, Color c) {
        this.c = c;
        this.n = n;
        this.r = r;
        this.R = r + rayLength;
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        g.setColor(c);
        g.fillOval(x - r, y - r, r + r, r + r);

        double da = 2 * Math.PI / n;
        for (int i = 0; i < n; i++) {
            double a = da * i;
            double x1 = x + r * Math.cos(a);
            double y1 = y + r * Math.sin(a);
            double x2 = x + R * Math.cos(a);
            double y2 = y + R * Math.sin(a);
            g.drawLine((int) x1, (int) y1, (int) x2, (int) y2);
        }
        g.setColor(oldColor);
    }
}
