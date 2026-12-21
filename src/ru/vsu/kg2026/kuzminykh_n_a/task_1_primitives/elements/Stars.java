package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.util.Random;

public class Stars {
    private final int[] xs;
    private final int[] ys;
    private final int[] sizes;
    private final int[] alphas;

    public Stars(int width, int height) {
        this(width, height, 220);
    }

    public Stars(int width, int height, int count) {
        xs = new int[count];
        ys = new int[count];
        sizes = new int[count];
        alphas = new int[count];

        Random rnd = new Random();
        for (int i = 0; i < count; i++) {
            xs[i] = rnd.nextInt(width);
            ys[i] = rnd.nextInt(height / 2);
            sizes[i] = 1 + rnd.nextInt(2);
            alphas[i] = 100 + rnd.nextInt(155);
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        for (int i = 0; i < xs.length; i++) {
            g.setColor(new Color(255, 255, 220, alphas[i]));
            g.fillOval(xs[i], ys[i], sizes[i], sizes[i]);
        }
        g.setColor(oldColor);
    }
}
