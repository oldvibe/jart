package geometrical_shapes;

import java.awt.Color;

public class Line implements Drawable {
    private Point p1;
    private Point p2;

    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public static Line random(int w, int h) {
        return new Line(Point.random(w, h), Point.random(w, h));
    }

    public void draw(Displayable displayable) {
        int dx = this.p2.getX() - this.p1.getX();
        int dy = this.p2.getY() - this.p1.getY();

        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        float x_inc =  (float) dx / steps;
        float y_inc = (float) dy / steps;

        float x = this.p1.getX();
        float y = this.p1.getY();

        Color color = getColor();
        for (int i = 0; i <= steps; i++) {
            displayable.display((int) Math.round(x), (int) Math.round(y), color);
            x += x_inc;
            y += y_inc;
        }
    }

    public void draw(Displayable displayable, Color color) {
        int dx = this.p2.getX() - this.p1.getX();
        int dy = this.p2.getY() - this.p1.getY();

        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        float x_inc =  (float) dx / steps;
        float y_inc = (float) dy / steps;

        float x = this.p1.getX();
        float y = this.p1.getY();
        
        for (int i = 0; i <= steps; i++) {
            displayable.display((int) Math.round(x), (int) Math.round(y), color);
            x += x_inc;
            y += y_inc;
        }
    }

    public Color getColor() {
        return new Color((float) Math.random(), (float) Math.random(), (float) Math.random());
    }

}