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


import java.util.Scanner;
import java.io.FileInputStream;
import java.io.IOException;

/**
 * This class is the entire program that prompts the user for a file name.
 * The file is opened, and its contents are printed out.
 *
 * @author Juan Rios
 */

public class FileHandler {

    /**
     * This class is the entire program that prompts the user for a file name.
     * The file is opened, and its contents are printed out.
     *
     * @author Juan Rios
     */

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        boolean isFileOpened=false;
        //TODO
        //1. Prompt user for filename
        while (!isFileOpened){
            System.out.println("What is the name of the file you want to open?");
            String name = scnr.next();
            try {
                isFileOpened = openFile(name);
            } catch (IOException e) {
                System.out.println("That file name is invalid");
            }
        }


        //2. Call openFile method with that filename
        //3. if file does not open catch the exception and prompt
        //      user for another file name
    }
    
    /**
     * This method opens the file with name fileName, prints out
     * the second line of the file and returns true.
     * If file is not found it will throw IOException.
     *
     * @param fileName String argument of name of file to be opened for reading
     * @return true if file is opened
     * @throws IOException if the file isn't found
     */
    private static boolean openFile(String fileName)throws IOException{
        FileInputStream file = new FileInputStream(fileName);
        Scanner inFS = new Scanner(file);
        inFS.nextLine();
        System.out.println(inFS.nextLine());

        return true;
    }
}
