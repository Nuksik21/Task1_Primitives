package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives;

import ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements.World;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private World w;

    public DrawPanel() {
        w = new World(800, 600);
    }

    protected void paintComponent(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;
        g.setBackground(Color.WHITE);
        g.drawLine(0, 0, 100, 100);
        w.draw(g);
    }

    /*Sun s1, s2;
    public DrawPanel() {
        s1 = new Sun(200, 100, 50, 90, 15, Color.ORANGE);
        s2 = new Sun(400, 200, 30, 150, 31, Color.BLUE);
    }

    @Override
    public void paint(Graphics gr) {
        super.paint(gr);
        Graphics2D g = (Graphics2D) gr;

        s1.draw(g);
        s2.draw(g);
    }*/
}
