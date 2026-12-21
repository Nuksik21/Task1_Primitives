package ru.vsu.kg2026.kuzminykh_n_a.task_1_primitives.elements;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Forest {
    private static final Color TREE_COLOR = new Color(20, 15, 40);

    private final int width;
    private final int baseY;
    private final int groundHeight;
    private final List<int[]> trees;

    public Forest(int width, int height) {
        this.width = width;
        this.baseY = (int) (height * 0.62);
        this.groundHeight = Math.max(1, (int) (height * 0.0143));

        double scaleW = width / 1000.0;
        double scaleH = height / 700.0;

        trees = new ArrayList<>();
        Random rnd = new Random();
        int x = 0;
        while (x < width) {
            int treeW = (int) ((30 + rnd.nextInt(30)) * scaleW);
            int treeH = (int) ((30 + rnd.nextInt(40)) * scaleH);
            trees.add(new int[]{x, treeW, treeH});
            x += Math.max(1, treeW - (int) (5 * scaleW));
        }
    }

    public void draw(Graphics2D g) {
        Color oldColor = g.getColor();
        g.setColor(TREE_COLOR);

        for (int[] t : trees) {
            int x = t[0];
            int treeW = t[1];
            int treeH = t[2];
            g.fillPolygon(
                    new int[]{x, x + treeW / 2, x + treeW},
                    new int[]{baseY, baseY - treeH, baseY},
                    3);
        }

        g.fillRect(0, baseY, width, groundHeight);
        g.setColor(oldColor);
    }
}
