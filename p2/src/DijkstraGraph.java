// --== CS400 Fall 2023 File Header Information ==--
// Name: Yajat Narayan
// Email: yjnarayan@wisc.edu
// Group: G32
// TA: Connor Bailey
// Lecturer: Florian
// Notes to Grader: N/A

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * This class extends the BaseGraph data structure with additional methods for computing the total
 * cost and list of node data along the shortest path connecting a provided starting to ending
 * nodes. This class makes use of Dijkstra's shortest path algorithm.
 */
public class DijkstraGraph<NodeType, EdgeType extends Number> extends BaseGraph<NodeType, EdgeType>
    implements GraphADT<NodeType, EdgeType> {

  /**
   * While searching for the shortest path between two nodes, a SearchNode contains data about one
   * specific path between the start node and another node in the graph. The final node in this path
   * is stored in its node field. The total cost of this path is stored in its cost field. And the
   * predecessor SearchNode within this path is referened by the predecessor field (this field is
   * null within the SearchNode containing the starting node in its node field).
   *
   * SearchNodes are Comparable and are sorted by cost so that the lowest cost SearchNode has the
   * highest priority within a java.util.PriorityQueue.
   */
  protected class SearchNode implements Comparable<SearchNode> {
    public Node node;
    public double cost;
    public SearchNode predecessor;

    public SearchNode(Node node, double cost, SearchNode predecessor) {
      this.node = node;
      this.cost = cost;
      this.predecessor = predecessor;
    }

    public int compareTo(SearchNode other) {
      if (cost > other.cost)
        return +1;
      if (cost < other.cost)
        return -1;
      return 0;
    }
  }

  /**
   * Constructor that sets the map that the graph uses.
   *
   * @param map the map that the graph uses to map a data object to the node object it is stored in
   */
  public DijkstraGraph(MapADT<NodeType, Node> map) {
    super(map);
  }

  /**
   * This helper method creates a network of SearchNodes while computing the shortest path between
   * the provided start and end locations. The SearchNode that is returned by this method is
   * represents the end of the shortest path that is found: it's cost is the cost of that shortest
   * path, and the nodes linked together through predecessor references represent all of the nodes
   * along that shortest path (ordered from end to start).
   *
   * @param start the data item in the starting node for the path
   * @param end   the data item in the destination node for the path
   * @return SearchNode for the final end node within the shortest path
   * @throws NoSuchElementException when no path from start to end is found or when either start or
   *                                end data do not correspond to a graph node
   */
  protected SearchNode computeShortestPath(NodeType start, NodeType end) {
    if (!containsNode(start) || !containsNode(end)) {
      throw new NoSuchElementException("Start/end node not found");
    }

    MapADT<NodeType, SearchNode> visited = new PlaceholderMap<>();
    PriorityQueue<SearchNode> queue = new PriorityQueue<>();

    SearchNode startNode = new SearchNode(nodes.get(start), 0, null);
    queue.add(startNode);

    while (!queue.isEmpty()) {
      SearchNode currentNode = queue.poll();
      NodeType currentData = currentNode.node.data;

      if (visited.containsKey(currentData)) {
        continue;
      }

      visited.put(currentData, currentNode);

      if (currentData.equals(end)) {
        return currentNode;
      }

      for (Edge edge : currentNode.node.edgesLeaving) {
        NodeType successorData = edge.successor.data;
        double pathCost = currentNode.cost + edge.data.doubleValue();

        if (!visited.containsKey(successorData)) {
          queue.add(new SearchNode(edge.successor, pathCost, currentNode));
        }
      }
    }

    throw new NoSuchElementException("Path from start to end does not exist");
  }

  /**
   * Returns the list of data values from nodes along the shortest path from the node with the
   * provided start value through the node with the provided end value. This list of data values
   * starts with the start value, ends with the end value, and contains intermediary values in the
   * order they are encountered while traversing this shorteset path. This method uses Dijkstra's
   * shortest path algorithm to find this solution.
   *
   * @param start the data item in the starting node for the path
   * @param end   the data item in the destination node for the path
   * @return list of data item from node along this shortest path
   */
  public List<NodeType> shortestPathData(NodeType start, NodeType end) {
    SearchNode endNode = computeShortestPath(start, end);
    List<NodeType> path = new LinkedList<>();

    for (SearchNode node = endNode; node != null; node = node.predecessor) {
      path.add(0, node.node.data); // Add at the beginning to reverse the list
    }

    return path;
  }

  /**
   * Returns the cost of the path (sum over edge weights) of the shortest path freom the node
   * containing the start data to the node containing the end data. This method uses Dijkstra's
   * shortest path algorithm to find this solution.
   *
   * @param start the data item in the starting node for the path
   * @param end   the data item in the destination node for the path
   * @return the cost of the shortest path between these nodes
   */
  public double shortestPathCost(NodeType start, NodeType end) {
    return computeShortestPath(start, end).cost;
  }

  // Test using a traced example from A to D
  @Test
  public void testTracedExample() {
    DijkstraGraph<String, Double> graph = new DijkstraGraph<>(new PlaceholderMap<>());
    // Add nodes and edges
    graph.insertNode("A");
    graph.insertNode("B");
    graph.insertNode("C");
    graph.insertNode("D");
    graph.insertNode("E");
    graph.insertEdge("A", "B", 4.0);
    graph.insertEdge("A", "C", 2.0);
    graph.insertEdge("B", "C", 5.0);
    graph.insertEdge("B", "D", 10.0);
    graph.insertEdge("C", "D", 3.0);
    graph.insertEdge("D", "E", 1.0);
    graph.insertEdge("C", "E", 4.0);

    // Test shortest path from A to D
    assertEquals(Arrays.asList("A", "C", "D"), graph.shortestPathData("A", "D"));
    assertEquals(5.0, graph.shortestPathCost("A", "D"));
  }

  // Test with different start and end nodes from A to E
  // Test with different start and end nodes from A to E
  @Test
  public void testDifferentStartEndNodes() {
    DijkstraGraph<String, Double> graph = new DijkstraGraph<>(new PlaceholderMap<>());
    // Same setup as before
    graph.insertNode("A");
    graph.insertNode("B");
    graph.insertNode("C");
    graph.insertNode("D");
    graph.insertNode("E");
    graph.insertEdge("A", "B", 4.0);
    graph.insertEdge("A", "C", 2.0);
    graph.insertEdge("B", "C", 5.0);
    graph.insertEdge("B", "D", 10.0);
    graph.insertEdge("C", "D", 3.0);
    graph.insertEdge("D", "E", 1.0);
    graph.insertEdge("C", "E", 4.0);

    // Test shortest path from A to E
    assertEquals(Arrays.asList("A", "C", "E"), graph.shortestPathData("A", "E"));
    assertEquals(6.0, graph.shortestPathCost("A", "E"));
  }

  // Test for unconnected nodes from A to F
  @Test
  public void testUnconnectedNodes() {
    DijkstraGraph<String, Integer> graph = new DijkstraGraph<>(new PlaceholderMap<>());
    // Same setup as before with an isolated node F
    graph.insertNode("A");
    graph.insertNode("B");
    graph.insertNode("C");
    graph.insertNode("D");
    graph.insertNode("E");
    graph.insertNode("F");
    graph.insertEdge("A", "B", 4);
    graph.insertEdge("A", "C", 2);
    graph.insertEdge("B", "C", 5);
    graph.insertEdge("B", "D", 10);
    graph.insertEdge("C", "D", 3);
    graph.insertEdge("D", "E", 1);
    graph.insertEdge("C", "E", 4);

    // Check for no path or exception
    assertThrows(NoSuchElementException.class, () -> {
      graph.shortestPathData("A", "F");
    });
  }
}
