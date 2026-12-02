package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SymbolDigraph {
    private final Map<String, Integer> st = new HashMap<>();
    private final List<String> keys = new ArrayList<>();
    private final List<int[]> pendingEdges = new ArrayList<>();
    private Digraph graph;

    public int addVertex(String name) {
        Integer idx = st.get(name);
        if (idx == null) {
            idx = keys.size();
            st.put(name, idx);
            keys.add(name);
        }
        return idx;
    }

    public void addEdge(String from, String to) {
        pendingEdges.add(new int[]{addVertex(from), addVertex(to)});
        graph = null;
    }

    public boolean contains(String name) { return st.containsKey(name); }
    public int index(String name) { return st.get(name); }
    public String name(int v) { return keys.get(v); }

    public Digraph digraph() {
        if (graph == null) {
            graph = new Digraph(keys.size());
            for (int[] e : pendingEdges) graph.addEdge(e[0], e[1]);
        }
        return graph;
    }
}
