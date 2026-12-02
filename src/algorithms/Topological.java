package algorithms;

import graph.Digraph;

/**
 * Topological order of a directed graph (textbook Topological).
 * Exists only if the graph is a DAG; the order is the reverse DFS postorder.
 */
public class Topological {
    private Iterable<Integer> order; // null if the graph has a cycle

    public Topological(Digraph G) {
        DirectedCycle finder = new DirectedCycle(G);
        if (!finder.hasCycle()) {
            order = new DepthFirstOrder(G).reversePost();
        }
    }

    public boolean isDAG() { return order != null; }

    /** Vertices in topological order, or null if the graph is not a DAG. */
    public Iterable<Integer> order() { return order; }
}
