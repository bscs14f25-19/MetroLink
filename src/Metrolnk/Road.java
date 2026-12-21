package Metrolnk;

public class Road {

    private int source;
    private int destination;
    private double distance;

    public Road(int source, int destination, double distance) {
        this.source = source;
        this.destination = destination;
        this.distance = distance;
    }

    public int getSource() {
        return source;
    }

    public int getDestination() {
        return destination;
    }

    public double getDistance() {
        return distance;
    }
}
