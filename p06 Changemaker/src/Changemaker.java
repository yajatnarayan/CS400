//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Changemaker
// Course:   CS 300 Spring 2023
//
// Author:   Yajat Narayan
// Email:    yjnarayan@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:            NA
// Partner Email:           NA
// Partner Lecturer's Name: NA
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   __ Write-up states that pair programming is allowed for this assignment.
//   __ We have both read and understand the course Pair Programming Policy.
//   __ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////



import java.util.Arrays;

/**
 * A utility class for counting change combinations and finding the minimum number of coins
 * required.
 */
public class Changemaker {

  /**
   * Counts the number of ways to make change for a given value using the provided denominations and
   * coins.
   *
   * @param denominations  An array of coin denominations.
   * @param coinsRemaining An array of the number of remaining coins for each denomination.
   * @param value          The target value to make change for.
   * @return The number of ways to make change for the target value using the provided denominations
   * and coins.
   */
  public static int count(int[] denominations, int[] coinsRemaining, int value) {
    if (value < 0) {
      return 0;
    }
    if (value == 0) {
      return 1;
    }

    int numWays = 0;

    for (int i = 0; i < denominations.length; i++) {
      if (coinsRemaining[i] > 0 && value >= denominations[i]) {
        coinsRemaining[i]--;
        numWays += count(denominations, coinsRemaining, value - denominations[i]);
        coinsRemaining[i]++;
      }
    }

    return numWays;
  }

  /**
   * Finds the minimum number of coins required to make change for a given value using the provided
   * denominations and coins.
   *
   * @param denominations  An array of coin denominations.
   * @param coinsRemaining An array of the number of remaining coins for each denomination.
   * @param value          The target value to make change for.
   * @return The minimum number of coins required to make change for the target value using the
   * provided denominations and coins.
   */
  public static int minCoins(int[] denominations, int[] coinsRemaining, int value) {
    if (value < 0) {
      return -1;
    }
    if (value == 0) {
      return 0;
    }

    int ways = -1;

    for (int i = 0; i < denominations.length; i++) {
      if (coinsRemaining[i] > 0 && value >= denominations[i]) {
        coinsRemaining[i]--;
        int temp = minCoins(denominations, coinsRemaining, value - denominations[i]) + 1;
        coinsRemaining[i]++;

        if (temp > 0 && (ways == -1 || temp < ways)) {
          ways = temp;
        }
      }
    }

    return ways;
  }

  /**
   * Adds the values of two arrays element-wise.
   *
   * @param array1 The first array.
   * @param array2 The second array.
   */
  public static int arraySum(int[] array) {
    return Arrays.stream(array).sum();
  }

  /**
   * Calculates the sum of the elements in an integer array.
   *
   * @param array The array of integers.
   * @return The sum of the elements in the input array.
   */
  public static int findTotal(int[] array) {
    return Arrays.stream(array).sum();
  }

  /**
   * Constructs an array representing the number of coins used for each denomination to make change
   * for the given value. The method finds the solution that uses the least number of coins
   * overall.
   *
   * @param denominations  An array of coin denominations.
   * @param coinsRemaining An array of the number of remaining coins for each denomination.
   * @param value          The target value to make change for.
   * @return An array representing the number of coins used for each denomination to make change for
   * the given value, or null if no solution is possible.
   */

  public static int[] makeChange(int[] denominations, int[] coinsRemaining, int value) {
    if (value == 0) {
      return new int[denominations.length];
    }

    int[] result = null;

    for (int i = 0; i < denominations.length; i++) {
      if (coinsRemaining[i] > 0 && value >= denominations[i]) {
        coinsRemaining[i]--;
        int[] temp = makeChange(denominations, coinsRemaining, value - denominations[i]);
        coinsRemaining[i]++;

        if (temp != null) {
          temp[i]++;
          if (result == null || arraySum(temp) < arraySum(result)) {
            result = temp;
          }
        }
      }
    }

    return result;
  }
}
