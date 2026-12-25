package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives;

import ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements.World;
import ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.utils.ScreenConverter;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private World world = new World(ScreenConverter.WIDTH, ScreenConverter.HEIGHT);
    private final Timer timer;
    private boolean paused;
    private long lastTime;

    public DrawPanel() {
        setBackground(new Color(10, 15, 45));

        timer = new Timer(40, e -> {
            long now = System.nanoTime();
            double dt = Math.min((now - lastTime) / 1_000_000_000.0, 0.1);
            lastTime = now;
            world.update(dt);
            repaint();
        });
    }

    @Override
    public void addNotify() {
        super.addNotify();
        if (!paused) {
            startTimer();
        }
    }

    @Override
    public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    private void startTimer() {
        lastTime = System.nanoTime();
        timer.start();
    }

    public boolean toggleAnimation() {
        paused = !paused;
        if (paused) {
            timer.stop();
        } else if (isDisplayable()) {
            startTimer();
        }
        return !paused;
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);

        Graphics2D g = (Graphics2D) gr.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        ScreenConverter.scale(g, getWidth(), getHeight());
        world.draw(g);

        g.dispose();
    }
}