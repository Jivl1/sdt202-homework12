package graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Directed graph stored as an array of adjacency lists (textbook Digraph).
 * Vertices are integers 0..V-1. Edge v->w means "v must come before w".
 */
public class Digraph {
    private final int V;                 // number of vertices
    private int E;                       // number of edges
    private final List<List<Integer>> adj; // adj.get(v) = vertices pointed to by v

    public Digraph(int V) {
        if (V < 0) throw new IllegalArgumentException("Number of vertices must be non-negative");
        this.V = V;
        this.E = 0;
        adj = new ArrayList<>(V);
        for (int v = 0; v < V; v++) adj.add(new ArrayList<>());
    }

    public int V() { return V; }
    public int E() { return E; }

    /** Adds the directed edge v->w. */
    public void addEdge(int v, int w) {
        validateVertex(v);
        validateVertex(w);
        adj.get(v).add(w);
        E++;
    }

    /** Vertices adjacent from v (the ones v points to). */
    public Iterable<Integer> adj(int v) {
        validateVertex(v);
        return adj.get(v);
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= V)
            throw new IllegalArgumentException("Vertex " + v + " is not between 0 and " + (V - 1));
    }
}
