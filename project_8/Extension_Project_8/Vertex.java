/*
 * Author: Simon Lartey
 * Date: 12/19/2024
 * Project: Project 7
 * Description: This class represents a Vertex in an undirected graph. A Vertex serves as 
 *              a node in the graph and maintains a collection of edges that connect it to 
 *              other vertices. The class provides methods to add, remove, and retrieve 
 *              edges, as well as to access adjacent vertices.
 * 
 * How to run: N/A
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Vertex {

    // A set of edges connected to this vertex
    private Set<Edge> edges; // Using HashSet for better performance


    /**
     * Default constructor that initializes the vertex with no edges.
     */
    public Vertex() {
        this.edges = new HashSet<>();
    }


    /**
     * Retrieves the edge connecting this vertex to the specified vertex, if such an edge exists.
     *
     * @param vertex The vertex to which the connecting edge is sought.
     * @return The edge connecting this vertex to the specified vertex, or null if no such edge exists.
     */

    public Edge getEdgeTo(Vertex vertex) {
        for (Edge edge : edges) {
            if (edge.other(this).equals(vertex)) { // Check if the edge connects to the specified vertex
                return edge;
            }
        }
        return null;     // No edge exists between this vertex and the specified vertex
    }

     /**
     * Adds an edge to this vertex, ensuring it is valid and not already present.
     *
     * @param edge The edge to add to this vertex.
     * @throws IllegalArgumentException if the edge does not connect to this vertex.
     */
    public void addEdge(Edge edge) {
        if (edge == null || (!edge.other(this).equals(this) && !edge.other(edge.other(this)).equals(this))) {
            throw new IllegalArgumentException("Edge does not connect to this vertex");
        }
        edges.add(edge);      // Add the edge to the set of incident edges
    }


    /**
     * Removes a specified edge from this vertex's collection of edges.
     *
     * @param edge The edge to remove.
     * @return True if the edge was successfully removed, false if the edge was not found.
     */
    public boolean removeEdge(Edge edge) {
        return edges.remove(edge);    // Attempt to remove the edge and return the result
    }

    /**
     * Retrieves all vertices that are adjacent to this vertex, i.e., vertices connected by an edge.
     *
     * @return An iterable collection of vertices adjacent to this vertex.
     */
    public Iterable<Vertex> adjacentVertices() {
        List<Vertex> vertices = new ArrayList<>();
        for (Edge edge : edges) {
            vertices.add(edge.other(this));
        }
        return vertices;
    }

    /**
     * Returns all edges incident to this vertex.
     *
     * @return An iterable collection of incident edges.
     */
    public Iterable<Edge> incidentEdges() {
        return edges;
    }
}
