package algorithms;

import graph.Digraph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * DFS vertex orderings (textbook DepthFirstOrder).
 * Reverse postorder of a DAG is a topological order.
 */
public class DepthFirstOrder {
    private final boolean[] marked;
    private final List<Integer> pre = new ArrayList<>();   // vertices in preorder
    private final List<Integer> post = new ArrayList<>();  // vertices in postorder
    private final Deque<Integer> reversePost = new ArrayDeque<>(); // stack => reverse postorder

    public DepthFirstOrder(Digraph G) {
        marked = new boolean[G.V()];
        for (int v = 0; v < G.V(); v++)
            if (!marked[v]) dfs(G, v);
    }

    private void dfs(Digraph G, int v) {
        marked[v] = true;
        pre.add(v);
        for (int w : G.adj(v))
            if (!marked[w]) dfs(G, w);
        post.add(v);
        reversePost.push(v); // pushed after all descendants => ends up before them
    }

    public Iterable<Integer> pre() { return pre; }
    public Iterable<Integer> post() { return post; }
    public Iterable<Integer> reversePost() { return reversePost; }
}
