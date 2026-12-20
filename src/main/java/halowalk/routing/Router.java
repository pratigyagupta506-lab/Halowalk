package halowalk.routing;

import halowalk.graph.Graph;
import halowalk.model.Edge;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Router {
    private record QueueEntry(long nodeId, double cost) {}

    public List<Long> shortestPath(Graph g, long start, long goal, CostFunction cf) {
        Map<Long, Double> dist = new HashMap<>();
        Map<Long, Long> parent = new HashMap<>();
        PriorityQueue<QueueEntry> pq =
                new PriorityQueue<>(Comparator.comparingDouble(QueueEntry::cost));

        dist.put(start, 0.0);
        pq.add(new QueueEntry(start, 0.0));

        while (!pq.isEmpty()) {
            QueueEntry cur = pq.poll();
            if (cur.nodeId() == goal) break;
            // purani entry: is node tak pehle hi sasta raasta mil chuka hai
            if (cur.cost() > dist.get(cur.nodeId())) continue;

            for (Edge e : g.outgoing(cur.nodeId())) {
                double newCost = cur.cost() + cf.cost(e);
                if (newCost < dist.getOrDefault(e.to.id, Double.POSITIVE_INFINITY)) {
                    dist.put(e.to.id, newCost);
                    parent.put(e.to.id, cur.nodeId());
                    pq.add(new QueueEntry(e.to.id, newCost));
                }
            }
        }

        if (!dist.containsKey(goal)) return List.of();   // koi raasta nahi

        List<Long> path = new ArrayList<>();
        for (Long at = goal; at != null; at = parent.get(at)) path.add(at);
        Collections.reverse(path);
        return path;
    }
}