import java.io.FileNotFoundException;
import java.util.Scanner;

public interface IndividualFrontendInterface<T extends Comparable<T>>
    extends SortedCollectionInterface<KeyListInterface<MovieClass>>, Iterable<MovieClass> {

  /**
   * Starts the interactive loop that prompts the user to select a command, and requests any
   * additional details about that command from the user and displays the results of the command
   *
   * @return Prints the prompts for the user and any required details about the selected command
   */
  public String StartCommandLoop(Scanner scnr) throws FileNotFoundException;

  /**
   * Command to specify and load a data file
   *
   * @param fileToLoad the data file specified by the user to be loaded
   */
  public boolean LoadFile(String fileToLoad) throws NullPointerException, FileNotFoundException;

  /**
   * Command to list the movies with the shortest duration in the data set
   *
   * @return A formatted string that lists all the movies with the shortest duration
   */
  public String getMoviesWithMinimumDuration(int mins);

  /**
   * Command to list all the movies with a duration thats falls between two user defined thresholds
   *
   * @return A formatted string that lists all the movies with a duration which is between the user
   * defined threshold
   */
  public String getMoviesWithinThreshold(int firstThreshold, int secondThreshold);

  /**
   * Command to create a formatted string of a movie object specified by the user
   *
   * @return formatted string: "Title: Titanic, Genre: Romance/Drama, Year: 1997, Country: United
   * States, Duration: 195 minutes"
   */
  public String toString();

  /**
   * Exits the interactive loop and ceases to prompt the user for any commands
   */
  public void ExitCommandLoop();

}
