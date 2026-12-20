package halowalk.routing;

import halowalk.model.Edge;

public interface CostFunction {
    double cost(Edge e);
}