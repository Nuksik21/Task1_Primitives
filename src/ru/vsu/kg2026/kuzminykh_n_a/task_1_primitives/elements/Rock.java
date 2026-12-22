package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.awt.geom.Path2D;

public class Rock {
    private static final Color FILL_COLOR = new Color(35, 30, 50);
    private static final Color OUTLINE_COLOR = new Color(55, 48, 75);

    private final Path2D rock;

    public Rock(int cx, int baseY, double sceneW, double sceneH) {
        rock = new Path2D.Double();
        rock.moveTo(cx - 0.25 * sceneW, baseY + 0.057 * sceneH);
        rock.lineTo(cx - 0.20 * sceneW, baseY - 0.086 * sceneH);
        rock.lineTo(cx - 0.13 * sceneW, baseY - 0.157 * sceneH);
        rock.lineTo(cx - 0.05 * sceneW, baseY - 0.20 * sceneH);
        rock.lineTo(cx + 0.05 * sceneW, baseY - 0.20 * sceneH);
        rock.lineTo(cx + 0.13 * sceneW, baseY - 0.157 * sceneH);
        rock.lineTo(cx + 0.20 * sceneW, baseY - 0.086 * sceneH);
        rock.lineTo(cx + 0.25 * sceneW, baseY + 0.057 * sceneH);
        rock.closePath();
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        Stroke oldStroke = g.getStroke();

        g.setColor(FILL_COLOR);
        g.fill(rock);

        g.setColor(OUTLINE_COLOR);
        g.setStroke(new BasicStroke(2));
        g.draw(rock);

        g.setStroke(oldStroke);
        g.setColor(oldColor);
    }
}