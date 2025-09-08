package shapes;
import java.awt.*;

public class ProgressBar extends Shape {
    private final int w, h, max;
    private int value;

    public ProgressBar(int x, int y, int w, int h, int max) {
        this.x = x; this.y = y; this.w = w; this.h = h;
        this.max = max;
    }
    public void setValue(int v) { value = v; }
    public void draw(Graphics2D g2) {
        g2.setColor(Color.LIGHT_GRAY);
        g2.fillRect(x, y, w, h);
        g2.setColor(Color.GREEN);
        int filled = (int)((double)value / max * w);
        g2.fillRect(x, y, filled, h);
        g2.setColor(Color.BLACK);
        g2.drawRect(x, y, w, h);
    }
}