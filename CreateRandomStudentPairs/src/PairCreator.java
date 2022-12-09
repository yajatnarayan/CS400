
import java.util.ArrayList;

/**
 * A class with methods to read names from a file and create random pairings of names
 * 
 * @author Pranav Rao
 * @author ADD YOUR NAME WHEN YOU CONTRIBUTE
 *
 */
public class PairCreator {

    // The Seed for the random number generator. DO NOT CHANGE
    public static final long SEED = 305;

    /**
     * Takes in a lab number, reads the file specified by that number, and adds the names within the 
     * file to an array.
     *
     * @param LAB_NUMBER A lab number between 300 and 399
     * @return (ArrayList) An array with the students. The topmost student in the file is the 0th 
     *         student
     * @throws FileNotFoundException If the file LAB_NUMBER.txt is not found
     */
    public static ArrayList<String> arrayFromFile (final int LAB_NUMBER) {
        return null;
    }

    /**
     * This method will return a 2-D array of Strings. The first dimension consists of n groups, 
     * where n is the number of students in the lab divided by the number of students in each group.
     * Each group contains exactly two students.
     *
     * Algorithm:
     * <p>
     *     Generate a random number r (using class field SEED) from 1 to the max index of students.
     *     Set the current group to have the first name in students, and the name at the rth index 
     *     of students.
     *     Remove the first name and rth name from students.
     *     Perform the above steps until students is empty.
     * </p>
     *
     * @param students A list of students to randomly pair up
     * @return (String[][]) A 2-D array that shows us each pair
     */
    public static String[][] makePairs (ArrayList<String> students) {
        return null;
    }

    /**
     * Prints out the contents of a 2-D array
     * @param pairs A 2-D array of Strings
     */
    public static void print2DArray (String[][] pairs) {}

}
