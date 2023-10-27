import java.io.FileNotFoundException;

/**
 * This interfaces extends the SortedCollectionInterface to allow storing multiple values for a
 * single key, and to iterate over the keys and values stored in the data structure.
 */
public interface BackendInterface {
  /**
   * Reads the the data from the given file
   *
   * @param file - The name of the file to be read from
   */
  public IterableMultiKeyRBT<MovieClass> readDataFromFile(String file) throws FileNotFoundException;

  /**
   * Retrieve and return a list of movies with a duration greater than or equal to minDuration
   *
   * @param minDuration - the minimum duration selected by the user
   */
  public IterableMultiKeyRBT<MovieClass> getMoviesWithMinimumDuration(int minDuration);

  /**
   * Retrieve and return a list of movies with a duration between minDuration and maxDuration
   *
   * @param minDuration - the minimum duration selected by the user
   * @param maxDuration - the maximum duration selected by the user
   */
  public IterableMultiKeyRBT<MovieClass> getMoviesWithinThreshold(int minDuration, int maxDuration);
}
