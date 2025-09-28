package geometrical_shapes;

import java.awt.Color;

public class Rectangle implements Drawable {
    private Point a;
    private Point b;
    private Point c;
    private Point d;

    public Rectangle(Point p1, Point p2) {
        this.a = p1;
        this.c = p2;
        this.b = new Point(p1.getX(), p2.getY());
        this.d = new Point(p2.getX(), p1.getY());
    }

    public void draw(Displayable displayable) {
        Color color = getColor();
     
        new Line(a, b).draw(displayable, color);
        new Line(b, c).draw(displayable, color);
        new Line(c, d).draw(displayable, color);
        new Line(d, a).draw(displayable, color);

    }
    public void draw(Displayable displayable, Color color) {     
        new Line(a, b).draw(displayable, color);
        new Line(b, c).draw(displayable, color);
        new Line(c, d).draw(displayable, color);
        new Line(d, a).draw(displayable, color);

    }

    public Color getColor() {
        return new Color((float) (Math.random()), (float) (Math.random()), (float) (Math.random()));
    }

}