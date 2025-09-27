package geometrical_shapes;

import java.awt.Color;

public class Triangle implements Drawable {

    private Point p1;
    private Point p2;
    private Point p3;

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public static Triangle random(int width, int height) {
        Point p1 = Point.random(width, height);
        Point p2 = Point.random(width, height);
        Point p3 = Point.random(width, height);


        return new Triangle(p1, p2, p3);
    }

    public void draw(Displayable displayable) {
        Color color = getColor();
        new Line(p1, p2).draw(displayable, color);
        new Line(p1, p3).draw(displayable, color);
        new Line(p3, p2).draw(displayable, color);
    }

    public void draw(Displayable displayable, Color color) {
        new Line(p1, p2).draw(displayable, color);
        new Line(p1, p3).draw(displayable, color);
        new Line(p3, p2).draw(displayable, color);
    }

    public Color getColor() {
        return new Color((float) (Math.random()), (float) (Math.random()), (float) (Math.random()));
    }
}