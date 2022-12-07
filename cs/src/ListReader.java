///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           List Reader Exercise
// Course:          CS200
//
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu email
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////
// No help given or received.
//
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////


import java.io.File;
import java.io.FileInputStream;
import java.util.Scanner;
import java.io.IOException;

/**
 * This class is the entire program that prompts the user for a file name.
 * The file is opened, and its contents are printed out.
 *
 * @author Juan Rios
*/
public class ListReader {

    /**
     * This method takes in as input a file name string
     * and reads from the file, returning the contents as a string.
     *
     * @param fileName the file name.
     * @throws IOException This method may throw if the file can't be opened or read from.
     * @return a string containing the contents of the file.
     */
    public static String readFile(String fileName) throws IOException {


        FileInputStream fileInput = new FileInputStream(fileName);
        Scanner scan = new Scanner(fileInput);

        String ans = "";

        while(scan.hasNext()){
            System.out.println(scan.next());
        }

        //TO DO: create a new File or FileInputStream using the fileName
        //TO DO: create an instance of Scanner to read from the File or FileInputStream you created, the exception
        //       that may be thrown shouldn't be caught in this method
        //hint: Refer to Module 11 | Reading a File or zyBooks for guidance

        //TO DO: Use a loop to read each line in your file and concatenate it to a string.
        //     Remember to append "\n" since Scanner nextLine() will automatically remove the "\n" when it is read.

        //TO DO: Close the Scanner
        scan.close();
        return ans; //TO DO: change to return the file contents
    }

    /**
     * This main method does the input and output and calls another
     * method to do open and print a file's content.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        System.out.println("Enter a valid file name: ");
        //TO DO: prompt the user for a file name and read using Scanner
        Scanner scan = new Scanner(System.in);

        String yourFileNameHere = scan.next();

        System.out.println("Opening file " + yourFileNameHere + ".");

        try {
            System.out.print(readFile(yourFileNameHere));
        } catch (IOException e) {
            System.out.print("Exception caught: " + e.getMessage());
        }

        //TO DO: Call your readFile method and print (not println!) the returned string.
        //To DO: Catch any IOExceptions and print out with:
        //       System.out.print("Exception caught: " + e.getMessage());

    }
}