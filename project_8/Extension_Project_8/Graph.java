import java.io.*;
import java.util.*;

public class Graph {
    private List<Vertex> vertices;
    private List<Edge> edges;

    public Graph() {
        this.vertices = new ArrayList<>();
        this.edges = new ArrayList<>();
    }

    public Graph(String filename) {
        this();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String verticesLine = br.readLine(); // "n_vertices: 4"
            int numVertices = Integer.parseInt(verticesLine.split(": ")[1]); // Parse the number of vertices
            for (int i = 0; i < numVertices; i++) {
                addVertex();
            }
            br.readLine(); // Skip "start_vertex,end_vertex" header
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int start = Integer.parseInt(parts[0]);
                int end = Integer.parseInt(parts[1]);
                addEdge(vertices.get(start), vertices.get(end), 1.0);
            }
        } catch (IOException e) {
            System.out.println("Error reading graph file: " + e.getMessage());
        }
    }

    public Graph(int n, double probability) {
        this();
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            addVertex();
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (rand.nextDouble() < probability) {
                    addEdge(vertices.get(i), vertices.get(j), 1.0);
                }
            }
        }
    }

    public int size() {
        return vertices.size();
    }

    public Iterable<Vertex> getVertices() {
        return vertices;
    }

    public Iterable<Edge> getEdges() {
        return edges;
    }

    public Vertex addVertex() {
        Vertex vertex = new Vertex();
        vertices.add(vertex);
        return vertex;
    }

    public Edge addEdge(Vertex u, Vertex v, double distance) {
        Edge edge = new Edge(u, v, distance);
        u.addEdge(edge);
        v.addEdge(edge);
        edges.add(edge);
        return edge;
    }

    public Edge getEdge(Vertex u, Vertex v) {
        return u.getEdgeTo(v);
    }

    /**
     * Returns the vertex at the specified index.
     * 
     * @param index the index of the vertex
     * @return the vertex at the specified index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public Vertex getVertex(int index) {
        if (index < 0 || index >= vertices.size()) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }
        return vertices.get(index);
    }

    public boolean remove(Vertex vertex) {
        if (vertices.remove(vertex)) {
            List<Edge> toRemove = new ArrayList<>();
            for (Edge edge : edges) {
                if (edge.other(vertex) != null) {
                    toRemove.add(edge);
                }
            }
            edges.removeAll(toRemove);
            return true;
        }
        return false;
    }

    public boolean remove(Edge edge) {
        if (edges.remove(edge)) {
            edge.vertices()[0].removeEdge(edge);
            edge.vertices()[1].removeEdge(edge);
            return true;
        }
        return false;
    }
}
