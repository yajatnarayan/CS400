import java.io.FileNotFoundException;
import java.util.ArrayList;

/**
 * Tests the methods in PairCreator.java
 */
public class PairTester {

    /**
     * Tests the methods in PairCreator.java
     * DO NOT EDIT THIS METHOD
     * If you do want to edit it, remove your changes prior to submission.
     *
     * @param args (unused)
     */
    public static void main(String[] args)  {
        try {
            ArrayList<String> people = PairCreator.arrayFromFile(300);
            String[][] groups = PairCreator.makePairs(people);
            PairCreator.print2DArray(groups);
        }
        catch (FileNotFoundException err) {
            System.err.println("Error reading input file.");
            System.err.println(err.getMessage());
        }
    }

}
