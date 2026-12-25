package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.Random;

public class Cloud implements Updatable {
    public static final Color CLOUD_COLOR = new Color(130, 120, 180, 130);

    private double x;
    private final double y;
    private final int sceneW;
    private final double speed;

    private final Ellipse2D[] ovals;
    private final double minX;
    private final double maxX;

    public Cloud(int x, int y, int cw, int ch, int sceneW) {
        this.x = x;
        this.y = y;
        this.sceneW = sceneW;

        Random rnd = new Random();
        int count = 3 + rnd.nextInt(5); // 3..7 овалов
        ovals = new Ellipse2D[count];

        // Базовый овал — в (0,0), остальные пристраиваются вокруг
        ovals[0] = new Ellipse2D.Double(0, 0, cw, ch);
        for (int i = 1; i < count; i++) {
            double ow = cw * (0.4 + rnd.nextDouble() * 0.4);
            double oh = ch * (0.6 + rnd.nextDouble() * 0.6);
            double ox = cw * (-0.2 + rnd.nextDouble() * 0.7);
            double oy = ch * (-0.5 + rnd.nextDouble() * 0.5);
            ovals[i] = new Ellipse2D.Double(ox, oy, ow, oh);
        }

        // Границы облака относительно якоря — для зацикливания
        Area tmp = new Area();
        for (Ellipse2D o : ovals) {
            tmp.add(new Area(o));
        }
        Rectangle2D b = tmp.getBounds2D();
        minX = b.getMinX();
        maxX = b.getMaxX();

        // Скорость в логических px/сек (медленно)
        speed = 8 + rnd.nextDouble() * 12; // 8..20
    }

    @Override
    public void update(double dt) {
        x += speed * dt;
        // Вышло за правый край — переносим влево (полностью за экран)
        if (x + minX > sceneW) {
            x = -maxX;
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        AffineTransform oldTransform = g.getTransform();

        Area cloudArea = new Area();
        for (Ellipse2D oval : ovals) {
            cloudArea.add(new Area(oval));
        }

        g.translate(x, y);
        g.setColor(CLOUD_COLOR);
        g.fill(cloudArea);

        g.setTransform(oldTransform);
        g.setColor(oldColor);
    }
}