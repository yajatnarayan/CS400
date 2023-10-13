import java.io.FileNotFoundException;
import java.util.ArrayList;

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
    public String readDataFromFile(String file) throws FileNotFoundException;

    /**
     * Retrieve and return a list of movies with a duration greater than or equal to minDuration
     *
     * @param minDuration - the minimum duration selected by the user
     */
    public ArrayList<MovieClass> getMoviesWithMinimumDuration(int minDuration);

    /**
     * Retrieve and return a list of movies with a duration between minDuration and maxDuration
     * @param minDuration - the minimum duration selected by the user
     * @param maxDuration - the maximum duration selected by the user
     */
    public ArrayList<MovieClass> getMoviesWithinThreshold(int minDuration, int maxDuration);
}
