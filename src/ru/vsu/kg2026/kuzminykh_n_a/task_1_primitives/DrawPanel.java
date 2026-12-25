package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives;

import ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements.World;
import ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.utils.ScreenConverter;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private World w = new World(ScreenConverter.WIDTH, ScreenConverter.HEIGHT);

    public DrawPanel() {
        setBackground(new Color(10, 15, 45));
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);

        Graphics2D g = (Graphics2D) gr.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        ScreenConverter.scale(g, getWidth(), getHeight());
        w.draw(g);

        g.dispose();
    }
}
