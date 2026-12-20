package halowalk.routing;

import halowalk.model.Edge;

public class ShortestCost implements CostFunction {
    @Override
    public double cost(Edge e) {
        return e.length;
    }
}