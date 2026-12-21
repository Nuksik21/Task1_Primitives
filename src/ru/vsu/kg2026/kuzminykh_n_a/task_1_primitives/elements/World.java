package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class World {

    private int width;

    private int height;

    private Stars stars;

    private Moon moon;

    private List<Cloud> clouds;

    private FireBird fireBird;

    private Forest forest;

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

        clouds = new ArrayList<>();
        clouds.add(new Cloud(
                (int) (getWidth() * 0.15),
                (int) (getHeight() * 0.18),
                (int) (getWidth() * 0.09),
                (int) (getHeight() * 0.043)));
        clouds.add(new Cloud(
                (int) (getWidth() * 0.45),
                (int) (getHeight() * 0.10),
                (int) (getWidth() * 0.12),
                (int) (getHeight() * 0.05)));
        clouds.add(new Cloud(
                (int) (getWidth() * 0.65),
                (int) (getHeight() * 0.27),
                (int) (getWidth() * 0.10),
                (int) (getHeight() * 0.04)));

        fireBird = new FireBird(
                (int) (getWidth() * 0.40),
                (int) (getHeight() * 0.31),
                0.5 * (getWidth() / 1000.0));

        forest = new Forest(getWidth(), getHeight());
    }

    public void draw(Graphics2D g) {
        g.setPaint(new GradientPaint(
                0, 0, new Color(10, 15, 45),
                0, getHeight(), new Color(45, 25, 70)));
        g.fillRect(0, 0, getWidth(), getHeight());

        stars.draw(g);

        moon.draw(g);

        for (Cloud c : clouds) {
            c.draw(g);
        }

        fireBird.draw(g);

        forest.draw(g);
    }
}
