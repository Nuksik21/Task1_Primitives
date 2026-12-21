package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.util.Random;

public class Cloud {
    public static final Color CLOUD_COLOR = new Color(130, 120, 180, 130);

    private final int x;
    private final int y;
    private final Ellipse2D[] ovals;

    public Cloud(int x, int y, int cw, int ch) {
        this.x = x;
        this.y = y;

        Random rnd = new Random();
        int count = 3 + rnd.nextInt(5); // 3..7 овалов
        ovals = new Ellipse2D[count];

        ovals[0] = new Ellipse2D.Double(x, y, cw, ch);

        for (int i = 1; i < count; i++) {
            double ow = cw * (0.4 + rnd.nextDouble() * 0.4); // 0.4..0.8 от cw
            double oh = ch * (0.6 + rnd.nextDouble() * 0.6); // 0.6..1.2 от ch
            double ox = x + cw * (-0.2 + rnd.nextDouble() * 0.7);
            double oy = y + ch * (-0.5 + rnd.nextDouble() * 0.5);
            ovals[i] = new Ellipse2D.Double(ox, oy, ow, oh);
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();

        Area cloudArea = new Area();
        for (Ellipse2D oval : ovals) {
            cloudArea.add(new Area(oval));
        }

        g.setColor(CLOUD_COLOR);
        g.fill(cloudArea);

        g.setColor(oldColor);
    }
}
