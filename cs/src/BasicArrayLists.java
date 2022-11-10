///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
//Title:           Basic ArrayList
//Course:          CS200 Fall 2022
//
//Author:          
//Email:           
//Lecturer's Name: 
//
///////////////////////////////// CITATIONS ////////////////////////////////////
//
//Source or Recipient; Description
//no help
//
/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////


import java.util.ArrayList;
import java.util.Scanner;

/**
 * This class has methods to perform some basic operations
 * on Arraylists.
 */
public class BasicArrayLists 
{
   /** The main method creates an ArrayList. 
    * Reads commands from the input, one at a time
    * and performs ('add': 0) or ('set': 1) 
    * or ('remove': 2) operations on an ArrayList.
    * On ('exit': 3) Prints the contents of the ArrayList
    * and exit the program.
    * @param args (unused)
    */
   public static void main(String[] args) {
      
      Scanner scnr = new Scanner(System.in);
      ArrayList<Integer> ans = new ArrayList<>();
      boolean valid = true;

      while(valid){
         ArrayList<Integer> nums = new ArrayList<>();

         nums.add(scnr.nextInt());

         if(nums.get(0) == 0){
            nums.add(scnr.nextInt());
            ans.add(nums.get(1));
         }else if(nums.get(0) == 1){
            nums.add(scnr.nextInt());
            nums.add(scnr.nextInt());
            if(ans.size() > nums.get(1)){
               ans.remove((int)nums.get(1));
               ans.add(nums.get(1), nums.get(2));
            }
         }else if(nums.get(0) == 2){
            nums.add(scnr.nextInt());
            if(ans.size() > nums.get(1)){
               ans.remove((int)nums.get(1));
            }
         }else if(nums.get(0) == 3){
            valid = false;
            for(int i = 0; i < ans.size(); i++){
               System.out.print(ans.get(i) + " ");
            }
         }
      }

      return;
   }
}