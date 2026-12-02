package io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Writes the result (one course per line) to the output file. */
public class CourseFileWriter {

    public void write(Path file, List<String> lines) throws IOException {
        if (file.getParent() != null) Files.createDirectories(file.getParent());
        Files.write(file, lines);
    }
}
