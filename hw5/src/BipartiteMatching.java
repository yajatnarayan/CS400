import java.util.*;

public class BipartiteMatching {

  static class Edge {
    int v, flow, capacity;
    int rev; // To store index of reverse edge in adjacency list

    public Edge(int v, int flow, int capacity, int rev) {
      this.v = v;
      this.flow = flow;
      this.capacity = capacity;
      this.rev = rev;
    }
  }

  static class Graph {
    private int V; // Number of vertices
    private List<Edge>[] adj; // Adjacency list

    public Graph(int V) {
      this.V = V;
      adj = new ArrayList[V];
      for (int i = 0; i < V; i++) {
        adj[i] = new ArrayList<>();
      }
    }

    public void addEdge(int u, int v, int capacity) {
      Edge forwardEdge = new Edge(v, 0, capacity, adj[v].size());
      Edge reverseEdge = new Edge(u, 0, 0, adj[u].size());
      adj[u].add(forwardEdge);
      adj[v].add(reverseEdge);
    }

    public boolean bfs(int source, int sink, int[] parent, Edge[] parentEdge) {
      boolean[] visited = new boolean[V];
      Queue<Integer> queue = new LinkedList<>();
      queue.add(source);
      visited[source] = true;
      parent[source] = -1;

      while (!queue.isEmpty()) {
        int u = queue.poll();

        for (Edge edge : adj[u]) {
          if (!visited[edge.v] && edge.flow < edge.capacity) {
            queue.add(edge.v);
            parent[edge.v] = u;
            parentEdge[edge.v] = edge;
            visited[edge.v] = true;
            if (edge.v == sink) {
              return true;
            }
          }
        }
      }
      return false;
    }

    public int fordFulkerson(int source, int sink) {
      int maxFlow = 0;
      int[] parent = new int[V];
      Edge[] parentEdge = new Edge[V];

      while (bfs(source, sink, parent, parentEdge)) {
        int pathFlow = Integer.MAX_VALUE;
        for (int v = sink; v != source; v = parent[v]) {
          pathFlow = Math.min(pathFlow, parentEdge[v].capacity - parentEdge[v].flow);
        }

        for (int v = sink; v != source; v = parent[v]) {
          Edge edge = parentEdge[v];
          edge.flow += pathFlow;
          adj[edge.v].get(edge.rev).flow -= pathFlow;
        }

        maxFlow += pathFlow;
      }

      return maxFlow;
    }
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int T = scanner.nextInt();

    for (int t = 0; t < T; t++) {
      int m = scanner.nextInt();
      int n = scanner.nextInt();
      int q = scanner.nextInt();

      int totalVertices = m + n + 2;
      int source = 0;
      int sink = totalVertices - 1;

      Graph g = new Graph(totalVertices);

      for (int i = 1; i <= m; i++) {
        g.addEdge(source, i, 1);
      }

      for (int i = 1; i <= n; i++) {
        g.addEdge(m + i, sink, 1);
      }

      for (int i = 0; i < q; i++) {
        int u = scanner.nextInt();
        int v = scanner.nextInt();
        g.addEdge(u, m + v, 1);
      }

      int maxFlow = g.fordFulkerson(source, sink);
      boolean isPerfectMatching = (maxFlow == m && maxFlow == n);
      System.out.println(maxFlow + (isPerfectMatching ? " Y" : " N"));
    }

    scanner.close();
  }
}
