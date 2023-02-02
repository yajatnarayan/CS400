//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    UrgentCareAdmissionsTester
// Course:   CS 300 Spring 2023
//
// Author:   Yajat Narayan
// Email:    yjnarayan@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:            none
// Partner Email:           none
// Partner Lecturer's Name: none
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   ___ Write-up states that pair programming is allowed for this assignment.
//   ___ We have both read and understand the course Pair Programming Policy.
//   ___ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////

import java.util.Arrays; // consider using Arrays.deepEquals() to test the contents of a 2D array

/**
 * This class tests the UrgentCareAdmissions class which simulates the admission process for an
 * urgent care facility.
 */
public class UrgentCareAdmissionsTester {

  /**
   * This test method is provided for you in its entirety, to give you a model for the rest of this
   * class. This method tests the getAdmissionIndex() method on a non-empty, non-full array of
   * patient records which we create and maintain here.
   * <p>
   * This method tests three scenarios:
   * <p>
   * 1. Adding a patient with a HIGHER triage priority than any currently present in the array. To
   * do this, we create an array with no RED priority patients and get the index to add a RED
   * priority patient. We expect this to be 0, so if we get any other value, the test fails.
   * <p>
   * 2. Adding a patient with a LOWER triage priority than any currently present in the array. To do
   * this, we create an array with no GREEN priority patients and get the index to add a GREEN
   * priority patient. We expect this to be the current size of the oversize array, so if we get any
   * other value, the test fails.
   * <p>
   * 3. Adding a patient with the SAME triage priority as existing patients. New patients at the
   * same priority should be added AFTER any existing patients. We test this for all three triage
   * levels on an array containing patients at all three levels.
   *
   * @return true if and only if all test scenarios pass, false otherwise
   * @author hobbes
   */
  public static boolean testGetIndex() {

    // The non-empty, non-full oversize arrays to use in this test.
    // Note that we're using the UrgentCareAdmissions named constants to create these test records,
    // rather than their corresponding literal int values.
    // This way if the numbers were to change in UrgentCareAdmissions, our test will still be valid.
    int[][] patientsListAllLevels =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, null, null, null};
    int allLevelsSize = 5;

    int[][] patientsListOnlyYellow = new int[][] {{21801, 2, UrgentCareAdmissions.YELLOW},
        {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW}, null,
        null, null, null, null};
    int onlyYellowSize = 3;

