package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives;

import ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements.World;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private World w;

    public DrawPanel() {
        w = new World(800, 600);
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);
        Graphics2D g = (Graphics2D) gr;
        w.draw(g);
    }
}
