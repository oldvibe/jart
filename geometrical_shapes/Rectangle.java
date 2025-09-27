package geometrical_shapes;

import java.awt.Color;

public class Rectangle implements Drawable {

    public Point a;
    public Point b;
    public Point c;
    public Point d;

    public Rectangle(Point p1, Point p2) {
        this.a = p1;
        this.c = p2;
        this.b = new Point(p1.getX(), p2.getY());
        this.d = new Point(p2.getX(), p1.getY());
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