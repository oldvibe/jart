package geometrical_shapes;

import java.awt.Color;

public class Rectangle implements Drawable {

    public Point a;
    public Point b;
    public Point c;
    public Point d;

    public Rectangle(Point p1, Point p2) {
        this.a = p1;
        this.b = p2;
        this.c = new Point(p2.getX(), p1.getY());
        this.d = new Point(p1.getX(), p2.getY());
    }

    public void draw(Displayable displayable) {
        new Line(a,b).draw(displayable);
        new Line(b,c).draw(displayable);
        new Line(c,d).draw(displayable);
        new Line(d,a).draw(displayable);
    }

    public Color getColor() {
        return Color.blue;
    }

}