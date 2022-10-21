//replace with a file header comment following the Style Guide

import java.util.Scanner;
import java.util.Random;

//replace with a class header comment following the Style Guide
public class RockPaperScissors {
   
   //replace with a method header comment following the Style Guide
   public static void main(String[] args) {
      Scanner scn = new Scanner(System.in);
      Random randGen =new Random();
      int num = randGen.nextInt(4);

      System.out.print("Please select one of [R/P/S]: ");
      String pl = scn.nextLine().toLowerCase().trim();
      if (pl.equals("r")){
         System.out.println("You chose: Rock");
      }else if (pl.equals("p")){
         System.out.println("You chose: Paper");
      }else if (pl.equals("s")){
         System.out.println("You chose: Scissors");
      }else{
         System.out.println("Invalid choice! Defaulting to Rock.");
         pl = "r";
      }
      if (num == 1){
         System.out.println("I chose: Rock");
      }else if (num == 2){
         System.out.println("I chose: Paper");
      }else if (num == 3){
         System.out.println("I chose: Scissors");
      }

      if(num == 1 && pl.equals("r") ||num == 2 && pl.equals("p") || num == 3 && pl.equals("s") ){
         System.out.println("A Tie!");
      }else if(num == 1 && pl.equals("p")){
         System.out.println("Paper beats rock - you win!");
      }else if(num == 2 && pl.equals("s")){
         System.out.println("Scissors beats paper - you win!");
      }else if(num == 3 && pl.equals("r")){
         System.out.println("Rock beats scissors - you win!");
      }else if(num == 2 && pl.equals("r")){
         System.out.println("Paper beats rock - you lose!");
      }else if(num == 3 && pl.equals("p")){
         System.out.println("Scissors beats paper - you lose!");
      }else if(num == 1 && pl.equals("s")){
         System.out.println("Rock beats scissors - you lose!");
      }
   }
}