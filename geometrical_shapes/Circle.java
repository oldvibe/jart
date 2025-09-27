package geometrical_shapes;

import java.awt.Color;

public class Circle implements Drawable {
    private Point center;
    private int radius;

    public Circle(Point p1, int p2) {
        this.center = p1;
        this.radius = p2;
    }

    // public static Circle random(int w, int h) {
    //     if ( >= 0 && )
    //     Point center = Point.random(w, h);
    // }

    public void draw(Displayable displayable) {

    }

    public void draw(Displayable displayable, Color color) {
 
    }

    public Color getColor() {
        return new Color((float) Math.random(), (float) Math.random(), (float) Math.random());
    }

}