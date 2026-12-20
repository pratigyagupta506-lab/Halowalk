package halowalk.model;


public class Edge {
    public final Node from, to;
    public final double length;   // metres
    public final long wayId;      // OSM road id, ratings isi se judengi
    public double risk;           // 0 se 1, baad mein bharenge

    public Edge(Node from, Node to, double length, long wayId) {
        this.from = from;
        this.to = to;
        this.length = length;
        this.wayId = wayId;
    }
}

