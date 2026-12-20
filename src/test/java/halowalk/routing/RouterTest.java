package halowalk.routing;

import halowalk.graph.Graph;
import halowalk.model.Node;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RouterTest {

    @Test
    void picksTheShorterTwoHopRoute() {
        Graph g = new Graph();
        Node a = new Node(1, 0, 0), b = new Node(2, 0, 0), c = new Node(3, 0, 0);
        g.addNode(a); g.addNode(b); g.addNode(c);
        g.addBidirectional(a, b, 100, 1);
        g.addBidirectional(b, c, 100, 2);
        g.addBidirectional(a, c, 250, 3);   // seedha hai par lamba

        List<Long> path = new Router().shortestPath(g, 1, 3, new ShortestCost());
        assertEquals(List.of(1L, 2L, 3L), path);
    }

    @Test
    void startEqualsGoalGivesSingleNode() {
        Graph g = new Graph();
        g.addNode(new Node(1, 0, 0));

        List<Long> path = new Router().shortestPath(g, 1, 1, new ShortestCost());
        assertEquals(List.of(1L), path);
    }

    @Test
    void unreachableGoalGivesEmptyList() {
        Graph g = new Graph();
        g.addNode(new Node(1, 0, 0));
        g.addNode(new Node(2, 0, 0));   // koi sadak nahi judi

        List<Long> path = new Router().shortestPath(g, 1, 2, new ShortestCost());
        assertEquals(List.of(), path);
    }
}