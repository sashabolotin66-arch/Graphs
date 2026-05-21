import java.util.*;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> vertices = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T v) {
        if (hasVertex(v))
            return;

        vertices.put(v, new Vertex<>(v));
    }

    public void addEdge(T source, T dest, double weight) {
        if (!hasVertex(source))
            addVertex(source);

        if (!hasVertex(dest))
            addVertex(dest);

        if (hasEdge(source, dest)
                || source.equals(dest))
            return; // reject parallels & self-loops

        Vertex<T> srcVertex = vertices.get(source);
        Vertex<T> destVertex = vertices.get(dest);
        srcVertex.addAdjacentVertex(destVertex, weight);

        if (undirected)
            destVertex.addAdjacentVertex(srcVertex, weight);
    }

    public int getVerticesCount() {
        return vertices.size();
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> v : vertices.values()) {
            count += v.getAdjacentVertices().size();
        }

        if (undirected)
            count /= 2;

        return count;
    }

    public boolean hasVertex(T v) {
        return vertices.containsKey(v);
    }

    public boolean hasEdge(T source, T dest) {
        if (!hasVertex(source)) return false;
        Vertex<T> srcVertex = vertices.get(source);
        return srcVertex.getAdjacentVertices().containsKey(new Vertex<>(dest));
    }

    public List<T> adjacencyList(T v) {
        if (!hasVertex(v)) return null;

        Vertex<T> vertex = vertices.get(v);
        List<T> result = new LinkedList<>();
        for (Vertex<T> adj : vertex.getAdjacentVertices().keySet()) {
            result.add(adj.getData());
        }

        return result;
    }

    public double getWeight(T source, T target) {
        if (!hasVertex(source) || !hasVertex(target)) {
            throw new RuntimeException("Not found!");
        }
        Vertex<T> srcVertex = vertices.get(source);
        Vertex<T> targetVertex = new Vertex<>(target);
        Double weight = srcVertex.getAdjacentVertices().get(targetVertex);
        if (weight == null) {
            throw new RuntimeException("Not found!");
        }
        return weight;
    }
}
