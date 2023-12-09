import java.util.List;

/**
 * This interface represents the shortest path between two participants using the Social Track app.
 * It stores the results of the getClosestConnection() method from the backend and contains two
 * getter methods to return the stored path and the number of friends in the path.
 *
 * @author Mars Mittelstadt
 */
public interface ShortestPathInterface {

  // CONSTRUCTOR HERE
  // parameter type dependent on ArrayList<String>/String
  // public SocialTrack(T shortestPath);
  // initializes int numIntermediaryFriends by calling
  // countFriendsInPath(shortestPath)

  /**
   * This getter method returns the path between two participants as a list of intermediary friends
   *
   * @return the list of intermediary friends
   */
  public List<String> getPath();

  /**
   * This getter method returns the number of intermediary friends between two participants
   *
   * @return the number of intermediary friends
   */
  public int getNumIntermediaryFriends();

  /**
   * Helper for the constructor that counts the number of friends in the shortest path
   *
   * @param the shortest path
   * @return the number of friends in the path
   */
  public int countFriendsInPath(List<String> path);
}
