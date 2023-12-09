import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.File;
import java.nio.file.NoSuchFileException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * The BackendDeveloperTests class contains unit tests for the Backend class. These tests cover
 * various functionalities including reading data, finding connections, and getting statistics from
 * the Backend.
 */
public class BackendDeveloperTests {

  private Backend backend;
  private FrontendInterface frontend; // Placeholder for the frontend interface

  /**
   * Sets up the testing environment before each test. Initializes the Backend and Frontend.
   */
  @BeforeEach
  public void setUp() {
    backend = new Backend();
    frontend = new Frontend(backend, new Scanner(System.in));
  }


  /**
   * Tests reading data from a valid file.
   *
   * @throws NoSuchFileException if the specified file does not exist.
   */
  @Test
  public void testReadData() throws NoSuchFileException {
    File sampleFile = new File("socialnetwork.dot");
    Assertions.assertTrue(backend.readData(sampleFile), "Reading valid file should return true");
  }

  /**
   * Tests the behavior of readData method when provided with a non-existent file.
   */
  @Test
  public void testReadDataWithNonExistentFile() {
    Assertions.assertThrows(NoSuchFileException.class,
        () -> backend.readData(new File("non_existent_file.dot")));
  }

  /**
   * Tests finding the closest connection between two users in the graph.
   */
  @Test
  public void testGetClosestConnection() {
    String user1 = "userA";
    String user2 = "userB";
    String user3 = "userC";
    String user4 = "userD";
    String user5 = "userE";
    String user6 = "userF";

    backend.insertNode(user1);
    backend.insertNode(user2);
    backend.insertNode(user3);
    backend.insertNode(user4);
    backend.insertNode(user5);
    backend.insertNode(user6);

    backend.insertEdge(user1, user2, 3.00);
    backend.insertEdge(user1, user3, 3.00);
    backend.insertEdge(user3, user4, 3.00);
    backend.insertEdge(user4, user2, 3.00);

    String expectedResult = "[userA, userB]";
    Assertions.assertEquals(expectedResult, backend.getClosestConnection(user1, user2).toString(),
        "Closest connection should match expected result");
  }

  /**
   * Tests the behavior of getClosestConnection method with unknown users.
   */
  @Test
  public void testGetClosestConnectionWithUnknownUser() {
    Assertions.assertThrows(NoSuchElementException.class,
        () -> backend.getClosestConnection("unknownUser1", "unknownUser2"));
  }

  /**
   * Tests the calculation and retrieval of graph statistics.
   */
  @Test
  public void testGetStatistics() {
    String user1 = "userA";
    String user2 = "userB";
    String user3 = "userC";
    String user4 = "userD";
    String user5 = "userE";
    String user6 = "userF";

    backend.insertNode(user1);
    backend.insertNode(user2);
    backend.insertNode(user3);
    backend.insertNode(user4);
    backend.insertNode(user5);
    backend.insertNode(user6);

    backend.insertEdge(user1, user2, 8.00);
    backend.insertEdge(user1, user3, 5.00);
    backend.insertEdge(user3, user4, 3.00);
    backend.insertEdge(user4, user2, 7.00);

    String expectedStats = "Nodes: 6, Edges: 4, Average Friends: 0.6666666666666666";
    Assertions.assertEquals(expectedStats, backend.getStatistics(),
        "Statistics should match expected result");
  }

  /**
   * Tests the integration of loadData method in a real use case scenario.
   */
  @Test
  public void testLoadDataIntegration() {
    String filePath = "socialnetwork.dot"; // Replace with an actual file path

    try {
      frontend.specifyAndLoadData(filePath);
      Assertions.assertTrue(backend.readData(new File(filePath)), "Data should be loaded");
    } catch (Exception e) {
      System.out.println("Critical error");
    }
  }

  /**
   * Tests the integration of finding connections through the frontend interface.
   */
  @Test
  public void testFindConnectionIntegration() {
    Frontend front = new Frontend(backend, new Scanner(System.in));
    String user1 = "userA";
    String user2 = "userB";
    String user3 = "userC";
    String user4 = "userD";
    String user5 = "userE";
    String user6 = "userF";

    backend.insertNode(user1);
    backend.insertNode(user2);
    backend.insertNode(user3);
    backend.insertNode(user4);
    backend.insertNode(user5);
    backend.insertNode(user6);

    backend.insertEdge(user1, user2, 8.00);
    backend.insertEdge(user1, user3, 5.00);
    backend.insertEdge(user3, user4, 3.00);
    backend.insertEdge(user4, user2, 7.00);

    TextUITester tester = new TextUITester("3\nuserA\nuserD\n4");
    Frontend frontend = new Frontend(backend, new Scanner("3\nuserA\nuserD\n4"));
    frontend.startCommandLoop();

    String output = tester.checkOutput();

    output.toString();

    Assertions.assertNotNull(output, "Connection result should not be null");
  }

  // Additional tests can be added here for other methods.

  // Note: Implement classes Backend, Frontend, FrontendInterface, and TextUITester as needed
}


