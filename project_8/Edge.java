
/*
 * Author: Simon Lartey
 * Date: 12/19/2024
 * Project: Project 7
 * Description: This class represents an Edge in an undirected graph. An edge connects 
 *              two distinct vertices (u and v) with an associated distance (or weight). 
 *              It ensures no self-loops or null vertices, and provides methods for retrieving 
 *              the distance, accessing both vertices, and determining the other vertex given one.
 * 
 * How to run: N/A
 */


import java.util.Objects;

public class Edge {

    // Fields
    private final Vertex u; // One endpoint of the edge
    private final Vertex v;  // The other endpoint of the edge
    private final double distance;  // The weight or distance of the edge


    /**
     * Constructor to create an edge between two distinct vertices with a specified distance.
     * 
     * @param u        the first endpoint of the edge
     * @param v        the second endpoint of the edge
     * @param distance the distance (or weight) of the edge
     * @throws IllegalArgumentException if u or v is null or if u equals v
     */
    public Edge(Vertex u, Vertex v, double distance) {
        if (u == null || v == null) {
            throw new IllegalArgumentException("Vertices cannot be null.");
        }
        if (u.equals(v)) {
            throw new IllegalArgumentException("Self-loops are not allowed (u and v must be distinct).");
        }
        this.u = u;
        this.v = v;
        this.distance = distance;
    }


     /**
     * Gets the distance (or weight) of this edge.
     * 
     * @return the distance of the edge
     */
    public double distance() {
        return distance;
    }


    /**
     * Given one vertex of the edge, returns the other vertex. If the input vertex is not
     * part of this edge, null is returned.
     * 
     * @param vertex one endpoint of the edge
     * @return the other endpoint of the edge, or null if the vertex is not part of the edge
     */
    public Vertex other(Vertex vertex) {
        if (vertex.equals(u)) return v;
        if (vertex.equals(v)) return u;
        return null; // Vertex not part of the edge
    }



     /**
     * Retrieves both vertices of this edge.
     * 
     * @return an array containing the two endpoints of the edge
     */
    public Vertex[] vertices() {
        return new Vertex[]{u, v};
    }


    /**
     * Determines if this edge is equal to another object. Two edges are considered equal
     * if they connect the same pair of vertices, regardless of order.
     * 
     * @param o the object to compare with this edge
     * @return true if the edges are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Edge edge = (Edge) o;
        // Undirected edge: {u, v} is considered equal to {v, u}
        return (Objects.equals(u, edge.u) && Objects.equals(v, edge.v)) ||
               (Objects.equals(u, edge.v) && Objects.equals(v, edge.u));
    }


    /**
     * Generates a hash code for this edge. The hash code is calculated in an
     * order-independent manner to ensure equal edges have the same hash code.
     * 
     * @return the hash code of the edge
     */
    @Override
    public int hashCode() {
        // Hash both vertices in an order-independent way
        return Objects.hash(u) + Objects.hash(v);
    }


    /**
     * Provides a string representation of this edge, including its vertices and distance.
     * 
     * @return a string representation of the edge
     */
    @Override
    public String toString() {
        return "Edge{" +
               "u=" + u +
               ", v=" + v +
               ", distance=" + distance +
               '}';
    }
}
