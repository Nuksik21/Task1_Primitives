package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {
    public DrawPanel() {
    }

    @Override
    public void paint(Graphics gr) {
        super.paint(gr);
        Graphics2D g = (Graphics2D) gr;
        DrawingUtils.drawSun(g,200, 100, 50, 90, 15, Color.ORANGE);
        DrawingUtils.drawSun(g, 400, 200, 30, 150, 31, Color.BLUE);
    }
}
