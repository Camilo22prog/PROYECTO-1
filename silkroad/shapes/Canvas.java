package shapes;
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Canvas extends JPanel {
    private final java.util.List<Shape> shapes = new ArrayList<>();

    public Canvas() {
        setPreferredSize(new Dimension(600, 600));
    }

    public void add(Shape s) { shapes.add(s); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        for (Shape s : shapes) s.draw(g2);
    }
}