    // scenario 1: add a patient with a higher priority than any existing patient
    {
      int expected = 0;
      int actual =
          UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.RED, patientsListOnlyYellow,
              onlyYellowSize);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }

    // scenario 2: add a patient with a lower priority than any existing patient
    {
      int expected = onlyYellowSize;
      int actual =
          UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.GREEN, patientsListOnlyYellow,
              onlyYellowSize);
      if (expected != actual) {
        System.out.println(actual + " 2");
        return false;
      }
    }

    // scenario 3: verify that a patient with the same priority as existing patients gets
    // added after all of those patients
    {
      int expected = 1;
      int actual =
          UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.RED, patientsListAllLevels,
              allLevelsSize);
      if (expected != actual) {
        System.out.println(actual + " 3");
        return false;
      }

      expected = 4;
      actual =
          UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.YELLOW, patientsListAllLevels,
              allLevelsSize);
      if (expected != actual)
        return false;

      expected = allLevelsSize;
      actual =
          UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.GREEN, patientsListAllLevels,
              allLevelsSize);
      if (expected != actual)
        return false;
    }

    // and finally, verify that the arrays were not changed at all
    {
      int[][] allLevelsCopy = new int[][] {{32702, 3, UrgentCareAdmissions.RED},
          {21801, 2, UrgentCareAdmissions.YELLOW}, {22002, 4, UrgentCareAdmissions.YELLOW},
          {11901, 5, UrgentCareAdmissions.YELLOW}, {31501, 1, UrgentCareAdmissions.GREEN}, null,
          null, null};
      if (!Arrays.deepEquals(patientsListAllLevels, allLevelsCopy))
        return false;

      int[][] onlyYellowCopy = new int[][] {{21801, 2, UrgentCareAdmissions.YELLOW},
          {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW}, null,
          null, null, null, null};
      return Arrays.deepEquals(patientsListOnlyYellow, onlyYellowCopy);
    }
  }

  // Tests the behavior of the addPatient method using a non-empty, non-full array. Each test
  // should verify that the returned size is as expected and that the array has been updated
  // (or not) appropriately

  /**
   * This method tests the functionality of the `addPatient` method.
   * <p>
   * Three scenarios are tested:
   * <p>
   * 1. Adding a patient to the end of the patients list.
   * <p>
   * 2. Adding a patient to the middle of the patients list.
   * <p>
   * 3. Adding a patient using an invalid (out-of-bounds) index.
   *
   * @return true if all test scenarios pass, false otherwise
   */
  public static boolean testAddPatient() {

    int[][] patientsListAllLevels =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, null, null, null};
    int allLevelsSize = 5;

    int[][] patientsListOnlyYellow = new int[][] {{21801, 2, UrgentCareAdmissions.YELLOW},
        {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW}, null,
        null, null, null, null};
    int onlyYellowSize = 3;

    int[] patientRecord = {21352, 6, UrgentCareAdmissions.YELLOW};

    // (1) add a patient to the END of the patientsList
    {
      int expected = 4;
      int actual = UrgentCareAdmissions.addPatient(patientRecord, 3, patientsListOnlyYellow, 3);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }

    // (2) add a patient to the MIDDLE of the patientsList

    {
      int expected = 6;
      int actual = UrgentCareAdmissions.addPatient(patientRecord, 3, patientsListAllLevels, 5);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }

    // (3) add a patient using an invalid (out-of-bounds) index
    {
      int expected = 5;
      int actual = UrgentCareAdmissions.addPatient(patientRecord, 123124, patientsListAllLevels, 5);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }

    return true;
  }

  // Tests the behavior of the removeNextPatient method using a non-empty, non-full array. Each
  // test should verify that the returned size is as expected and that the array has been updated
  // (or not) appropriately

  /**
   * This method tests the functionality of the `removePatient` method.
   * <p>
   * Three scenarios are tested:
   * <p>
   * 1. Removing a patient from a patientsList containing more than one record
   * <p>
   * 2. Removing a patient from a patientsList containing only one record
   *
   * @return true if all test scenarios pass, false otherwise
   */
  public static boolean testRemovePatient() {
    int[][] patientsListAllLevels =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, null, null, null};
    int allLevelsSize = 5;

    int[][] patientsListAllLevel =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, null, null, null, null, null, null,
            null};
    int allLevelSize = 1;

    // (1) remove a patient from a patientsList containing more than one record
    {
      int expected = 4;
      int actual = UrgentCareAdmissions.removeNextPatient(patientsListAllLevels, 5);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }
    }
    // (2) remove a patient from a patientsList containing only one record
    {
      int expected = 0;
      int actual = UrgentCareAdmissions.removeNextPatient(patientsListAllLevel, 1);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }
    }
    return true;
  }

  /**
   * This method tests the functionality of the `addPatient` method.
   * <p>
   * Three scenarios are tested:
   * <p>
   * 1. Looking for a patient at the end of the list
   * <p>
   * 2. Looking for a patient in the middle of the list
   * <p>
   * 3. Looking for a patient not present in the list
   *
   * @return true if all test scenarios pass, false otherwise
   */

  // Tests the behavior of the getPatientIndex method using a non-empty, non-full array.
  public static boolean testGetPatientIndex() {
    int[][] patientsListAllLevels =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, {31931, 6, UrgentCareAdmissions.GREEN},
            {31521, 7, UrgentCareAdmissions.GREEN}, {31561, 8, UrgentCareAdmissions.GREEN}};
    int allLevelsSize = 8;

    // (1) look for a patient at the end of the list
    {
      int expected = 7;
      int actual = UrgentCareAdmissions.getPatientIndex(31561, patientsListAllLevels, 8);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }
    }
    // (2) look for a patient in the middle of the list
    {
      int expected = 4;
      int actual = UrgentCareAdmissions.getPatientIndex(31501, patientsListAllLevels, 8);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }
    }
    // (3) look for a patient not present in the list
    {
      int expected = -1;
      int actual = UrgentCareAdmissions.getPatientIndex(615211, patientsListAllLevels, 8);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }
    }
    return true;
  }


  /**
   * This method tests the functionality of the `addPatient` method.
   * <p>
   * Three scenarios are tested:
   * <p>
   * 1. Call the method on a patientsList with only one patient
   * <p>
   * 2. Call the method on a patientsList with at least three patients
   * <p>
   * 3. Looking for a patient not present in the list
   *
   * @return true if all test scenarios pass, false otherwise
   */

  // Tests the getLongestWaitingPatientIndex method using a non-empty, non-full array. When
  // designing these tests, recall that arrivalOrder values will all be unique!
  public static boolean testLongestWaitingPatient() {
    int[][] patientsListAllLevels =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, {31931, 6, UrgentCareAdmissions.GREEN},
            {31521, 7, UrgentCareAdmissions.GREEN}, {31561, 8, UrgentCareAdmissions.GREEN}};
    int allLevelsSize = 8;

    int[][] patientsListAllLevel =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, null, null, null, null, null, null,
            null};
    int allLevelSize = 1;
    // (1) call the method on a patientsList with only one patient

    {
      int expected = 0;
      int actual = UrgentCareAdmissions.getLongestWaitingPatientIndex(patientsListAllLevel, 1);
      if (expected != actual) {
        System.out.println(actual + "2");
        return false;
      }
    }

    // (2) call the method on a patientsList with at least three patients

    {
      int expected = 4;
      int actual = UrgentCareAdmissions.getLongestWaitingPatientIndex(patientsListAllLevels, 8);
      if (expected != actual) {
        System.out.println(actual + "!");
        return false;
      }
    }
    return true;
  }

  /**
   * This method tests the functionality of the `addPatient` method.
   * <p>
   * Three scenarios are tested:
   * <p>
   * 1. Looking for a patient at the end of the list
   * <p>
   * 2. Looking for a patient in the middle of the list
   * <p>
   * 3. Looking for a patient not present in the list
   *
   * @return true if all test scenarios pass, false otherwise
   */


  // Tests the edge case behavior of the UrgentCareAdmissions methods using empty and full arrays
  public static boolean testEmptyAndFullArrays() {
    int[][] full =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, {31931, 6, UrgentCareAdmissions.GREEN},
            {31521, 7, UrgentCareAdmissions.GREEN}, {31561, 8, UrgentCareAdmissions.GREEN}};
    int fulls = 8;

    int[][] empty = new int[][] {null, null, null, null, null, null, null, null};
    int emptys = 0;

    int[] patientRecord = {21352, 6, UrgentCareAdmissions.YELLOW};

    // (1) test getAdmissionIndex using an empty patientsList array and any triage level
    {
      int expected = 0;
      int actual = UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.RED, empty, emptys);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }
    // (2) test getAdmissionIndex using a full patientsList array and any triage level
    {
      int expected = -1;
      int actual = UrgentCareAdmissions.getAdmissionIndex(UrgentCareAdmissions.RED, full, fulls);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }
    // (3) test addPatient using a full patientsList array
    {
      int expected = fulls;
      int actual = UrgentCareAdmissions.addPatient(patientRecord, 4, full, fulls);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }
    // (4) test removeNextPatient using an empty patientsList array
    {
      int expected = emptys;
      int actual = UrgentCareAdmissions.removeNextPatient(empty, emptys);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }
    // (5) test getPatientIndex using an empty patientsList array

    {
      int expected = -1;
      int actual = UrgentCareAdmissions.getPatientIndex(12312, empty, 0);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }

    // (6) test getLongestWaitingPatientIndex using an empty patientsList array
    {
      int expected = -1;
      int actual = UrgentCareAdmissions.getLongestWaitingPatientIndex(empty, 0);
      if (expected != actual) {
        System.out.println(actual);
        return false;
      }

    }

    return true;
  }

  /**
   * This method tests the functionality of the `addPatient` method.
   * <p>
   * Three scenarios are tested:
   * <p>
   * 1. Looking for a patient at the end of the list
   * <p>
   * 2. Looking for a patient in the middle of the list
   * <p>
   * 3. Looking for a patient not present in the list
   *
   * @return true if all test scenarios pass, false otherwise
   */

  // Tests the getSummary method using arrays in various states
  public static boolean testGetSummary() {
    int[][] full =
        new int[][] {{32702, 3, UrgentCareAdmissions.RED}, {21801, 2, UrgentCareAdmissions.YELLOW},
            {22002, 4, UrgentCareAdmissions.YELLOW}, {11901, 5, UrgentCareAdmissions.YELLOW},
            {31501, 1, UrgentCareAdmissions.GREEN}, {31931, 6, UrgentCareAdmissions.GREEN},
            {31521, 7, UrgentCareAdmissions.GREEN}, {31561, 8, UrgentCareAdmissions.GREEN}};
    int fulls = 8;

    int[][] test = new int[][] {{32702, 3, UrgentCareAdmissions.YELLOW},
        {21801, 2, UrgentCareAdmissions.YELLOW}, {22002, 4, UrgentCareAdmissions.YELLOW},
        {11901, 5, UrgentCareAdmissions.YELLOW}, {31501, 1, UrgentCareAdmissions.YELLOW},
        {31931, 6, UrgentCareAdmissions.YELLOW}, {31521, 7, UrgentCareAdmissions.YELLOW},
        {31561, 8, UrgentCareAdmissions.YELLOW}};
    int tests = 8;

    int[][] empty = new int[][] {null, null, null, null, null, null, null, null};
    int emptys = 0;
    // (1) test getSummary using an empty patientsList

    {
      String expected =
          "Total number of patients: " + 0 + "\n" + "RED: " + 0 + "\n" + "YELLOW: " + 0 + "\n" + "GREEN: " + 0;
      String actual = UrgentCareAdmissions.getSummary(empty, 0);
      if (!expected.equals(actual)) {
        System.out.println(actual + " !");
        return false;
      }

    }

    // (2) test getSummary using a patientsList with multiple patients at a single triage level
    {
      String expected =
          "Total number of patients: " + 8 + "\n" + "RED: " + 0 + "\n" + "YELLOW: " + 8 + "\n" + "GREEN: " + 0;
      String actual = UrgentCareAdmissions.getSummary(test, tests);
      if (!expected.equals(actual)) {
        System.out.println(actual + " 1");
        return false;
      }

    }
    // (3) test getSummary using a patientsList with patients at all triage levels

    {
      String expected =
          "Total number of patients: " + 8 + "\n" + "RED: " + 1 + "\n" + "YELLOW: " + 3 + "\n" + "GREEN: " + 4;
      String actual = UrgentCareAdmissions.getSummary(full, fulls);
      if (!expected.equals(actual)) {
        System.out.println(actual);
        return false;
      }

    }
    return true;
  }

  /**
   * Runs each of the tester methods and displays their result
   *
   * @param args
   */
  public static void main(String[] args) {
    System.out.println("get index: " + testGetIndex());
    System.out.println("add patient: " + testAddPatient());
    System.out.println("remove patient: " + testRemovePatient());
    System.out.println("get patient: " + testGetPatientIndex());
    System.out.println("longest wait: " + testLongestWaitingPatient());
    System.out.println("empty/full: " + testEmptyAndFullArrays());
    System.out.println("get summary: " + testGetSummary());

  }

}
