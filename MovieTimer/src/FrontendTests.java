import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class FrontendTests {
  Backend backendReference = new Backend();
  Scanner scan = new Scanner(System.in);
  @Test
  public void testCommandLoop(){
    IndividualFrontendInterface<String> frontend = new Frontend(backendReference, scan);

    // Call the StartCommandLoop method and check if it returns a non-null result
    String result = frontend.StartCommandLoop("exit");
    String expected = "Command loop terminated.";

    if(!result.equals(expected)){
      Assertions.fail();
    }
  }

  @Test
  public void testLoadFile() throws FileNotFoundException {
    IndividualFrontendInterface<String> frontend = new Frontend(backendReference, scan);

    // Provide a sample file to load
    String fileToLoad = "movies.csv";

    if(!frontend.LoadFile(fileToLoad)){
      Assertions.fail();
    }
  }

  @Test
  public void testGetMoviesWithMinimumDuration() {
    IndividualFrontendInterface<Integer> frontend = new Frontend(backendReference, scan);

    // Call the ListShortestDuration method and check if it returns a non-null result
    String result = frontend.getMoviesWithMinimumDuration(90);
    String expected = "";

    if(!result.equals(expected)){
      Assertions.fail();
    }
  }

  @Test
  public void testGetMoviesWithinThreshold() {
    Frontend frontend = new Frontend(backendReference, scan);

    // Provide two sample thresholds
    Integer firstThreshold = 90;
    Integer secondThreshold = 120;

    // Call the ListDurationBetweenThresholds method and check if it returns a non-null result
    String result = frontend.getMoviesWithinThreshold(firstThreshold, secondThreshold);
    String expected = "";

    if(!result.equals(expected)){
      Assertions.fail();
    }
  }

  @Test
  public void testToString() {
    Frontend frontend = new Frontend(backendReference, scan);

    // Call the ListShortestDuration method and check if it returns a non-null result
    String result = frontend.toString();
    String expected = " ";

    if(!result.equals(expected)){
      System.out.println(result);
      Assertions.fail();
    }
  }
}
