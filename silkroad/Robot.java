import java.awt.*;

public class Robot {
    private int location;
    private final int initLocation;
    private final Color color = new Color((int)(Math.random()*0x1000000));

    public Robot(int location) {
        this.location = location;
        this.initLocation = location;
    }
    public int getLocation() { return location; }
    public void move(int m) { location += m; }
    public void reset() { location = initLocation; }
    public Color getColor() { return color; }
}