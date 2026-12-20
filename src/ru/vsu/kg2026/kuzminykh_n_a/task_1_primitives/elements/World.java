package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;

public class World {

    private int width;

    private int height;

    private Sun s;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public World(int width, int height) {
        this.width = width;
        this.height = height;

        s = new Sun(getWidth() - 100, 80, 30, 45, 15, Color.ORANGE);
    }

    public void draw(Graphics2D g) {
        final int hor = 250;
        g.setColor(new Color(50, 200, 250));
        g.fillRect(0, 0, getWidth(), hor);

        s.draw(g);

        g.setColor(new Color(100, 180, 50));
        g.fillRect(0, hor, getWidth(), getHeight() - hor);
    }
}
