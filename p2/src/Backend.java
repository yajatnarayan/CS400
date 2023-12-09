import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.stream.Stream;

/**
 * The Backend class implements the IndividualBackendInterface. It manages a graph representing
 * nodes and edges, providing various methods to manipulate and retrieve information from the
 * graph.
 */

public class Backend implements IndividualBackendInterface {

  private DijkstraGraph<String, Double> graph;

  /**
   * Constructor for Backend. Initializes a new graph.
   */
  public Backend() {
    this.graph = new DijkstraGraph<>(new PlaceholderMap<>());
  }

  /**
   * Inserts a new node into the graph.
   *
   * @param data The data of the node to be inserted.
   * @return true if the node was successfully inserted, false otherwise.
   */
  @Override
  public boolean insertNode(Object data) {
    return graph.insertNode((String) data);
  }

  /**
   * Removes a node from the graph.
   *
   * @param data The data of the node to be removed.
   * @return true if the node was successfully removed, false otherwise.
   */
  @Override
  public boolean removeNode(Object data) {
    return graph.removeNode((String) data);
  }

  /**
   * Checks if a node is present in the graph.
   *
   * @param data The data of the node to check.
   * @return true if the node is present, false otherwise.
   */
  @Override
  public boolean containsNode(Object data) {
    return graph.containsNode((String) data);
  }


  /**
   * Retrieves the count of nodes in the graph.
   *
   * @return The number of nodes in the graph.
   */
  @Override
  public int getNodeCount() {
    return graph.getNodeCount();
  }

  /**
   * Inserts an edge between two nodes in the graph.
   *
   * @param pred   The predecessor node.
   * @param succ   The successor node.
   * @param weight The weight of the edge.
   * @return true if the edge was successfully inserted, false otherwise.
   */
  @Override
  public boolean insertEdge(Object pred, Object succ, Number weight) {
    return graph.insertEdge((String) pred, (String) succ, (Double) weight);
  }

  /**
   * Removes an edge between two nodes in the graph.
   *
   * @param pred The predecessor node.
   * @param succ The successor node.
   * @return true if the edge was successfully removed, false otherwise.
   */
  @Override
  public boolean removeEdge(Object pred, Object succ) {
    return graph.removeEdge((String) pred, (String) succ);
  }

  /**
   * Checks if an edge exists between two nodes in the graph.
   *
   * @param pred The predecessor node.
   * @param succ The successor node.
   * @return true if the edge exists, false otherwise.
   */
  @Override
  public boolean containsEdge(Object pred, Object succ) {
    return graph.containsEdge((String) pred, (String) succ);
  }

  /**
   * Retrieves the weight of an edge between two nodes.
   *
   * @param pred The predecessor node.
   * @param succ The successor node.
   * @return The weight of the edge, or null if the edge does not exist.
   * @throws NoSuchElementException if no such edge exists.
   */
  @Override
  public Number getEdge(Object pred, Object succ) {
    try {
      return graph.getEdge((String) pred, (String) succ);
    } catch (NoSuchElementException e) {
      return null;
    }
  }

  /**
   * Retrieves the count of edges in the graph.
   *
   * @return The number of edges in the graph.
   */
  @Override
  public int getEdgeCount() {
    return graph.getEdgeCount();
  }

  /**
   * Calculates the shortest path between two nodes in the graph.
   *
   * @param start The starting node.
   * @param end   The ending node.
   * @return A list representing the shortest path.
   */
  @Override
  public List shortestPathData(Object start, Object end) {
    return graph.shortestPathData((String) start, (String) end);
  }

  /**
   * Calculates the cost of the shortest path between two nodes in the graph.
   *
   * @param start The starting node.
   * @param end   The ending node.
   * @return The cost of the shortest path.
   */
  @Override
  public double shortestPathCost(Object start, Object end) {
    return graph.shortestPathCost((String) start, (String) end);
  }

  /**
   * Reads and loads data from a file into the graph.
   *
   * @param filePath The file path of the data file.
   * @return true if the data was successfully read, false otherwise.
   * @throws NoSuchFileException if the file does not exist.
   */
  @Override
  public boolean readData(File filePath) throws NoSuchFileException {
    if (!filePath.exists()) {
      throw new NoSuchFileException(filePath.getAbsolutePath());
    }

    try (Stream<String> lines = Files.lines(filePath.toPath())) {
      lines.forEach(line -> {
        if (line.contains("--")) { // Assumes edge representation is "node1 -- node2;"
          String[] parts = line.split("--");
          String node1 = parts[0].trim().replace("\"", ""); // Remove extra spaces and quotes
          String node2 = parts[1].trim().replace("\"", "").replace(";", "");

          insertNode(node1); // Add nodes to the graph
          insertNode(node2);
          insertEdge(node1, node2, 1.0); // Assuming a default weight of 1.0 for each edge
        }
      });
      return true;
    } catch (IOException e) {
      e.printStackTrace();
      return false;
    }
  }

  /**
   * Retrieves the closest connection between two users in the graph.
   *
   * @param user1 The first user.
   * @param user2 The second user.
   * @return A list representing the path of the closest connection.
   * @throws NoSuchElementException if no path is found.
   */
  @Override
  public List<String> getClosestConnection(String user1, String user2)
      throws NoSuchElementException {
    List<String> path = shortestPathData(user1, user2);
    if (path == null || path.isEmpty()) {
      throw new NoSuchElementException("No path found between " + user1 + " and " + user2);
    }
    // Format the path into a string or return as needed
    return path;
  }

  /**
   * Generates and returns statistics about the graph.
   *
   * @return A string containing various statistics about the graph.
   */
  @Override
  public String getStatistics() {
    int nodeCount = getNodeCount();
    int connections = getEdgeCount();
    double averageFriends = nodeCount > 0 ? (double) connections / nodeCount : 0.0;

    // Additional statistics can be calculated here

    return "Nodes: " + nodeCount + ", Edges: " + connections + ", Average Friends: " + averageFriends;
  }
}
