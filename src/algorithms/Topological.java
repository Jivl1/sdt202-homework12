package algorithms;

import graph.Digraph;

public class Topological {
    private Iterable<Integer> order;

    public Topological(Digraph G) {
        DirectedCycle finder = new DirectedCycle(G);
        if (!finder.hasCycle()) {
            order = new DepthFirstOrder(G).reversePost();
        }
    }

    public boolean isDAG() { return order != null; }

    public Iterable<Integer> order() { return order; }
}
