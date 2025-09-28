import java.awt.Color;

import geometrical_shapes.*;


public class Main {
    public static void main(String[] args) {
        Image image = new Image(1000, 1000);
        Rectangle rectangle = new Rectangle(new Point(50, 50), new Point(150, 300));
        rectangle.draw(image, Color.WHITE);
        Triangle triangle = new Triangle(new Point(500, 600), new Point(200, 700), new Point(800, 900));
        triangle.draw(image, Color.WHITE);

        for (int i = 0; i < 50; i++) {
            Circle circle = Circle.random(image.getWidth(), image.getHeight());
            circle.draw(image);
        }
        image.save("image.png");
    }
}