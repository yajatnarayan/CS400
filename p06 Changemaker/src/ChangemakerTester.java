//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    ChangemakerTester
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
 * A class to test the functionality of the Changemaker utility class.
 */
public class ChangemakerTester {

  /**
   * Tests base cases for the count method in Changemaker class.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testCountBase() {
    int[] denominations = new int[] {1, 5, 10, 25};
    int[] coins = new int[] {0, 0, 0, 10};

    int test = Changemaker.count(denominations, coins, -1);
    int expected = 0;

    if (test != expected) {
      return false;
    }

    test = Changemaker.count(denominations, coins, 26);
    expected = 0;

    if (test != expected) {
      return false;
    }

    test = Changemaker.count(denominations, coins, 0);
    expected = 1;

    if (test != expected) {
      return false;
    }

    return true;
  }

  /**
   * Tests recursive cases for the count method in Changemaker class.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testCountRecursive() {
    int[] denominations = new int[] {1, 5, 10, 25};
    int[] coins = new int[] {1, 1, 1, 1};

    int test = Changemaker.count(denominations, coins, 36);
    int expected = 6;

    if (test != expected) {
      return false;
    }

    denominations = new int[] {2, 5, 7, 10};
    coins = new int[] {1, 1, 1, 1};

    test = Changemaker.count(denominations, coins, 12);
    expected = 4;

    if (test != expected) {
      return false;
    }

    denominations = new int[] {1, 5, 6, 9};
    coins = new int[] {2, 1, 1, 1};

    test = Changemaker.count(denominations, coins, 11);
    expected = 5;

    if (test != expected) {
      return false;
    }

    return true;
  }

  /**
   * Tests base cases for the minCoins method in Changemaker class.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testMinCoinsBase() {
    int[] denominations = new int[] {1, 5, 10, 25};
    int[] coins = new int[] {0, 0, 0, 10};

    int test = Changemaker.minCoins(denominations, coins, -1);
    int expected = -1;

    if (test != expected) {
      return false;
    }

    test = Changemaker.minCoins(denominations, coins, 26);
    expected = -1;

    if (test != expected) {
      return false;
    }

    test = Changemaker.minCoins(denominations, coins, 0);
    expected = 0;

    if (test != expected) {
      return false;
    }

    return true;
  }

  /**
   * Tests recursive cases for the minCoins method in Changemaker class.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testMinCoinsRecursive() {
    int[] denominations = new int[] {1, 5, 10, 25};
    int[] coins = new int[] {1, 1, 1, 1};

    int test = Changemaker.minCoins(denominations, coins, 36);
    int expected = 3;

    if (test != expected) {
      return false;
    }

    denominations = new int[] {2, 5, 7, 10};
    coins = new int[] {1, 1, 1, 1};

    test = Changemaker.minCoins(denominations, coins, 12);
    expected = 2;

    if (test != expected) {
      return false;
    }

    denominations = new int[] {1, 5, 6, 9};
    coins = new int[] {2, 1, 1, 1};

    test = Changemaker.minCoins(denominations, coins, 11);
    expected = 2;

    if (test != expected) {
      return false;
    }

    return true;
  }

  /**
   * Tests base cases for the makeChange method in Changemaker class.
   *
   * @return true if all test cases pass, false otherwise.
   */

  public static boolean testMakeChangeBase() {
    int[] denominations = new int[] {1, 5, 10, 25};
    int[] coins = new int[] {0, 0, 0, 10};

    int[] test = Changemaker.makeChange(denominations, coins, -1);
    Integer expected = null;

    if (test != null) {
      return false;
    }

    test = Changemaker.makeChange(denominations, coins, 26);
    expected = null;

    if (test != null) {
      return false;
    }

    test = Changemaker.makeChange(denominations, coins, 0);
    int[] expecteds = {0, 0, 0, 0};

    if (!Arrays.equals(test, expecteds)) {
      return false;
    }
    return true;
  }

  /**
   * Tests recursive cases for the makeChange method in Changemaker class.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testMakeChangeRecursive() {
    boolean works = true;
    int[] denominations = new int[] {1, 5, 10, 25};
    int[] coins = new int[] {1, 1, 1, 1};

    int[] test = Changemaker.makeChange(denominations, coins, 31);
    int[] expected = {1, 1, 0, 1};

    if (!Arrays.equals(test, expected)) {
      return false;
    }

    denominations = new int[] {2, 5, 7, 10};
    coins = new int[] {1, 1, 1, 1};

    test = Changemaker.makeChange(denominations, coins, 12);

    if (Arrays.equals(test, new int[] {1, 0, 0, 1}) || Arrays.equals(test,
        new int[] {0, 1, 1, 0})) {
      works = true;
    } else {
      return false;
    }

    denominations = new int[] {1, 5, 6, 9};
    coins = new int[] {2, 1, 1, 1};

    test = Changemaker.makeChange(denominations, coins, 11);
    expected = new int[] {0, 1, 1, 0};

    if (!Arrays.equals(test, expected)) {
      return false;
    }

    return works;
  }

  /**
   * main runs all test cases.
   *
   * @param args
   */
  public static void main(String[] args) {
    System.out.println("testCountBase(): " + (testCountBase() ? "pass" : "X"));
    System.out.println("testCountRecursive(): " + (testCountRecursive() ? "pass" : "X"));
    System.out.println("testMinCoinsBase(): " + (testMinCoinsBase() ? "pass" : "X"));
    System.out.println("testMinCoinsRecursive(): " + (testMinCoinsRecursive() ? "pass" : "X"));
    System.out.println("testMakeChangeBase(): " + (testMakeChangeBase() ? "pass" : "X"));
    System.out.println("testMinCoinsRecursive(): " + (testMakeChangeRecursive() ? "pass" : "X"));
  }
}
