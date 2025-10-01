
/*
 * Author: Simon Lartey
 * Date: 12/10/2024
 * Project: Project 7
 * Description: This class provides a testing suite for the Graph class, including:
 *              - Creating a graph from a file and verifying the number of vertices and edges.
 *              - Generating a random graph with a given number of vertices and a connection 
 *                probability, and comparing the actual edge count with the expected value.
 *              Each test outputs detailed results and validation of the graph's structure.
 * 
 * How to run:  java GraphTest
 */



import java.util.Collection;

public class GraphTest {
    public static void testGraphFromFile() {
        System.out.println("=== Test 1: Reading Graph from File ===");
        Graph graph = new Graph("graph1.txt");

        // Expected vertices and edges
        int expectedVertices = 4; // Adjusted for the given file
        int expectedEdges = 4;    // Adjusted for the given file

        // Output the details of the constructed graph
        System.out.println("Graph Details:");
        System.out.println("  - Number of Vertices: " + graph.size());
        System.out.println("  - Number of Edges: " + ((Collection<?>) graph.getEdges()).size());

        // Check if number of vertices matches
        if (graph.size() != expectedVertices) {
            System.out.println("Test 1 Failed: Incorrect number of vertices (Expected: " + expectedVertices + ", Found: " + graph.size() + ")");
        } else if (((Collection<?>) graph.getEdges()).size() != expectedEdges) {
            System.out.println("Test 1 Failed: Incorrect number of edges (Expected: " + expectedEdges + ", Found: " + ((Collection<?>) graph.getEdges()).size() + ")");
        } else {
            System.out.println("Test 1 Passed: Correct number of vertices and edges.");
        }
        System.out.println("========================================\n");
    }

    public static void testRandomGraph() {
        System.out.println("=== Test 2: Random Graph with Probability p ===");

        int n = 10; // Number of vertices
        double p = 0.5; // Probability
        Graph graph = new Graph(n, p);

        // Total possible edges
        int totalPossibleEdges = n * (n - 1) / 2;

        // Count actual edges
        int actualEdges = ((Collection<?>) graph.getEdges()).size();

        // Expected number of edges
        double expectedEdges = totalPossibleEdges * p;

        // Output the details of the constructed graph
        System.out.println("Graph Details:");
        System.out.println("  - Number of Vertices: " + graph.size());
        System.out.println("  - Total Possible Edges: " + totalPossibleEdges);
        System.out.println("  - Actual Number of Edges: " + actualEdges);
        System.out.println("  - Expected Number of Edges (p * Total Possible): " + expectedEdges);

        // Allow some tolerance for randomness
        double tolerance = 0.1 * totalPossibleEdges;

        if (Math.abs(actualEdges - expectedEdges) > tolerance) {
            System.out.println("Test 2 Failed: Edge count not within expected range.");
            System.out.println("  - Difference: " + Math.abs(actualEdges - expectedEdges));
            System.out.println("  - Tolerance: " + tolerance);
        } else {
            System.out.println("Test 2 Passed: Edge count within expected range.");
        }
        System.out.println("===========================================\n");
    }

    public static void main(String[] args) {
        System.out.println("Running Graph Tests...\n");
        testGraphFromFile();  // Test 1: File-based graph creation
        testRandomGraph();    // Test 2: Random graph with probability
        System.out.println("Graph Tests Completed.");
    }
}
