
public class Road {

    private Location start;
    private Location end;
    private double distance;
    private boolean blocked;

    public Road(Location start, Location end, double distance) {
        this.start = start;
        this.end = end;
        this.distance = distance;
        this.blocked = false;
    }

    public Location getStart() {
        return start;
    }

    public Location getEnd() {
        return end;
    }

    public double getDistance() {
        return distance;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}
