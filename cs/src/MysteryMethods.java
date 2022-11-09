///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           MysteryMethod
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//N/A

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

/**
 * This class contains some working mystery methods and a testing method demonstrating how to use
 * them.
 * The objective is to style (format, name and comment) these methods according to the assignment
 * and style guide.
 *
 * @author Jim Williams
 * @author Yajat Narayan
 */
public class MysteryMethods {

    /**
     * This main method simply calls the testing method.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        testMysteryMethods();
    }

    /**
     * fills an array of size size with random integers from range min to max.
     *
     * @param random an object from the Random class.
     * @param size   an integer used as the size of an array.
     * @param min    an integer used as the bounds for random number generator.
     * @param max    an integer used as the bounds for random number generator.
     * @return returns an array of size size, filled with integers bound from min to max.
     */
    public static int[] fillArrayWithRandomNums(Random random, int size, int min, int max) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(max - min + 1) + min;
        }
        return arr;
    }

    //returns non-numerical values it finds in a given string, one token at a time.

    /**
     * returns a non-numerical string token from a given string.
     *
     * @param scan is an object from the Scanner class.
     * @return returns a string which is recognized as a valid token consisting of non-numerical values.
     */
    public static String returnStringTokens(Scanner scan) {
        String str = null;
        if (scan != null) {
            while (scan.hasNextDouble()) {  //also true for ints
                scan.nextDouble();
            }
            if (scan.hasNext()) {
                str = scan.next();
            }
        }
        return str;
    }

    //counts the number of each letters in a given string.

    /**
     * counts the occurrence of each letter in the alphabet in a given string.
     *
     * @param a a string variable which will be parsed to check and count for letters.
     * @return an int array of length 26 where each index correlates to a letter, with values which reflect
     * the number of times each letter was used in the given string.
     */
    public static int[] countOccurrenceOfAlphabets(String a) {
        final int LETTERS_OF_THE_ALPHABET = 26;
        int[] nums = new int[LETTERS_OF_THE_ALPHABET];
        a = a.toLowerCase();
        for (int i = 0; i < a.length(); i++) {
            int num = a.charAt(i) - 'a';
            nums[num] += 1;
        }
        return nums;
    }

    //checks if words are palindromes

    /**
     * Checks if a given string is a palindrome
     *
     * @param s string which will be checked
     * @return boolean value reflecting whether a string is a palindrome.
     */
    public static boolean palindromeChecker(String s) {
        String returnString = "";
        for (int str = s.length() - 1; str >= 0; str--) {
            char word = s.charAt(str);
            returnString = returnString + word;
        }
        return returnString.equals(s);
    }

    /**
     * This contains a collection of testing methods for the methods in this class.
     */
    public static void testMysteryMethods() {
        boolean error = false;

        {
            final int SEED = 12463;
            Random rand = new Random(SEED);

            int[] expected = {10, 12, 11, 14};
            int[] actual = fillArrayWithRandomNums(rand, 4, 10, 15);
            if (!Arrays.equals(expected, actual)) {
                error = true;
                System.out.println("1) expected: " + Arrays.toString(expected) + ", actual: "
                        + Arrays.toString(actual));
            }
        }

        {
            Scanner scnr = new Scanner(" 19.26 acorn 29 found 42");
            String expected = "acorn";
            String actual = returnStringTokens(scnr);
            if (!actual.equals(expected)) {
                error = true;
                System.out.println("2a) expected: " + expected + ", actual: " + actual);
            }

            expected = "found";
            actual = returnStringTokens(scnr);
            if (!actual.equals(expected)) {
                error = true;
                System.out.println("2b) expected: " + expected + ", actual: " + actual);
            }

            expected = null;
            actual = returnStringTokens(scnr);
            if (actual != expected) {
                error = true;
                System.out.println("2c) expected: " + expected + ", actual: " + actual);
            }
        }

        {
            int[] expected = {4, 3, 2, 1, 5, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 0, 0, 1};
            int[] actual = countOccurrenceOfAlphabets("aaaabbbccdeeeeeggz");
            if (!Arrays.equals(actual, expected)) {
                error = true;
                System.out.println("3a) expected: " + Arrays.toString(expected) + ", actual: "
                        + Arrays.toString(actual));
            }

            expected = new int[]{3, 0, 3, 1, 2, 1, 1, 0, 7, 0, 0, 3, 0, 0, 2, 2, 0, 2,
                    3, 1, 2, 0, 0, 1, 0, 0};
            actual = countOccurrenceOfAlphabets("supercalifragilisticexpialidocious");
            if (!Arrays.equals(actual, expected)) {
                error = true;
                System.out.println("3b) expected: " + Arrays.toString(expected) + ", actual: "
                        + Arrays.toString(actual));
            }
        }

        {
            boolean expected = true;
            boolean actual = palindromeChecker("radar");
            if (actual != expected) {
                error = true;
                System.out.println("3a) expected: " + expected + ", actual: " + actual);
            }

            expected = false;
            actual = palindromeChecker("story");
            if (actual != expected) {
                error = true;
                System.out.println("3b) expected: " + expected + ", actual: " + actual);
            }
        }

        if (error) {
            System.out.println("testMysteryMethods failed");
        } else {
            System.out.println("testMysteryMethods passed");
        }
    }
}
