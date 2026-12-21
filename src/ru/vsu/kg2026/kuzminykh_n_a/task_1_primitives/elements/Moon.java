package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;

public class Moon {
    private double x;
    private double y;
    private int r;
    private Color c;

    public Moon(double x, double y, int r, Color c) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.c = c;
    }

    public Moon(double x, double y, int r) {
        this(x, y, r, new Color(245, 240, 200));
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();

        for (int i = 6; i >= 1; i--) {
            int gr = r + i * 18;
            g.setColor(new Color(255, 250, 200, 12));
            g.fillOval((int) x - gr, (int) y - gr, gr * 2, gr * 2);
        }

        g.setColor(c);
        g.fillOval((int) x - r, (int) y - r, r * 2, r * 2);

        g.setColor(new Color(220, 215, 180, 150));
        g.fillOval((int) x - 20, (int) y - 15, 18, 18);
        g.fillOval((int) x + 5, (int) y + 5, 22, 22);
        g.fillOval((int) x - 8, (int) y + 18, 12, 12);

        g.setColor(oldColor);
    }
}