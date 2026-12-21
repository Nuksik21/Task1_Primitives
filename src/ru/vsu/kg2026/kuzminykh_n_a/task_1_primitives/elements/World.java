package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;

public class World {

    private int width;

    private int height;

    private Stars stars;

    private Moon moon;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public World(int width, int height) {
        this.width = width;
        this.height = height;

        stars = new Stars(getWidth(), getHeight());

        moon = new Moon((int) (getWidth() * 0.82), (int) (getHeight() * 0.15), (int) (getWidth() * 0.055));
    }

    public void draw(Graphics2D g) {
        g.setPaint(new GradientPaint(
                0, 0, new Color(10, 15, 45),
                0, getHeight(), new Color(45, 25, 70)));
        g.fillRect(0, 0, getWidth(), getHeight());

        stars.draw(g);

        moon.draw(g);
    }
}
