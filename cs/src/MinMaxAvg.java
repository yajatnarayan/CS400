///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           ReverseSecondHalf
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
 * This class contains code for finding the min, max, and average of a array of intergers.
 *
 * @author Yajat Narayan
 */
public class MinMaxAvg {

    /**
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        final int NUM_VALUES = 10;
        int[] userValues = new int[NUM_VALUES];
        int i;


        for (i = 0; i < userValues.length; ++i) {
            userValues[i] = scnr.nextInt();
        }

        /* Type your code here. */
        int min = userValues[0];
        int max = userValues[0];
        double sum = 0;
        double avg;

        for (i = 0; i < userValues.length; i++) {

            if(min > userValues[i]){
                min = userValues[i];
            }if(max < userValues[i]){
                max = userValues[i];
            }
        }

        for (i = 0; i < userValues.length; i++) {
            if(min != userValues[i] && max != userValues[i]){
                sum += userValues[i];
            }
        }

        avg = sum/8;

        System.out.println(min + " " + max + " " + avg);
    }
}
