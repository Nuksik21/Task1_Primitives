package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.Path2D;
import java.util.Random;

public class Tower implements Updatable {
    private final int x;
    private final int y;
    private final int tw;
    private final int th;
    private final double sceneW;
    private final double sceneH;
    private final Color wall;
    private final Color roof;
    private final Color outline;

    private double phase;
    private final double phaseSpeed;

    public Tower(int x, int y, int tw, int th,
                 double sceneW, double sceneH,
                 Color wall, Color roof, Color outline) {
        this.x = x;
        this.y = y;
        this.tw = tw;
        this.th = th;
        this.sceneW = sceneW;
        this.sceneH = sceneH;
        this.wall = wall;
        this.roof = roof;
        this.outline = outline;

        Random rnd = new Random();
        phase = rnd.nextDouble() * Math.PI * 2;
        phaseSpeed = 2.5 + rnd.nextDouble() * 2.0; // rad/sec
    }

    @Override
    public void update(double dt) {
        phase += phaseSpeed * dt;
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        // Стена
        g.setColor(wall);
        g.fillRect(x, y, tw, th);
        g.setColor(outline);
        g.drawRect(x, y, tw, th);

        // Крыша
        int roofH = (int) (0.0643 * sceneH);
        Path2D roofShape = new Path2D.Double();
        roofShape.moveTo(x - 0.008 * sceneW, y);
        roofShape.lineTo(x + tw / 2.0, y - roofH);
        roofShape.lineTo(x + tw + 0.008 * sceneW, y);
        roofShape.closePath();
        g.setColor(roof);
        g.fill(roofShape);
        g.setColor(outline);
        g.draw(roofShape);

        // Флагшток
        int fx = x + tw / 2;
        int fy = y - roofH;
        int poleH = (int) (0.05 * sceneH);
        g.setColor(new Color(220, 220, 220));
        g.setStroke(new BasicStroke(2));
        g.drawLine(fx, fy, fx, fy - poleH);
        g.setStroke(oldStroke);

        // Флаг (волнистый)
        int flagW = (int) (0.025 * sceneW);
        int flagH = (int) (0.0286 * sceneH);
        double topY = fy - poleH;
        double botY = topY + flagH;
        double wave = Math.sin(phase) * flagH * 0.18;
        double tipX = fx + flagW;
        double tipY = topY + flagH / 2.0 + wave;

        Path2D flag = new Path2D.Double();
        flag.moveTo(fx, topY);
        flag.quadTo(fx + flagW * 0.5, topY - wave * 0.5, tipX, tipY);
        flag.quadTo(fx + flagW * 0.5, botY + wave * 0.5, fx, botY);
        flag.closePath();
        g.setColor(new Color(180, 40, 60));
        g.fill(flag);

        // Окна-арки
        g.setColor(new Color(255, 220, 60));
        int winW = (int) (0.01 * sceneW);
        int winH = (int) (0.02 * sceneH);
        drawArchWindow(g, fx - winW / 2, y + (int) (0.043 * sceneH), winW, winH);
        drawArchWindow(g, fx - winW / 2, y + (int) (0.10 * sceneH), winW, winH);

        g.setColor(oldColor);
    }

    private void drawArchWindow(Graphics2D g, int wx, int wy, int ww, int wh) {
        g.fillRect(wx, wy + wh / 2, ww, wh / 2);
        g.fillArc(wx, wy, ww, wh, 0, 180);
    }
}