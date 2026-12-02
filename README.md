# SDT 202 – Homework 12: Topological Sort of Course Prerequisites

Author: Illia Slipchenko

Java implementation of topological sorting on a directed graph (based on the Sedgewick & Wayne textbook code).
Course prerequisites are read from an input file, a digraph is built (edge `prerequisite -> course`),
and a valid course order is written to an output file. A prerequisite cycle is detected and reported.

## Packages
- `graph` – `Digraph`, `SymbolDigraph`
- `algorithms` – `DirectedCycle`, `DepthFirstOrder`, `Topological`
- `io` – `CourseFileReader`, `CourseFileWriter`
- `app` – `Main`

## Input format (`data/courses.txt`)
`COURSE: PREREQ1, PREREQ2` – one course per line; `#` starts a comment.

## Run
```bash
javac -d bin $(find src -name '*.java')
java -cp bin app.Main [inputFile] [outputFile]   # defaults: data/courses.txt out/sequence.txt
```
