package io;

import graph.SymbolDigraph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Reads the input file and builds the course graph.
 *
 * Line format:   COURSE: PREREQ1, PREREQ2, ...
 * A course with no prerequisites is written as   COURSE:
 * Blank lines and lines starting with # are ignored.
 * Every prerequisite P of course C becomes the directed edge P -> C.
 */
public class CourseFileReader {

    public SymbolDigraph read(Path file) throws IOException {
        SymbolDigraph sg = new SymbolDigraph();
        List<String> lines = Files.readAllLines(file);
        int lineNo = 0;
        for (String raw : lines) {
            lineNo++;
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            int colon = line.indexOf(':');
            if (colon < 0)
                throw new IllegalArgumentException("Line " + lineNo + ": missing ':' in \"" + line + "\"");

            String course = line.substring(0, colon).trim();
            if (course.isEmpty())
                throw new IllegalArgumentException("Line " + lineNo + ": empty course name");
            sg.addVertex(course); // make sure courses without prerequisites exist

            String rest = line.substring(colon + 1).trim();
            if (rest.isEmpty()) continue;
            for (String prereq : rest.split(",")) {
                prereq = prereq.trim();
                if (!prereq.isEmpty()) sg.addEdge(prereq, course);
            }
        }
        return sg;
    }
}
