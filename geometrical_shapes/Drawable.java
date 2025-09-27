package geometrical_shapes;

import java.awt.Color;

public interface Drawable {
    public void draw(Displayable displayable, Color color);
    public void draw(Displayable displayable);
    public Color getColor();
}
