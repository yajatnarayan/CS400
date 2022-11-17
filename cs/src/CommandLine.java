///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           The World's Worst Calculator
// Course:          CS 200 Spring 2022
//
// Author:          your name
// Email:           your @wisc.edu email address
// Lecturer's Name: name of your lecturer
//
///////////////////////////////// CITATIONS ////////////////////////////////////
//
// No help given or received
//
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
/**
 * A class that acts as a simple calculator using command line arguments
 *
 * @author (your name)
 */
public class CommandLine{
   
   /**
    * Performs calculation based on command line arguments and prints result to stdout
    * Checks for invalid inputs such as dividing by zero or invalid operators
    * 
    * @param args command line arguments consisting of the two operands and the operator
    */ 
    public static void main(String[] args){

        if(args.length < 3){
            System.out.print("Incorrect number of arguments passed");
            return;
        }

        String text = "";
        for(String arg:args){
            text += arg;
        }


        Scanner scan = new Scanner(text);

        int a = Integer.parseInt(String.valueOf(args[0]));
        int b = Integer.parseInt(String.valueOf(args[2]));
        String operator = args[1];

/*        if(scan.hasNextInt()){
            a = scan.nextInt();
        }
*/
//        operator = scan.next();
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(operator);
        ArrayList<String> array = new ArrayList<>(Arrays.asList("+", "-", "*", "/"));

        if(!array.contains(operator)){
            System.out.print("Operator is invalid");
        }
/*
        if(scan.hasNextInt()){
            b = scan.nextInt();
        }
*/
        if(operator.equals("+")){
            int r = a + b;
            System.out.print(a + " + " + b + " = " + r);
        }else if(operator.equals("-")){
            int r = a - b;
            System.out.print(a + " - " + b + " = " + r);
        }else if(operator.equals("/")){
            if(b == 0){
                System.out.print("Cannot divide by zero");
            }else{
                int r = a / b;
                System.out.print(a + " / " + b + " = " + r);
            }
        }else if(operator.equals("*")){
            int r = a * b;
            System.out.print(a + " * " + b + " = " + r);
        }

    }
}