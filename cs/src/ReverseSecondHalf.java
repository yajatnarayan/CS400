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
 * This class contains code for using two dates to determine the age of a person
 *
 * @author Yajat Narayan
 */
public class ReverseSecondHalf {

    /**
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int currNum;
        int i;
        int tmp;
        int listLength;

        listLength = scnr.nextInt();

        int[] listNums = new int[listLength];

        for (i = 0; i < listLength; i++) {
            currNum = scnr.nextInt();
            listNums[i] = currNum;
        }

        // Reverse listNums.

        int j = listLength - 1;

        for(i = (listLength/2); i< j; i++){
            int temp = listNums[j];
            listNums[j] = listNums[i];
            listNums[i] = temp;
            j--;
        }

        for (i = 0; i < listLength; ++i) {
            System.out.print(listNums[i] + " ");
        }
        System.out.println();
    }
}
