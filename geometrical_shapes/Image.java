package geometrical_shapes;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Image  implements Displayable {

    private BufferedImage image;
    private int width;
    private int height;



    public Image(int width, int height) {
        this.width = width;
        this.height = height;
        this.image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }

    public void display(int x, int y, Color color) {
        if (x >= 0  &&  x <= width && y >= 0  &&  y <= height) {
            image.setRGB(x, y, color.getRGB());
        }
    }
    public void save(String string) {
        try {
            File file = new File("fri_jamal.png");
            ImageIO.write(image, "PNG", file);
        } catch (IOException e) {
            System.out.println("err ===>  " + e);
            return ;
        }
    }

    public int getWidth() {
        return this.width;
    }

    // public void setWidth(int width) {
    //     this.width = width;
    // }

    public int getHeight() {
        return this.height;
    }

    // public  void setHeight(int height) {
    //     this.height = height;
    // }
}
