import java.awt.*;

public class Store {
    private final int location;
    private int tenges;
    private final Color color = new Color((int)(Math.random()*0x1000000));

    public Store(int location, int tenges) {
        this.location = location;
        this.tenges = tenges;
    }
    public int getLocation() { return location; }
    public int getTenges() { return tenges; }
    public Color getColor() { return color; }
    public void resupply() { /* por ahora nada */ }
}