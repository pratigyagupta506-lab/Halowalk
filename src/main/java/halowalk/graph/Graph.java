package halowalk.graph;

import halowalk.model.Edge;
import halowalk.model.Node;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private final Map<Long, Node> nodes = new HashMap<>();
    private final Map<Long, List<Edge>> adj = new HashMap<>();

    public void addNode(Node n) {
        nodes.put(n.id, n);
        adj.putIfAbsent(n.id, new ArrayList<>());
    }

    public void addEdge(Edge e) {
        adj.get(e.from.id).add(e);
    }

    // paidal chalne wali sadak dono taraf jaati hai
    public void addBidirectional(Node a, Node b, double len, long wayId) {
        addEdge(new Edge(a, b, len, wayId));
        addEdge(new Edge(b, a, len, wayId));
    }

    public Node getNode(long id) {
        return nodes.get(id);
    }

    public Collection<Node> allNodes() {
        return nodes.values();
    }

    public List<Edge> outgoing(long id) {
        return adj.getOrDefault(id, List.of());
    }
}