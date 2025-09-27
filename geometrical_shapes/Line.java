package geometrical_shapes;

import java.awt.Color;
// import java.awt.Graphics2D;

public class Line implements Drawable {

    public Point p1;
    public Point p2;


    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public static Line random(int width, int height) {
        Point p1 = Point.random(width, height);
        Point p2 = Point.random(width, height);

        return new Line(p1, p2);
    }

    public void draw(Displayable displayable) {
        // p1.draw(displayable);
        // p2.draw(displayable);
        
        
    }

    public Color getColor() {
        return Color.BLUE;
    }


}