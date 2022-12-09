///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           PairCreator
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//No help given or received.

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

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
    public static ArrayList<String> arrayFromFile (final int LAB_NUMBER) throws FileNotFoundException {
        String fileName = LAB_NUMBER + ".txt";
        File file = new File(fileName);
        Scanner input = new Scanner(file);

        ArrayList<String> students = new ArrayList<>();

        for(int i = 0; i < 15; i++){
            if(input.hasNextLine()){
                students.add(input.nextLine());
            }
        }
        return students;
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
        String[][] partners = new String[students.size() / 2][2];
        Random random = new Random(SEED);

        int arrayListSize = students.size()/2;
        while(!students.isEmpty()){
            for(int i = 0; i<arrayListSize; i++){
                if(students.size() > 1){
                    int randNum = random.nextInt(students.size() - 1) + 1;
                    partners[i][0] = students.get(0);
                    partners[i][1] = students.get(randNum);
                    students.remove(randNum);
                    students.remove(0);
                }else{
                    partners[5][0] = students.get(0);
                    partners[5][1] = students.get(1);
                    students.remove(1);
                    students.remove(0);
                }
            }
        }
        return partners;
    }

    /**
     * Prints out the contents of a 2-D array
     * @param pairs A 2-D array of Strings
     */
    public static void print2DArray (String[][] pairs) {
        for(int i = 0; i< pairs.length; i++){
            for (int j = 0; j < pairs[i].length; j++) {
                System.out.print(pairs[i][j] + " ");
            }
            System.out.println();
        }
    }

}
