import java.io.File;
import java.nio.file.NoSuchFileException;
import java.util.*;

public interface IndividualBackendInterface<NodeType, EdgeType extends Number> extends GraphADT {

  //    /**
  //     * Constructor to initialize the backend with a GraphADT instance.
  //     *
  //     * @param graph The graph data structure to be used by the backend.
  //     */
  //    public BackendInterface(GraphADT<NodeType, EdgeType> graph);

  /**
   * Reads data from a DOT file and initializes the graph data structure.
   *
   * @param filePath The path to the DOT file containing the social network data.
   * @throws NoSuchFileException if the given file doesn't exist
   */
  public boolean readData(File filePath) throws NoSuchFileException;

  /**
   * Finds the closest connection (the shortest path of friends) between two participants in the
   * social network.
   *
   * @param user1 The ID of the first participant.
   * @param user2 The ID of the second participant.
   * @return A list of intermediary friends representing the shortest path between the two
   * participants.
   * @throws NoSuchElementException if either user1 or user2 are not found within the graph
   */
  public List<String> getClosestConnection(String user1, String user2)
      throws NoSuchElementException;

  /**
   * Retrieves statistics about the dataset, including the number of nodes (participants), the
   * number of edges (friendships), and the average number of friends.
   *
   * @return A string containing dataset statistics.
   */
  public String getStatistics();
}

