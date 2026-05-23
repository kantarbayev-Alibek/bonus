import java.util.ArrayList;
public class Graph {
    private ArrayList<ArrayList<Edge>> graph;
    private int vertices;
    public Graph(int vertices) {
        this.vertices = vertices;
        graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
    }
    public void addEdge(int from, int to, int weight) {
        graph.get(from).add(new Edge(to, weight));
        graph.get(to).add(new Edge(from, weight));
    }
    public void dijkstra(int start) {
        int[] dist = new int[vertices];
        boolean[] used = new boolean[vertices];
        for (int i = 0; i < vertices; i++) {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[start] = 0;
        for (int i = 0; i < vertices - 1; i++) {
            int v = -1;
            for (int j = 0; j < vertices; j++) {
                if (!used[j] && (v == -1 || dist[j] < dist[v])) {
                    v = j;
                }
            }
            used[v] = true;
            for (Edge e : graph.get(v)) {
                int to = e.to;
                int weight = e.weight;
                if (dist[v] + weight < dist[to]) {
                    dist[to] = dist[v] + weight;
                }
            }
        }
        System.out.println("Shortest paths from vertex " + start + ":");
        for (int i = 0; i < vertices; i++) {
            System.out.println(start + " -> " + i + " = " + dist[i]);
        }
    }
}