///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           helloworld
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//N/A

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.util.Scanner;

/**
 * Takes an input of a name and returns a hello.
 *
 * @yajatnarayan
 */


public class HelloIDE {
    public static void main(String[] args) {
        String name;
        Scanner scan = new Scanner(System.in);
        System.out.println("What is your name?");
        if (scan.hasNextLine()){
            name = scan.nextLine();
        }else{
            name ="";
        }
        if (name.trim().length() == 0) {
            System.out.println("Hello, " + "Stranger" + "!");
        } else {
            System.out.println("Hello, " + name.trim() + "!");
        }
    }
}