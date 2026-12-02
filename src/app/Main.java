package app;

import algorithms.DirectedCycle;
import algorithms.Topological;
import graph.Digraph;
import graph.SymbolDigraph;
import io.CourseFileReader;
import io.CourseFileWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Usage: java app.Main [inputFile] [outputFile]
 * Reads course prerequisites, topologically sorts them, writes a valid course sequence.
 */
public class Main {
    public static void main(String[] args) {
        Path in = Paths.get(args.length > 0 ? args[0] : "data/courses.txt");
        Path out = Paths.get(args.length > 1 ? args[1] : "out/sequence.txt");

        try {
            SymbolDigraph sg = new CourseFileReader().read(in);
            Digraph G = sg.digraph();

            List<String> result = new ArrayList<>();
            Topological topo = new Topological(G);

            if (topo.isDAG()) {
                int semesterStep = 1;
                for (int v : topo.order()) result.add(semesterStep++ + ". " + sg.name(v));
            } else {
                // Impossible to order: report the offending cycle.
                StringBuilder sb = new StringBuilder("ERROR: prerequisite cycle found: ");
                Iterable<Integer> cycle = new DirectedCycle(G).cycle();
                String sep = "";
                for (int v : cycle) { sb.append(sep).append(sg.name(v)); sep = " -> "; }
                result.add(sb.toString());
            }

            new CourseFileWriter().write(out, result);
            result.forEach(System.out::println);
            System.out.println("(written to " + out + ")");
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Failed: " + e.getMessage());
            System.exit(1);
        }
    }
}
