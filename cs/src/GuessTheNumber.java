///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           GuessTheNumber
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//N/A

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.util.Random;
import java.util.Scanner;

/**
 * This class contains the code for a game where a user has
 * to guess a randomly generated number
 *
 * @author Yajat Narayan
 */
public class GuessTheNumber {

    /**
     * This is a guess the number game that uses the method above for user input.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner input = new Scanner(System.in);
        final int LOW_BOUND = 1;
        final int HIGH_BOUND = 100;
        int hiddenNum = rand.nextInt(HIGH_BOUND - LOW_BOUND + 1) + LOW_BOUND;
        int guessCount = 0;
        int guessedNum;

        do {
            guessedNum = verifyGuess(input,
                    "Enter a number between " + LOW_BOUND + " and " + HIGH_BOUND + ": ",
                    LOW_BOUND, HIGH_BOUND);
            guessCount++;
            if (guessedNum >= LOW_BOUND && guessedNum <= HIGH_BOUND) {
                if (guessedNum < hiddenNum) {
                    System.out.println("This guess is too low.");
                } else if (guessedNum > hiddenNum) {
                    System.out.println("This guess is too high.");
                } else {
                    System.out.println("This guess is correct.");
                }
            } else {
                System.out.println("This guess is invalid.");
            }
        } while (guessedNum != hiddenNum);

        System.out.print("You won in " + guessCount + " attempts!");
        input.close();
    }

    /** This method uses the scanner class to take an input and determine
     * whether it is a valid guess given minBound and maxBound
     *
     * @param scan object from the scanner class
     * @param message a string variable containing a message that will be used
     * @param minBound a low bound for the guesses the player can make
     * @param maxBound a high bound for the guesses the player can make
     * @return returns an integer if the player made a valid guess
     */
    public static int verifyGuess(Scanner scan, String message, int minBound, int maxBound) {
        if (scan == null) {
            return -1;
        } else if (minBound < 0) {
            return -2;
        } else if (minBound > maxBound) {
            return -3;
        }
        int guess = -6;
        System.out.println(message);
        if (scan.hasNextInt()) {
            guess = scan.nextInt();
            scan.nextLine(); //read and ignore the rest of the line
            if (guess > maxBound) {
                return -4;
            } else if (guess < minBound) {
                return -5;
            }
        } else {
            scan.nextLine(); //read and ignore the token that isn't an integer
        }
        return guess;
    }
}
