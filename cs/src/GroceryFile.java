///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           descriptive title of the program making use of this file
// Course:          course number, term, and year
//
// Author:          Bella Bai
// Email:           ybai45@wisc.edu email address
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////
//
// Source or Recipient; Description
// Examples:
// Jane Doe; helped me with for loop in reverse method
// https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html;
//         counting for loop
// John Doe; I helped with switch statement in main method.
//
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////


import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class GroceryFile {
    public static void main(String[] args) {
        ArrayList<Integer> amounts = new ArrayList<>(
                Arrays.asList(2,4,8,30,6,10,3,2,1));
        ArrayList<String> items = new ArrayList<>(
                Arrays.asList("onions","diet coke","green peppers", "eggs",
                        "garlic", "yogurt","lemons","milk", "cheese"));
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a file name: ");
        String fileName = scan.nextLine();
        try {
            makeGroceryFile(fileName, amounts, items);
        } catch (FileNotFoundException e) {
            System.out.print("Caught FileNotFoundException: " + e.getMessage());
        }

        //TODO: call the makeGroceryFile method and catch and print an exception that may be thrown with:
        //

    }

    /**
     * Opens a file and writes the grocery list inside using a PrintWriter
     * @param fileName the name of the file to be created
     * @param amounts the amount of each item in the grocery list
     * @param items the name of the products in the grocery list
     * @throws FileNotFoundException if unable to open fileName to write
     */
    public static void makeGroceryFile(String fileName,
                                       ArrayList<Integer> amounts, ArrayList<String> items) throws FileNotFoundException {
        File myObj = new File(fileName);
        FileOutputStream fileOutputStream = new FileOutputStream(myObj);
        PrintWriter filePrinter = new PrintWriter(fileOutputStream);
        PrintWriter systemOutPrinter = new PrintWriter(System.out);

        for(int i = 0; i < amounts.size(); i++){
            filePrinter.println(amounts.get(i) + " " + items.get(i));
            systemOutPrinter.println(amounts.get(i) + " " + items.get(i));

        }


    }
}
