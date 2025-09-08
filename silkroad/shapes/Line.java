package shapes;
import java.awt.*;

public class Line extends Shape {
    private final int x2, y2;
    public Line(int x1, int y1, int x2, int y2) {
        this.x = x1; this.y = y1;
        this.x2 = x2; this.y2 = y2;
    }
    public void draw(Graphics2D g2) {
        g2.setColor(color);
        g2.drawLine(x, y, x2, y2);
    }
}