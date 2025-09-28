package geometrical_shapes;

import java.awt.Color;

public class Point implements Drawable {
    private int x;
    private int y;


    public Point(int x, int y) {
        this.x = x;
        this.y = y;
        
    }

    public static Point random(int width, int height) {
        int x = (int)(Math.random() * width);
        int y = (int)(Math.random() * height);

        return new Point(x, y);
    }



    public void draw(Displayable displayable) {
        displayable.display(x, y, getColor());
    }

    public void draw(Displayable displayable, Color color) {
        displayable.display(x, y, color);
    }

    public Color getColor() {
        return new Color((float) Math.random(), (float) (Math.random()), (float) (Math.random()));
    }
    public int getX(){
        return x;
    }
       public int getY(){
        return y;
    }

    public double distance(Point p2) {
        int dx = p2.getX() - this.getX();
        int dy = p2.getY() - this.getY();
        return Math.sqrt((Math.pow(dx, 2)) + Math.pow(dy, 2));
    }
}