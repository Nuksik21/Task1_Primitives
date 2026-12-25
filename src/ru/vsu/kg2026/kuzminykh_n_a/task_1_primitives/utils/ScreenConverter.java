package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.utils;

import java.awt.Graphics2D;

public class ScreenConverter {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    public static void scale(Graphics2D g, int width, int height) {
        double scale = Math.min((double) width / WIDTH, (double) height / HEIGHT);
        double offsetX = (width - WIDTH * scale) / 2.0;
        double offsetY = (height - HEIGHT * scale) / 2.0;

        g.translate(offsetX, offsetY);
        g.scale(scale, scale);
        g.clipRect(0, 0, WIDTH, HEIGHT);
    }
}