package cz.uhk.fim.model;

import java.awt.*;

public class Line extends GraphObject {
    protected Point endCoord;
    protected int width;

    public Line(Point start, Point end, Color color, int width) {
        super(start, color, false);
        this.endCoord = end;
        this.width = width;
    }

    public Point getEndCoord() {
        return endCoord;
    }

    public void setEndCoord(Point endCoord) {
        this.endCoord = endCoord;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override
    public boolean over(int x, int y) {
        double x1 = coord.x;
        double y1 = coord.y;
        double x2 = endCoord.x;
        double y2 = endCoord.y;

        double lineLenSq = (x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1);
        if (lineLenSq == 0) return Math.sqrt((x - x1) * (x - x1) + (y - y1) * (y - y1)) <= width / 2.0 + 2;

        double t = ((x - x1) * (x2 - x1) + (y - y1) * (y2 - y1)) / lineLenSq;
        t = Math.max(0, Math.min(1, t));

        double projectionX = x1 + t * (x2 - x1);
        double projectionY = y1 + t * (y2 - y1);

        double dist = Math.sqrt((x - projectionX) * (x - projectionX) + (y - projectionY) * (y - projectionY));
        return dist <= width / 2.0 + 2;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        if (width <= 1) {
            g.drawLine(coord.x, coord.y, endCoord.x, endCoord.y);
        } else {
            Graphics2D g2 = (Graphics2D) g;
            Stroke oldStroke = g2.getStroke();
            g2.setStroke(new BasicStroke(width));
            g2.drawLine(coord.x, coord.y, endCoord.x, endCoord.y);
            g2.setStroke(oldStroke);
        }
    }

    @Override
    public void move(int x, int y) {
        int dx = x - coord.x;
        int dy = y - coord.y;
        coord.setLocation(x, y);
        endCoord.translate(dx, dy);
    }

    @Override
    public String toString() {
        return "line (" + coord + " to " + endCoord + ") " + color + " width " + width;
    }
}
