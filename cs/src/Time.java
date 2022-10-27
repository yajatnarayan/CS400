///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           Time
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
 * This class contains code for using two dates to find the time in hour minute second format, given seconds.
 *
 * @author Yajat Narayan
 */
public class Time {
   /** This method takes in one input to determine time in the format of hours, minutes, seconds format.
    *
    * @param userSeconds, total seconds used to calculate time
    *
    * @return array with the hours, minutes, and seconds in the given amount of seconds.
    */
   public static int[] secondsToHourMinuteSecond(int userSeconds) {
      int[] time = new int[3];

      int hours = userSeconds/3600;
      int mins = (userSeconds - hours*(3600))/60;
      int seconds = (userSeconds - hours*(3600)) - mins*60;

      time[0] = hours;
      time[1] = mins;
      time[2] = seconds;


      return time; //TODO change to return the array

   }
   /**
    * This method intializes all the necessary paramenters and call the method getAgeInYears with them
    * @param args unused
    */
   public static void main(String[] args) {
      Scanner scan = new Scanner(System.in);

      System.out.println("Please enter an integer number of seconds: ");

      int seconds = scan.nextInt();

      System.out.println(secondsToHourMinuteSecond(seconds)[0] + " hours " + secondsToHourMinuteSecond(seconds)[1] + " minutes " + secondsToHourMinuteSecond(seconds)[2] + " seconds");


   }
}
