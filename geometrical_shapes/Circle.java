package geometrical_shapes;

import java.awt.Color;

public class Circle implements Drawable {
    public Point center;
    public int radius;

    public Circle(Point p1, int p2) {
        this.center = p1;
        this.radius = p2;
    }

    public static Circle random(int w, int h) {
        return new Circle(Point.random(w, h), (int) (Math.random() * (Math.min(w, h) / 2)));
    }

    public void draw(Displayable displayable) {
        int cx = this.center.getX();
        int cy = this.center.getY();
        int r = this.radius;

        int x = cx;
        int y = cy - r;
        Color color = this.getColor();
        while (y <= cy) {
            displayable.display(x, y, color);
            displayable.display(2 * cx - x, y, color);
            displayable.display(x, 2 * cy - y, color);
            displayable.display(2 * cx - x, 2 * cy - y, color);

            double a = new Point(cx, cy).distance(new Point(x + 1, y));
            double b = new Point(cx, cy).distance(new Point(x, y + 1));
            double c = new Point(cx, cy).distance(new Point(x + 1, y + 1));

            double closest = closest_to_target(a, b, c, r);

            if (closest == a) {
                x += 1;
            } else if (closest == b) {
                y += 1;
            } else {    
                x += 1;
                y += 1;
            }
        }
    }

    public void draw(Displayable displayable, Color color) {
        int cx = this.center.getX();
        int cy = this.center.getY();
        int r = this.radius;

        int x = cx;
        int y = cy - r;
        
        while (y <= cy) {
            displayable.display(x, y, color);
            displayable.display(2 * cx - x, y, color);
            displayable.display(x, 2 * cy - y, color);
            displayable.display(2 * cx - x, 2 * cy - y, color);

            double a = new Point(cx, cy).distance(new Point(x + 1, y));
            double b = new Point(cx, cy).distance(new Point(x, y + 1));
            double c = new Point(cx, cy).distance(new Point(x + 1, y + 1));

            double closest = closest_to_target(a, b, c, r);

            if (closest == a) {
                x += 1;
            } else if (closest == b) {
                y += 1;
            } else {    
                x += 1;
                y += 1;
            }
        }
    }

    public Color getColor() {
        return new Color((float) Math.random(), (float) Math.random(), (float) Math.random());
    }

    

    private double closest_to_target(double a, double b, double c, double target) {
        double diff_a = Math.abs(a - target);
        double diff_b = Math.abs(b - target);
        double diff_c = Math.abs(c - target);

        if (diff_a <= diff_b && diff_a <= diff_c) {
            return a;
        } else if (diff_b <= diff_c) {
            return b;
        } else {
            return c;
        }
    }
}