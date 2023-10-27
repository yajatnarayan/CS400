import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class FrontendTests {

  // Backend reference used for testing the frontend methods
  BackendClass backendReference;

  // Scanner for mocking user input during tests
  Scanner scan;

  /**
   * Test if the command loop properly terminates when the "exit" command is input.
   */
  @Test
  public void testCommandLoop() {
    backendReference = new BackendClass();
    // Mock the scanner input as "4", which signifies the exit command
    scan = new Scanner("4\n");
    IndividualFrontendInterface frontend = new Frontend(backendReference, scan);

    String result = null;
    try {
      result = frontend.StartCommandLoop(scan);
    } catch (FileNotFoundException e) {
      throw new RuntimeException(e);  // Propagate exception as runtime exception
    }
    String expected = "Command loop terminated.";

    // Assert that the loop terminated as expected
    Assertions.assertEquals(expected, result);
  }

  /**
   * Test the file loading functionality of the frontend.
   */
  @Test
  public void testLoadFile() throws FileNotFoundException {
    backendReference = new BackendClass();
    scan = new Scanner(System.in);
    IndividualFrontendInterface frontend = new Frontend(backendReference, scan);

    // Assuming there's a valid "movies.csv" for testing
    String fileToLoad = "movies.csv";

    // Assert that the file is loaded successfully
    Assertions.assertTrue(frontend.LoadFile(fileToLoad));
  }

  /**
   * Test if the method returns movies with a duration more than a specified minimum.
   */
  @Test
  public void testGetMoviesWithMinimumDuration() {
    backendReference = new BackendClass();
    scan = new Scanner(System.in);
    IndividualFrontendInterface frontend = new Frontend(backendReference, scan);

    // Get movies with minimum duration of 90 minutes
    String result = frontend.getMoviesWithMinimumDuration(90);
    String expected = "";

    // Assert that the returned list matches the expected result
    Assertions.assertEquals(expected, result);
  }

  /**
   * Test if the method returns movies between specified duration thresholds.
   */
  @Test
  public void testIntegratedGetMoviesWithinThreshold() {
    backendReference = new BackendClass();
    scan = new Scanner(System.in);
    Frontend frontend = new Frontend(backendReference, scan);

    // Define thresholds
    Integer firstThreshold = 90;
    Integer secondThreshold = 120;

    // Get movies between the defined thresholds
    String result = frontend.getMoviesWithinThreshold(firstThreshold, secondThreshold);
    String expected = "";

    // Assert that the returned list matches the expected result
    Assertions.assertEquals(expected, result);
  }

  /**
   * Test the toString method after loading a sample movie data file.
   */
  @Test
  public void testIntegratedToString() throws FileNotFoundException {
    backendReference = new BackendClass();
    scan = new Scanner(System.in);
    Frontend frontend = new Frontend(backendReference, scan);
    backendReference.readDataFromFile("tester.csv");
    String result = frontend.toString();
    String expected = "Title: Bugs Bunny's Third Movie: 1001 Rabbit Tales, Genre: Animation, Year: 1982, Duration: 76, Country: United States\n" + "Title: A che servono questi quattrini?, Genre: Comedy, Year: 1942, Duration: 85, Country: Italy\n" + "Title: Ride a Wild Pony, Genre: Romantic, Year: 1976, Duration: 91, Country: United States\n" + "Title: Bob, Genre: Porn, Year: 1878, Duration: 91, Country: Sweden\n" + "Title: Diner, Genre: Comedy, Year: 1982, Duration: 95, Country: United States\n" + "Title: 18 anni tra una settimana, Genre: Drama, Year: 1991, Duration: 98, Country: Italy\n" + "Title: The Uranian Conspiracy, Genre: Spy, Year: 1978, Duration: 117, Country: \"Italy, Germany, Israel\"\n";
    Assertions.assertEquals(expected, result);
  }
}
