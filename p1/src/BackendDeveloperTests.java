import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Scanner;

public class BackendDeveloperTests<T extends Comparable<T>> {
  /**
   * Tests the getMoviesWithMinDuration method from the BackendInterface
   */
  @Test
  public void testGetMoviesMinDuration() {
    BackendClass movieClass = new BackendClass();

    // gets an array list of movies with the minimum duration
    IterableMultiKeyRBT<MovieClass> movies;
    try {
      movieClass.readDataFromFile("tester.csv");
      movies = movieClass.getMoviesWithMinimumDuration(90);

      // expected array list
      ArrayList<MovieClass> expected = new ArrayList<>();
      MovieClass movie;
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 91);
      expected.add(movie);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 95);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 98);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 117);
      expected.add(movie);

      if (movies.size() != expected.size() - 1) {
        Assertions.fail();
      }

      Iterator<MovieClass> iterator = movies.iterator();
      int expectedCounter = 0;
      while (iterator.hasNext()) {
        if (iterator.next().compareTo(expected.get(expectedCounter)) != 0) {
          Assertions.fail();
        }
        expectedCounter++;
      }
    } catch (Exception e) {
      Assertions.fail();
    }
  }

  /**
   * Tests if an error is throw if an invalid file is given
   */
  @Test
  public void testInvalidFile() {
    BackendInterface movies = new BackendClass();

    // Gives an invalid file name. Should throw FileNotFoundException.
    try {
      movies.readDataFromFile("");
      Assertions.fail();
    } catch (FileNotFoundException e) {
    } catch (Exception e) {
      Assertions.fail();
    }
  }

  /**
   * Tests the readDataFromFile method from BackendClass
   */
  @Test
  public void testReadDataFromFile() {
    BackendInterface backend = new BackendClass();

    try {
      IterableMultiKeyRBT<MovieClass> output = backend.readDataFromFile("tester.csv");
      Iterator<MovieClass> iterator = output.iterator();

      ArrayList<MovieClass> expected = new ArrayList<>();
      MovieClass movie;
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 76);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 85);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 91);
      expected.add(movie);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 95);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 98);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 117);
      expected.add(movie);

      int expectedCounter = 0;
      while (iterator.hasNext()) {
        if (iterator.next().compareTo(expected.get(expectedCounter)) != 0) {
          Assertions.fail();
        }
        expectedCounter++;
      }
    } catch (Exception e) {
      Assertions.fail();
    }
  }

  /**
   * Tests the getMoviesWithinThreshold method from the BackendClass
   */
  @Test
  public void testGetMoviesWithinThreshold() {
    BackendClass movieClass = new BackendClass();

    // gets an array list of movies with the minimum duration
    IterableMultiKeyRBT<MovieClass> movies;

    try {
      movieClass.readDataFromFile("tester.csv");
      movies = movieClass.getMoviesWithinThreshold(90, 110);

      // expected array list
      ArrayList<MovieClass> expected = new ArrayList<>();
      MovieClass movie;
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 91);
      expected.add(movie);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 95);
      expected.add(movie);
      movie = new MovieClass("Movie1", "Sports", 2004, "USA", 98);
      expected.add(movie);

      if (movies.size() != expected.size() - 1) {
        Assertions.fail();
      }

      Iterator<MovieClass> iterator = movies.iterator();
      int expectedCounter = 0;
      while (iterator.hasNext()) {
        if (iterator.next().compareTo(expected.get(expectedCounter)) != 0) {
          Assertions.fail();
        }
        expectedCounter++;
      }

    } catch (Exception e) {
      System.out.println(e);
      Assertions.fail();
    }
  }

  /**
   * Tests the getTitle method from the MovieInterface
   */
  @Test
  public void testGetTitle() {
    MovieInterface movie = new MovieClass("Miracle", "Sports", 2004, "USA", 135);

    // tests if the movie title is what it should be
    if (!movie.getTitle().equals("Miracle")) {
      Assertions.fail();
    }
  }

  /**
   * Tests the getGenre method from the MovieInterface
   */
  @Test
  public void testGetGenre() {
    MovieInterface movie = new MovieClass("Miracle", "Sports", 2004, "USA", 135);

    // tests if the movie title is what it should be
    if (!movie.getGenre().equals("Sports")) {
      Assertions.fail();
    }
  }

  /**
   * Tests the getYear method from the MovieInterface
   */
  @Test
  public void testGetYear() {
    MovieInterface movie = new MovieClass("Miracle", "Sports", 2004, "USA", 135);

    // tests if the movie title is what it should be
    if (movie.getYear() != 2004) {
      Assertions.fail();
    }
  }

  /**
   * Tests the getCountry method from the MovieInterface
   */
  @Test
  public void testGetCountry() {
    MovieInterface movie = new MovieClass("Miracle", "Sports", 2004, "USA", 135);

    // tests if the movie title is what it should be
    if (!movie.getCountry().equals("USA")) {
      Assertions.fail();
    }
  }

  /**
   * Tests the getDuration method from the MovieInterface
   */
  @Test
  public void testGetDuration() {
    MovieInterface movie = new MovieClass("Miracle", "Sports", 2004, "USA", 135);

    // tests if the movie title is what it should be
    if (movie.getDuration() != 135) {
      Assertions.fail();
    }
  }

  /**
   * Tests the frontends implementation of getMoviesWithinThreshold and getMoviesWithMinDuration
   */
  @Test
  public void testIntegrationMinWithinThreshold() {
    BackendClass backend = new BackendClass();
    Frontend frontend = new Frontend(backend, new Scanner(System.in));
    try {
      frontend.LoadFile("tester.csv");
    } catch (Exception e) {
      Assertions.fail();
    }

    // expected value of both getMoviesWithinThreshold and getMoviesWithMinDuration
    String actual = frontend.getMoviesWithinThreshold(20, 90);
    String expected =
        "Title: Bugs Bunny's Third Movie: 1001 Rabbit Tales, Genre: Animation, " + "Year: 1982, Duration: 76, Country: United States\n" + "Title: A che servono questi quattrini?, Genre: Comedy, " + "Year: 1942, Duration: 85, Country: Italy\n";
    System.out.println(actual);
    Assertions.assertEquals(expected, actual);

    actual = frontend.getMoviesWithMinimumDuration(90);
    expected =
        "Title: Ride a Wild Pony, Genre: Romantic, Year: 1976, Duration: 91, Country: United States\n" + "Title: Bob, Genre: Porn, Year: 1878, Duration: 91, Country: Sweden\n" + "Title: Diner, Genre: Comedy, Year: 1982, Duration: 95, Country: United States\n" + "Title: 18 anni tra una settimana, Genre: Drama, Year: 1991, Duration: 98, Country: Italy\n" + "Title: The Uranian Conspiracy, Genre: Spy, Year: 1978, " + "Duration: 117, Country: \"Italy, Germany, Israel\"\n";

    Assertions.assertEquals(expected, actual);
  }

  /**
   * Tests the command loops command from the frontend implementation
   */
  @Test
  public void testIntegrationCommandLoop() {
    BackendClass backend = new BackendClass();
    Frontend frontend = new Frontend(backend, new Scanner(System.in));

    // expected value of start command loop
    String expected = "Command loop terminated.";
    Assertions.assertEquals(expected, frontend.StartCommandLoop(new Scanner("1\nmovies.txt\n4")));

    // makes sure the loop is exited correctly
    try {
      frontend.ExitCommandLoop();
    } catch (Exception e) {
      Assertions.fail();
    }
  }

  /**
   * Tests the frontends implementation of loadFile and toString
   */
  @Test
  public void testIntegrationLoadFileAndToString() {
    BackendClass backend = new BackendClass();
    Frontend frontend = new Frontend(backend, new Scanner(System.in));

    // makes sure loadFile returns true when the file is found with no exceptions
    try {
      Assertions.assertTrue(frontend.LoadFile("tester.csv"));
    } catch (Exception e) {
      Assertions.fail();
    }

    // makes sure loadFile throws a FileNotFoundException when an
    // invalid file is used
    try {
      Assertions.assertFalse(frontend.LoadFile(""));
      Assertions.fail();
    } catch (FileNotFoundException e) {
    } catch (Exception e) {
      Assertions.fail();
    }

    // makes sure loadFile throws a NullPointerException when filename is null
    try {
      Assertions.assertFalse(frontend.LoadFile(null));
      Assertions.fail();
    } catch (NullPointerException e) {
    } catch (Exception e) {
      Assertions.fail();
    }

    frontend.clear();
    try {
      frontend.LoadFile("tester.csv");
    } catch (Exception e) {
      System.out.println(e);
      Assertions.fail();
    }

    String actual = frontend.toString();
    // makes sure that toString provides the right output.
    String expected =
        "Title: Bugs Bunny's Third Movie: 1001 Rabbit Tales, Genre: Animation, " + "Year: 1982, Duration: 76, Country: United States\n" + "Title: A che servono questi quattrini?, Genre: Comedy, " + "Year: 1942, Duration: 85, Country: Italy\n" + "Title: Ride a Wild Pony, Genre: Romantic, Year: 1976, Duration: 91, Country: United States\n" + "Title: Bob, Genre: Porn, Year: 1878, Duration: 91, Country: Sweden\n" + "Title: Diner, Genre: Comedy, Year: 1982, Duration: 95, Country: United States\n" + "Title: 18 anni tra una settimana, Genre: Drama, Year: 1991, Duration: 98, Country: Italy\n" + "Title: The Uranian Conspiracy, Genre: Spy, " + "Year: 1978, Duration: 117, Country: \"Italy, Germany, Israel\"\n";

    Assertions.assertEquals(expected, frontend.toString());
  }
}
