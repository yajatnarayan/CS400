///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           FootballQuarterbackPasses
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//N/A

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////


import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * This class has methods to calculate a quarterback's total passing yards.
 * @author Yajat Narayan
 */
public class FootballQuarterbackPasses {  
   
   /**
    * 
    * This method appends all the new pass attempt yards for the game onto the 
    * arraylist. The highest number of yards per completion is 100 (inclusive).
    * This process is repeated numPassCompletions of times. The arraylist should
    * include all the new completion pass yards by the quarterback onto the input 
    * arraylist.
    * 
    * Hint : Use rand.nextInt to generate the required integers.

    * @param numPassCompletions (number of pass completions by the quarterback (as an int))
    * @param prevPassYards (an ArrayList of Integers which holds the number of yards
    *         gained for each of the quarterback's pass completions)
    * @param rand (random variable instance already declared with seed in main)
    */
   public static void addPassCompletions(int numPassCompletions, 
           ArrayList<Integer> prevPassYards, Random rand)
   {
      for(int i = 0; i<numPassCompletions; i++){
         prevPassYards.add(rand.nextInt(101));
      }
       // TODO: Append a total of numPassCompletions items to the prevPassYards ArrayList using methodology
       // shown in method header javadoc
   }
   
   /** The main method should prompt the user for input and call the 
    * addPassCompletions method to create arrayList of prevOrders. Then calculate 
    * and print the total number of pass yards for the quarterback.
    * 
    * @param args (unused)
    */
   public static void main(String[] args) 
   {
      // DO NOT MODIFY THIS LINE
      // CHANGING THE SEED WILL CREATE DIFFERENT RESULTS THAN OUR TEST FUNCTIONS
      final int SEED = 1;
      Random rand = new Random(SEED);
      ArrayList<Integer> prevPass = new ArrayList<>();

      Scanner scan = new Scanner(System.in);

      System.out.println("Enter the number of pass completions made by the quarterback: ");
      int num = 0;
      if(scan.hasNextInt()) {
         int ans = scan.nextInt();
         if(ans <= 0){
            num = 15;
         }else {
            num = ans;
         }
      }else{
         num = 10;
      }


      addPassCompletions(num, prevPass, rand);
      int total = 0;
      for(int i = 0; i< prevPass.size(); i++){
         total += prevPass.get(i);

      }

      System.out.println("Total Pass Yards: " + total);
      // based on the yards they gained on each pass completion
      // Print the value to the console

      return;
   }
}