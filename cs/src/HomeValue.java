///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           HomeValue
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
 * This class contains code for time it takes for the value of a house to double
 *
 * @author Yajat Narayan
 */

public class HomeValue {

    /**
     * This method takes an input of the current price of home
     * and predicts how many years it will take for the house to double in value
     * given a appreciation rate.
     *
     * @param value    year of birth
     * @param apprRate day of birth
     * @return years it will take for the value to double
     */
    public static String homeAppreciation(double value, double apprRate) {
        double homeValue = value;
        int years = 0;
        while (homeValue < value * 2) {
            homeValue = homeValue * (1 + apprRate);
            years++;
        }
        return "It will take about " + years + " years to double in value.";
    }

    /**
     * This method intializes all the necessary paramenters and call the method getAgeInYears with them
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter home value:");
        double value = scan.nextDouble();
        System.out.print("Enter appreciation rate (3.9% enter as 0.039):");
        if (scan.hasNextDouble()) {
            double appr = scan.nextDouble();
            System.out.println(homeAppreciation(value, appr));

        } else {
            System.out.println("Unexpected value:unknown");
        }

    }

}

   
