package ESINF.Tree2;

import ESINF.Graph.Edge;
import ESINF.Graph.Graph;

import java.util.*;
import java.util.function.Predicate;

public class PertCpmGraph<V, E> implements Graph<V, E> {
    final Map<V, ArrayList<Edge<V, E>>> adjacencyList;


    public PertCpmGraph() {
        this.adjacencyList = new HashMap<>();
    }

    @Override
    public boolean isDirected() {
        return true;
    }

    @Override
    public int numVertices() {
        return adjacencyList.size();
    }

    @Override
    public ArrayList<V> vertices() {
        return new ArrayList<>(adjacencyList.keySet());
    }

    @Override
    public boolean validVertex(V vert) {
        return adjacencyList.containsKey(vert);
    }

    public List<V> getGraphElements() {
        List<V> elements = new ArrayList<>();
        for (V nd : adjacencyList.keySet()) {
            elements.add(nd);
        }
        return elements;
    }

    @Override
    public int key(V vert) {
        return new ArrayList<>(adjacencyList.keySet()).indexOf(vert);
    }

    @Override
    public V vertex(int key) {
        return new ArrayList<>(adjacencyList.keySet()).get(key);
    }

    @Override
    public V vertex(Predicate<V> p) {
        return adjacencyList.keySet().stream().filter(p).findFirst().orElse(null);
    }

    @Override
    public Collection<V> adjVertices(V vert) {
        if (!validVertex(vert)) return new ArrayList<>();
        ArrayList<V> adjVertices = new ArrayList<>();
        for (Edge<V, E> edge : adjacencyList.get(vert)) {
            adjVertices.add(edge.getVDest());
        }
        return adjVertices;
    }

    @Override
    public int numEdges() {
        return adjacencyList.values().stream().mapToInt(ArrayList::size).sum();
    }

    @Override
    public Collection<Edge<V, E>> edges() {
        ArrayList<Edge<V, E>> edges = new ArrayList<>();
        for (ArrayList<Edge<V, E>> edgeList : adjacencyList.values()) {
            edges.addAll(edgeList);
        }
        return edges;
    }

    @Override
    public Edge<V, E> edge(V vOrig, V vDest) {
        if (!validVertex(vOrig)) return null;
        for (Edge<V, E> edge : adjacencyList.get(vOrig)) {
            if (edge.getVDest().equals(vDest)) {
                return edge;
            }
        }
        return null;
    }

    @Override
    public Edge<V, E> edge(int vOrigKey, int vDestKey) {
        V vOrig = vertex(vOrigKey);
        V vDest = vertex(vDestKey);
        return edge(vOrig, vDest);
    }

    @Override
    public int outDegree(V vert) {
        if (!validVertex(vert)) return 0;
        return adjacencyList.get(vert).size();
    }

    @Override
    public int inDegree(V vert) {
        int inDegree = 0;
        for (V v : adjacencyList.keySet()) {
            for (Edge<V, E> edge : adjacencyList.get(v)) {
                if (edge.getVDest().equals(vert)) {
                    inDegree++;
                }
            }
        }
        return inDegree;
    }

    @Override
    public Collection<Edge<V, E>> outgoingEdges(V vert) {
        if (!validVertex(vert)) return new ArrayList<>();
        return new ArrayList<>(adjacencyList.get(vert));
    }

    @Override
    public Collection<Edge<V, E>> incomingEdges(V vert) {
        ArrayList<Edge<V, E>> incomingEdges = new ArrayList<>();
        for (V v : adjacencyList.keySet()) {
            for (Edge<V, E> edge : adjacencyList.get(v)) {
                if (edge.getVDest().equals(vert)) {
                    incomingEdges.add(edge);
                }
            }
        }
        return incomingEdges;
    }

    @Override
    public boolean addVertex(V vert) {
        if (validVertex(vert)) return false;
        adjacencyList.put(vert, new ArrayList<>());
        return true;
    }

    @Override
    public boolean addEdge(V vOrig, V vDest, E weight) {
        if (!validVertex(vOrig))
            addVertex(vOrig);
        if (!validVertex(vDest))
            addVertex(vDest);

        Edge<V, E> edge = new Edge<>(vOrig, vDest, weight);
        if (adjacencyList.get(vOrig).contains(edge)) return false;
        adjacencyList.get(vOrig).add(edge);

        return true;
    }

    @Override
    public boolean removeVertex(V vert) {
        if (!validVertex(vert)) return false;
        adjacencyList.remove(vert);
        for (V v : adjacencyList.keySet()) {
            adjacencyList.get(v).removeIf(edge -> edge.getVDest().equals(vert));
        }
        return true;
    }

    @Override
    public boolean removeEdge(V vOrig, V vDest) {
        if (!validVertex(vOrig) || !validVertex(vDest)) return false;
        boolean removed = adjacencyList.get(vOrig).removeIf(edge -> edge.getVDest().equals(vDest));

        return removed;
    }

    @Override
    public Graph<V, E> clone() {
        PertCpmGraph<V, E> clone = new PertCpmGraph<>();
        copy(this, clone);
        return clone;
    }

    private void copy(PertCpmGraph<V, E> source, PertCpmGraph<V, E> target) {
        for (V vertex : source.vertices()) {
            target.addVertex(vertex);
        }
        for (Edge<V, E> edge : source.edges()) {
            target.addEdge(edge.getVOrig(), edge.getVDest(), edge.getWeight());
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (V v : adjacencyList.keySet()) {
            sb.append(v).append(" -> ");
            for (Edge<V, E> edge : adjacencyList.get(v)) {
                sb.append(edge.getVDest()).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}