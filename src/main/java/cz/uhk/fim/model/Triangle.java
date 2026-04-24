package cz.uhk.fim.model;

import java.awt.*;

public class Triangle extends GraphObject {
    Point[] vert;

    private static Point getCenter(Point[] pts) {
        int x = 0;
        int y = 0;
        for (int i = 0; i < 3; i++) {
            x += pts[i].x;
            y += pts[i].y;
        }

        return new Point(x / 3, y / 3);
    }

    public Triangle(Point[] vert, Color barva, boolean vypln) {
        super(getCenter(vert), barva, vypln);
        this.vert = vert;
    }

    public Point[] getVert() {
        return vert;
    }

    public Color getBarva() {
        return color;
    }

    public boolean isFilled() {
        return filled;
    }

    public Point getCoord() {
        return coord;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        int[] vx = new int[3];
        int[] vy = new int[3];
        for (int i = 0; i < 3; i++) {
            vx[i] = vert[i].x;
            vy[i] = vert[i].y;
        }

        if (filled)
            g.fillPolygon(vx, vy, 3);
        else
            g.drawPolygon(vx, vy, 3);
    }

    @Override
    public String toString() {
        return "triangle (" + coord + ") " + color + " " + filled;

    }

    @Override
    public boolean over(int x, int y) {
        int x0 = vert[0].x, y0 = vert[0].y;
        int x1 = vert[1].x, y1 = vert[1].y;
        int x2 = vert[2].x, y2 = vert[2].y;

        boolean d1 = cross(x, y, x0, y0, x1, y1) < 0;
        boolean d2 = cross(x, y, x1, y1, x2, y2) < 0;
        boolean d3 = cross(x, y, x2, y2, x0, y0) < 0;

        boolean inside = (d1 == d2) && (d2 == d3);

        if (!inside) return false;

        if (filled) return true;

        float s = 0.85f;
        int cx = coord.x, cy = coord.y;
        int ix0 = cx + (int) ((x0 - cx) * s), iy0 = cy + (int) ((y0 - cy) * s);
        int ix1 = cx + (int) ((x1 - cx) * s), iy1 = cy + (int) ((y1 - cy) * s);
        int ix2 = cx + (int) ((x2 - cx) * s), iy2 = cy + (int) ((y2 - cy) * s);

        boolean e1 = cross(x, y, ix0, iy0, ix1, iy1) < 0;
        boolean e2 = cross(x, y, ix1, iy1, ix2, iy2) < 0;
        boolean e3 = cross(x, y, ix2, iy2, ix0, iy0) < 0;

        boolean insideInner = (e1 == e2) && (e2 == e3);

        return !insideInner;
    }

    private int cross(int px, int py, int ax, int ay, int bx, int by) {
        return (px - bx) * (ay - by) - (ax - bx) * (py - by);
    }
}
