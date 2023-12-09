import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.NoSuchFileException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The FrontendDeveloperTests class contains unit tests for the Frontend class. It tests various
 * user interactions including loading data, viewing statistics, finding connections, and exiting
 * the application.
 */
class FrontendDeveloperTests {

  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;
  private Backend backend;

  /**
   * Sets up the testing environment before each test. Redirects the standard output to a
   * ByteArrayOutputStream to capture output for testing.
   */
  @BeforeEach
  public void setUp() {
    System.setOut(new PrintStream(outContent));
    backend = new Backend(); // Use a mock or stub if needed
  }

  /**
   * Tests the loading of data in the frontend.
   *
   * @throws NoSuchFileException if the file to load does not exist.
   */
  @Test
  public void testLoadData() throws NoSuchFileException {
    String input = "1\nsocialnetwork.dot\n4\n"; // Simulating user loading data and then exiting
    System.setIn(new ByteArrayInputStream(input.getBytes()));

    Frontend frontend = new Frontend(backend, new Scanner(System.in));
    frontend.startCommandLoop();

    assertTrue(outContent.toString().contains("Data loaded successfully!"));
  }

  /**
   * Tests the display of statistics in the frontend.
   *
   * @throws NoSuchFileException if the file to load does not exist.
   */

  @Test
  public void testShowStats() throws NoSuchFileException {
    String input = "1\nsocialnetwork.dot\n2\n4\n"; // Simulating user viewing stats and then exiting
    System.setIn(new ByteArrayInputStream(input.getBytes()));

    Frontend frontend = new Frontend(backend, new Scanner(System.in));
    frontend.startCommandLoop();
    System.out.println(outContent.toString());
    assertTrue(outContent.toString()
        .contains("Nodes:")); // assuming getStatistics returns something like "Nodes: X, Edges: Y"
  }

  /**
   * Tests the functionality of finding a connection between two users in the frontend.
   *
   * @throws NoSuchFileException if the file to load does not exist.
   */
  @Test
  public void testFindConnection() throws NoSuchFileException {
    String input =
        "1\nsocialnetwork.dot\n3\nuser23\nuser55\n4\n"; // Simulating user finding connection and then exiting
    System.setIn(new ByteArrayInputStream(input.getBytes()));

    Frontend frontend = new Frontend(backend, new Scanner(System.in));
    frontend.startCommandLoop();

    assertTrue(outContent.toString().contains("No connection found"));
  }

  /**
   * Tests the exit functionality of the frontend.
   *
   * @throws NoSuchFileException if the file to load does not exist.
   */
  @Test
  public void testExit() throws NoSuchFileException {
    String input = "4\n"; // Simulating user exiting immediately
    System.setIn(new ByteArrayInputStream(input.getBytes()));

    Frontend frontend = new Frontend(backend, new Scanner(System.in));
    frontend.startCommandLoop();

    assertTrue(outContent.toString().contains("Exiting application."));
  }

  /**
   * Restores the standard output stream to its original state after each test.
   */
  @AfterEach
  public void restoreStreams() {
    System.setOut(originalOut);
  }
}
