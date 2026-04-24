package cz.uhk.fim.model;

import java.awt.*;

public class Rectangle extends GraphObject {
    protected int width;
    protected int height;

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public Rectangle(int sx, int sy, Color color, boolean filled, int width, int height) {
        this(new Point(sx,sy), color, filled, width, height);
    }

    public Rectangle(Point coord, Color barva, boolean filled, int width, int height) {
        super(coord, barva, filled);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(color);
        if (filled)
            g.fillRect(coord.x- width /2, coord.y- height /2, width, height);
        else
            g.drawRect(coord.x- width /2, coord.y- height /2, width, height);
    }

    @Override
    public String toString() {
        return "rectangle (" + coord + ") " + color + " " + filled;
    }

    @Override
    public boolean over(int x, int y) {
        int sx = coord.x;
        int sy = coord.y;

        return sx-width/2 <= x && x <= sx+width/2 && sy-height/2 <= y && y <= sy+height/2
                && filled || ( x < sx-width/2 + 2  || x >= sx+width/2 - 2 || y < sy-height/2 + 2 || y <= sy+height/2 - 2);
    }
}
