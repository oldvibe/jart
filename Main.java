import java.awt.Color;

import geometrical_shapes.*;


public class Main {
    public static void main(String[] args) {
        Image image = new Image(1000, 1000);
        Rectangle rectangle = new Rectangle(new Point(50, 50), new Point(300, 200));
        rectangle.draw(image);
        Triangle triangle = new Triangle(new Point(100, 100), new Point(500, 500), new Point(100, 500));
        triangle.draw(image, Color.WHITE);

        // for (int i = 0; i < 50; i++) {
        //     Line circle = Line.random(image.getWidth(), image.getHeight());
        //     circle.draw(image);
        // }
        image.save("image.png");
    }
}