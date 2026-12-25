package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World implements Updatable {

    private int width;

    private int height;

    private Stars stars;

    private Moon moon;

    private List<Cloud> clouds;

    private FireBird fireBird;

    private Forest forest;

    private Rock rock;

    private Castle castle;

    private Moat moat;

    private Reeds reeds;

    private LilyPads lilyPads;

    private Foreground foreground;

    private final List<Updatable> animated = new ArrayList<>();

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
        moon = new Moon(
                (int) (getWidth() * 0.82),
                (int) (getHeight() * 0.15),
                (int) (getWidth() * 0.055));

        clouds = new ArrayList<>();
        clouds.add(new Cloud(
                (int) (getWidth() * 0.15),
                (int) (getHeight() * 0.18),
                (int) (getWidth() * 0.09),
                (int) (getHeight() * 0.043),
                getWidth()));
        clouds.add(new Cloud(
                (int) (getWidth() * 0.45),
                (int) (getHeight() * 0.10),
                (int) (getWidth() * 0.12),
                (int) (getHeight() * 0.05),
                getWidth()));
        clouds.add(new Cloud(
                (int) (getWidth() * 0.65),
                (int) (getHeight() * 0.27),
                (int) (getWidth() * 0.10),
                (int) (getHeight() * 0.04),
                getWidth()));

        fireBird = new FireBird(
                (int) (getWidth() * 0.40),
                (int) (getHeight() * 0.31),
                0.0005 * getWidth());

        forest = new Forest(getWidth(), getHeight());

        rock = new Rock(
                getWidth() / 2,
                (int) (getHeight() * 0.74),
                getWidth(),
                getHeight());

        Random rnd = new Random();
        int spreadMin = (int) (0.15 * getWidth());
        int spreadMax = (int) (0.26 * getWidth());
        int spread = spreadMin + rnd.nextInt(spreadMax - spreadMin + 1);

        castle = new Castle(
                getWidth() / 2,
                (int) (getHeight() * 0.60),
                getWidth(),
                getHeight(),
                spread);

        int moatCy = (int) (getHeight() * 0.80);
        moat = new Moat(
                getWidth() / 2,
                moatCy,
                getWidth(),
                getHeight());

        int waterW = (int) (0.76 * getWidth());
        int waterH = (int) (0.157 * getHeight());
        int waterY = moatCy - (int) (0.043 * getHeight());
        int waterCenterY = waterY + waterH / 2;

        reeds = new Reeds(
                getWidth() / 2,
                waterCenterY,
                waterW,
                waterH,
                getWidth(),
                getHeight());

        lilyPads = new LilyPads(
                getWidth() / 2,
                waterCenterY,
                waterW,
                waterH,
                getWidth(),
                getHeight());

        foreground = new Foreground(getWidth(), getHeight());

        animated.addAll(clouds);
        animated.add(castle);
    }

    @Override
    public void update(double dt) {
        for (Updatable item : animated) {
            item.update(dt);
        }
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

        rock.draw(g);

        castle.draw(g);

        moat.draw(g);

        reeds.draw(g);

        lilyPads.draw(g);

        foreground.draw(g);
    }
}