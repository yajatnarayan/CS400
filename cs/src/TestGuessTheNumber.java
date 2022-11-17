///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           TestGuessTheNumber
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
 * This contains testing methods for the InputMethods class.
 *
 * @author Jim Williams
 * @author Yajat Narayan
 */
public class TestGuessTheNumber {

    /**
     * This main method runs the selected tests.  Comment out a test if you don't want it to run.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        testRenameMe();
    }

    /**
     * Tests that the verifyGuess method handles all the cases described in its method header
     * comment.
     */
    private static void testRenameMe() {
        boolean error = false;

        //test 1, a happy path case (valid input) "25\n" with min 2 and max 50 should result in
        // 25 being returned.
        { 

            //simulates a user typing 25 then Enter. Do Not use System.in within test cases.
            Scanner input = new Scanner("25\n");

            //the value expected to be returned by the method for this test case.
            int expected = 25;
            int actual = GuessTheNumber.verifyGuess(input, "Enter a number between 2 and 50:",
                    2, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }
        }

        {  //test 2, -1 is returned when no input is no scanner object is provided
            int expected = -1;
            int actual = GuessTheNumber.verifyGuess(null, "Enter a number between 2 and 50:",
                    2, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }
        }

        { //test 3, -2 is returned when the minimum bound (minBound) is less than 0
            Scanner input = new Scanner("25\n");

            int expected = -2;
            int actual = GuessTheNumber.verifyGuess(input, "Enter a number between 2 and 50:",
                    -1, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }
        }

        { //test 4, -3 is returned when the min bound (minBound) is greater than the max bounds (maxBound)
            Scanner input = new Scanner("25\n");

            int expected = -3;
            int actual = GuessTheNumber.verifyGuess(input, "Enter a number between 2 and 50:",
                    53, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }

        }

        { //test 5, -4 is returned when the guess made by the player is greater than the max bounds (maxBound)
            Scanner input = new Scanner("70\n");

            int expected = -4;
            int actual = GuessTheNumber.verifyGuess(input, "Enter a number between 2 and 50:",
                    2, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }


        }

        { //test 6, -5 is returned when the guess made by the player is less than the min bound (minBound)
            Scanner input = new Scanner("0\n");

            int expected = -5;
            int actual = GuessTheNumber.verifyGuess(input, "Enter a number between 2 and 50:",
                    2, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }


        }

        { //test 7, -6 is returned when the player does not make a guess
            Scanner input = new Scanner("\n");

            int expected = -6;
            int actual = GuessTheNumber.verifyGuess(input, "Enter a number between 2 and 50:",
                    2, 50);

            //if the actual value returned doesn't equal the expected then this is an error.
            if (actual != expected) {
                error = true;
                System.out.println("testRenameMe 1) Expected " + expected + ", a valid value to " +
                        "be returned instead of " + actual);
            }


        }

        if (error) {
            System.out.println("\ntestRenameMe failed");
        } else {
            System.out.println("\ntestRenameMe passed; it is expected that the prompt is output");
        }
    }
}
