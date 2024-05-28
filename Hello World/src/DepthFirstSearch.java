import java.util.*;

public class DepthFirstSearch {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int t = scanner.nextInt();
    scanner.nextLine(); // consume the newline character

    for (int i = 0; i < t; i++) {
      int n = scanner.nextInt();
      scanner.nextLine(); // consume the newline character

      Map<String, List<String>> graph = new LinkedHashMap<>();
      List<String> nodes = new ArrayList<>();

      for (int j = 0; j < n; j++) {
        String line = scanner.nextLine();
        String[] parts = line.split(" ");
        String node = parts[0];
        graph.putIfAbsent(node, new ArrayList<>());
        nodes.add(node);

        for (int k = 1; k < parts.length; k++) {
          graph.get(node).add(parts[k]);
          graph.putIfAbsent(parts[k], new ArrayList<>());
          graph.get(parts[k]).add(node);
        }
      }

      List<String> result = new ArrayList<>();
      Set<String> visited = new HashSet<>();

      for (String node : nodes) {
        if (!visited.contains(node)) {
          dfs(graph, node, nodes, visited, result);
        }
      }

      System.out.println(String.join(" ", result));
    }

    scanner.close();
  }

  private static void dfs(Map<String, List<String>> graph, String start, List<String> nodes, Set<String> visited, List<String> result) {
    Stack<String> stack = new Stack<>();
    stack.push(start);

    while (!stack.isEmpty()) {
      String node = stack.pop();

      if (!visited.contains(node)) {
        visited.add(node);
        result.add(node);

        List<String> neighbors = graph.get(node);
        if (neighbors != null) {
          // Sort neighbors based on the order they appear in the original input
          neighbors.sort(Comparator.comparingInt(nodes::indexOf));
          for (int i = neighbors.size() - 1; i >= 0; i--) {
            if (!visited.contains(neighbors.get(i))) {
              stack.push(neighbors.get(i));
            }
          }
        }
      }
    }
  }
}
