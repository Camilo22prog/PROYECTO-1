package shapes;
import java.awt.*;

public abstract class Shape {
    protected int x, y;
    protected Color color = Color.BLACK;
    public abstract void draw(Graphics2D g2);
    public void changeColor(Color c) { color = c; }
}