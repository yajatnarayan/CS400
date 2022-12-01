///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           HelloFile
// Course:          CS200
//
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu email address
// Lecturer's Name: Jim
//
///////////////////////////////// CITATIONS ////////////////////////////////////
//
// No help given or received.
//
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.io.FileOutputStream;
import java.io.FileInputStream;

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;

/**
 * This class is the entire program that prompts the user for a file name.
 * The file is opened, and its contents are printed out.
 *
 * @author Yajat Narayan
 */

public class HelloFile {
    /**
     * This method takes in as input a file name string
     * and reads from the file, returning the contents as a string.
     */
    public static void main(String[] args) {
        System.out.println("Enter the file name:");
        Scanner scan = new Scanner(System.in);
        String name = scan.nextLine();
        boolean valid = true;
        // TODO: Create a PrintWriter
        try{
            FileOutputStream fileOutputStream = new FileOutputStream(name);

            PrintWriter filePrinter = new PrintWriter(fileOutputStream);

            while(valid) {
                System.out.println("Enter something to write in " + name + ":");
                String data = scan.nextLine();
                if (!data.trim().isEmpty()) {
                    filePrinter.print(data.trim());
                    filePrinter.close();
                    valid = false;
                }
            }
        }catch(IOException e){
            System.out.println("Exception occurred: PrintWriter failed");
        }

        // TODO: Get user input using Scanner
        // TODO: Write valid user input to the PrintWriter, catch any exceptions

    }
}