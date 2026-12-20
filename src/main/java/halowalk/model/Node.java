package halowalk.model;

public class Node {
    public final long id;
    public final double lat, lon;

    public Node(long id, double lat, double lon) {
        this.id = id;
        this.lat = lat;
        this.lon = lon;
    }
}