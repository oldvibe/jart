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

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void draw(Displayable displayable) {
        displayable.display(x, y, this.getColor());
    }

    public Color getColor() {
        return Color.RED;
    }
    public int getX(){
        return x;
    }
       public int getY(){
        return y;
    }
}