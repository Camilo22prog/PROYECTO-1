import shapes.*;
import javax.swing.*;
import java.util.*;

public class SilkDisplay {
    private final JFrame frame;
    private final Canvas canvas;
    private final SquareSpiral spiral;
    private final List<Store> stores;
    private final List<Robot> robots;
    private final ProgressBar bar;

    public SilkDisplay(int length, List<Store> stores, List<Robot> robots) {
    this.stores = stores;
    this.robots = robots;
    spiral = new SquareSpiral(length);
    canvas = new Canvas();
    canvas.add(spiral);
    frame = new JFrame("SilkRoad");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.add(canvas);
    frame.pack();
    bar = new ProgressBar(10, 10, 200, 20, 1000); // máx 1000 por ahora
    canvas.add(bar);
    }
    public void updateProfit(int current, int max) {
        bar.setMax(max);          // añade este setter en ProgressBar
        bar.setValue(current);
        canvas.repaint();
    }

    public void makeVisible() {
        SwingUtilities.invokeLater(() -> frame.setVisible(true));
    }

    public void addStore(Store s) {
        int[] xy = spiral.toXY(s.getLocation());
        Circle c = new Circle(xy[0], xy[1], 10);
        c.changeColor(s.getColor());
        canvas.add(c);
        canvas.repaint();
    }
    
    public void addRobot(Robot r) {
        int[] xy = spiral.toXY(r.getLocation());
        Circle c = new Circle(xy[0], xy[1], 10);
        c.changeColor(r.getColor());
        canvas.add(c);
        canvas.repaint();
    }
    
        // Elimina tienda del canvas
    public void removeStore(Store s) {
        // Como Canvas no guarda referencias, lo más simple es:
        canvas.removeAll();          // limpia todo
        canvas.add(spiral);          // vuelve a pintar la espiral
        // repinta tiendas y robots que siguen vivos
        stores.forEach(this::addStore);
        robots.forEach(this::addRobot);
        canvas.repaint();
    }
    
    // Elimina robot del canvas
    public void removeRobot(Robot r) {
        // mismo truco
        canvas.removeAll(); //COMO ESTAMOS EN LA CLASE ROBOT, BORRAMOS TODOS LOS ROBOTS.
        canvas.add(spiral);
        stores.forEach(this::addStore);
        robots.forEach(this::addRobot);
        canvas.repaint();
    }
    
    // En lugar de refreshRobot genérico, haz uno que borre el círculo anterior
    public void moveRobot(Robot r) {
        // 1. borra todo
        canvas.removeAll();
        canvas.add(spiral);
        // 2. repinta tiendas
        stores.forEach(this::addStore);
        // 3. repinta robots (con posición ya actualizada)
        robots.forEach(this::addRobot);
        canvas.repaint();
    }
    // Actualiza posición de un robot ya dibujado
    public void refreshRobot(Robot r) {
        // volvemos a pintar todo (solución rápida)
        canvas.removeAll();
        canvas.add(spiral);
        stores.forEach(this::addStore);
        robots.forEach(this::addRobot);
        canvas.repaint();
    }
    
    // Limpia completamente el canvas
    public void clear() {
        canvas.removeAll();
        canvas.add(spiral);
        canvas.repaint();
    }
    
    

    public void dispose() { frame.dispose(); }
}