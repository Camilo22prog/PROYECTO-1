import java.util.*;

public class SilkRoad {
    private final int length;
    private final List<Store> stores = new ArrayList<>();
    private final List<Robot> robots = new ArrayList<>();
    private final SilkDisplay display;
    private int profit = 0;

    public SilkRoad(int length) {
        this.length = length;
        this.display = new SilkDisplay(length, stores, robots);
    }

    public void placeStore(int location, int tenges) {
        Store s = new Store(location, tenges);
        stores.add(s);
        display.addStore(s);
    }

    public void placeRobot(int location) {
        Robot r = new Robot(location);
        robots.add(r);
        display.addRobot(r);
    }

    public void makeVisible() { display.makeVisible(); }

   public static void main(String[] args) {
    SilkRoad road = new SilkRoad(20);
    road.makeVisible();

    road.placeStore(5, 100);
    road.placeRobot(2);
    road.placeStore(12, 80);

    road.moveRobot(2, 3);      // robot a posición 5
    road.removeStore(5);       // borra tienda
    road.returnRobots();       // robots vuelven a 2
    road.reboot();             // pantalla limpia
    }
    
    public void removeStore(int location) {
        Iterator<Store> it = stores.iterator();
        while (it.hasNext()) {
            Store s = it.next();
            if (s.getLocation() == location) {
                it.remove();
                display.removeStore(s);
                return;
            }
        }
    }
    
    public void removeRobot(int location) {
        Iterator<Robot> it = robots.iterator();
        while (it.hasNext()) {
            Robot r = it.next();
            if (r.getLocation() == location) {
                it.remove();
                display.removeRobot(r);
                return;
            }
        }
    }
    
    public void moveRobot(int location, int meters) {
        for (Robot r : robots) {
            if (r.getLocation() == location) {
                r.move(meters);
                display.moveRobot(r);   // <-- nuevo método
                return;
            }
        }
    }
    
    
    
    public void returnRobots() {
        for (Robot r : robots) r.reset();
        display.clear();          // repinta todo
    }
    
    public void reboot() {
        stores.clear();
        robots.clear();
        profit = 0;
        display.clear();
    }
}