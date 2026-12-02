package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A Digraph whose vertices are named by Strings (textbook SymbolDigraph idea).
 * Keeps a symbol table name->index and an array index->name.
 */
public class SymbolDigraph {
    private final Map<String, Integer> st = new HashMap<>(); // name -> index
    private final List<String> keys = new ArrayList<>();      // index -> name
    private final List<int[]> pendingEdges = new ArrayList<>();
    private Digraph graph;

    /** Registers a name (if new) and returns its index. */
    public int addVertex(String name) {
        Integer idx = st.get(name);
        if (idx == null) {
            idx = keys.size();
            st.put(name, idx);
            keys.add(name);
        }
        return idx;
    }

    /** Records the edge from -> to (graph is built lazily because V is not known up front). */
    public void addEdge(String from, String to) {
        pendingEdges.add(new int[]{addVertex(from), addVertex(to)});
        graph = null; // invalidate
    }

    public boolean contains(String name) { return st.containsKey(name); }
    public int index(String name) { return st.get(name); }
    public String name(int v) { return keys.get(v); }

    /** The underlying integer Digraph. */
    public Digraph digraph() {
        if (graph == null) {
            graph = new Digraph(keys.size());
            for (int[] e : pendingEdges) graph.addEdge(e[0], e[1]);
        }
        return graph;
    }
}
