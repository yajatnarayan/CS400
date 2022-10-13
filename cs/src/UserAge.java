///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           UserAge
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
 * This class contains code for using two dates to determine the age of a person
 *
 * @author Yajat Narayan
 */
public class UserAge {

   /** This method takes several inputs to determine the date of birth of someone and then the current
    * date to determine the age of the person.
    *
    * @param birthYear, year of birth
    * @param birthDay, day of birth
    * @param birthMonth, month of birth
    * @param currYear, current year
    * @param currMonth, current month
    * @param currDay, current day
    * @return Words describing the number of marbles
    */
   public static int getAgeInYears(int birthMonth, int birthDay, int birthYear, int currMonth, int currDay, int currYear) {

      int age = currYear - birthYear;

      if (birthMonth > currMonth) {
         age--;
      }
      if (birthMonth == currMonth && birthDay > currDay) {
         age--;
      }
      return age;
   }

   /**
    * This method intializes all the necessary paramenters and call the method getAgeInYears with them
    * @param args unused
    */
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in); 
      int birthMonth;
      int birthDay;
      int birthYear; 
      int currMonth;
      int currDay;
      int currYear; 
      
      birthMonth = scnr.nextInt(); 
      birthDay = scnr.nextInt(); 
      birthYear = scnr.nextInt(); 
      currMonth = scnr.nextInt(); 
      currDay = scnr.nextInt(); 
      currYear = scnr.nextInt(); 
      
      System.out.println(getAgeInYears(birthMonth, birthDay, birthYear, currMonth, currDay, currYear)); 
   }
}
