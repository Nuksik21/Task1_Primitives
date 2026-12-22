package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.Path2D;

public class Tower {
    private final int x;
    private final int y;
    private final int tw;
    private final int th;
    private final double sceneW;
    private final double sceneH;
    private final Color wall;
    private final Color roof;
    private final Color outline;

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
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        g.setColor(wall);
        g.fillRect(x, y, tw, th);
        g.setColor(outline);
        g.drawRect(x, y, tw, th);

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

        int fx = x + tw / 2;
        int fy = y - roofH;
        int poleH = (int) (0.05 * sceneH);
        g.setColor(new Color(220, 220, 220));
        g.setStroke(new BasicStroke(2));
        g.drawLine(fx, fy, fx, fy - poleH);
        g.setStroke(oldStroke);

        int flagW = (int) (0.025 * sceneW);
        int flagH = (int) (0.0286 * sceneH);
        g.setColor(new Color(180, 40, 60));
        Path2D flag = new Path2D.Double();
        flag.moveTo(fx, fy - poleH);
        flag.lineTo(fx + flagW, fy - poleH + flagH / 2.0);
        flag.lineTo(fx, fy - poleH + flagH);
        flag.closePath();
        g.fill(flag);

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