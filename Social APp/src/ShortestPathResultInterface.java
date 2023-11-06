import org.w3c.dom.NodeList;

import java.util.List;

public interface ShortestPathResultInterface<NodeType, EdgeType extends Number> extends GraphADT{
  /**
   * Retrieves the shortest path as a list of intermediary nodes (friends).
   * @return a list representing the shortest path.
   */
  List<NodeType> getPath();

  /**
   * Retrieves the number of intermediary nodes (friends) that connect the two endpoints of the path.
   * @return the number of intermediary friends.
   */
  int getIntermediaryCount();
}
