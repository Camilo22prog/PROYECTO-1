package shapes;
import java.awt.*;

public class Circle extends Shape {
    private final int radius;
    public Circle(int x, int y, int radius) {
        this.x = x; this.y = y; this.radius = radius;
    }
    public void draw(Graphics2D g2) {
        g2.setColor(color);
        g2.fillOval(x - radius, y - radius, 2 * radius, 2 * radius);
    }
    public void moveTo(int nx, int ny) { x = nx; y = ny; }
}