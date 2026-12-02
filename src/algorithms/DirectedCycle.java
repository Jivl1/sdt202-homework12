package algorithms;

import graph.Digraph;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Finds a directed cycle (textbook DirectedCycle).
 * A cycle among prerequisites means the courses can never be ordered.
 */
public class DirectedCycle {
    private final boolean[] marked;   // visited?
    private final int[] edgeTo;       // edgeTo[w] = vertex we came from to reach w
    private final boolean[] onStack;  // vertices on the current DFS call stack
    private Deque<Integer> cycle;     // the cycle found, or null

    public DirectedCycle(Digraph G) {
        marked = new boolean[G.V()];
        onStack = new boolean[G.V()];
        edgeTo = new int[G.V()];
        for (int v = 0; v < G.V(); v++)
            if (!marked[v] && cycle == null) dfs(G, v);
    }

    private void dfs(Digraph G, int v) {
        onStack[v] = true;
        marked[v] = true;
        for (int w : G.adj(v)) {
            if (cycle != null) return;           // already found one, stop
            else if (!marked[w]) {
                edgeTo[w] = v;
                dfs(G, w);
            } else if (onStack[w]) {             // back edge => cycle
                cycle = new ArrayDeque<>();
                for (int x = v; x != w; x = edgeTo[x]) cycle.push(x);
                cycle.push(w);
                cycle.push(v);
            }
        }
        onStack[v] = false;
    }

    public boolean hasCycle() { return cycle != null; }

    /** Vertices of a cycle (first == last), or null if the graph is acyclic. */
    public Iterable<Integer> cycle() { return cycle; }
}
