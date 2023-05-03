//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    PriorityCareTester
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
import java.util.NoSuchElementException;

/**
 * This is a Utility class which contains tester methods to ensure the correctness of the
 * implementation of the main operations defined in cs300 spring 2023 p10 Priority Care.
 *
 */
public class PriorityCareTester {

  /**
   * Tests whether compareTo() method implemented in PatientRecord returns a positive integer when a
   * higher triage level is compared to a lower triage level, regardless of patient order of
   * arrival. Similarly, this method tests whether compareTo() method implemented in PatientRecord
   * returns a negative integer when a lower triage level is compared to a higher triage level,
   * regardless of patient order of arival.
   * 
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   *         detected
   * @see PatientRecord#compareTo(PatientRecord)
   */
  public static boolean testPatientRecordCompareToDifferentTriage() {
    PatientRecord.resetCounter();
    PatientRecord redPatient1 = new PatientRecord('F', 9, TriageLevel.RED);
    PatientRecord redPatient2 = new PatientRecord('M', 31, TriageLevel.RED);
    PatientRecord yellowPatient1 = new PatientRecord('M', 35, TriageLevel.YELLOW);
    PatientRecord yellowPatient2 = new PatientRecord('F', 73, TriageLevel.YELLOW);
    PatientRecord greenPatient1 = new PatientRecord('F', 13, TriageLevel.GREEN);
    PatientRecord greenPatient2 = new PatientRecord('F', 56, TriageLevel.GREEN);

    // Test cases for different triage levels
    if (redPatient1.compareTo(yellowPatient1) >= 0) {
      return false;
    }
    if (redPatient2.compareTo(greenPatient1) >= 0) {
      return false;
    }
    if (yellowPatient1.compareTo(greenPatient2) >= 0) {
      return false;
    }
    if (greenPatient1.compareTo(redPatient1) <= 0) {
      return false;
    }
    if (greenPatient2.compareTo(yellowPatient2) <= 0) {
      return false;
    }
    if (yellowPatient1.compareTo(redPatient2) <= 0) {
      return false;
    }

    return true;
  }

  /**
   * Tests whether patients in the same triage level are compared based on their order of arrival.
   * Patients of the same triage level with a lower arrival number compared to patients with a
   * higher arrival number should return a negative integer. The reverse situation should return a
   * positive integer.
   * 
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   *         detected
   * @see PatientRecord#compareTo(PatientRecord)
   */
  public static boolean testPatientRecordCompareToSameTriageDifferentArrival() {
    PatientRecord.resetCounter();
    
    PatientRecord redPatient1 = new PatientRecord('F', 9, TriageLevel.RED);
    PatientRecord redPatient2 = new PatientRecord('M', 31, TriageLevel.RED);
    PatientRecord yellowPatient1 = new PatientRecord('M', 35, TriageLevel.YELLOW);
    PatientRecord yellowPatient2 = new PatientRecord('F', 73, TriageLevel.YELLOW);
    PatientRecord greenPatient1 = new PatientRecord('F', 13, TriageLevel.GREEN);
    PatientRecord greenPatient2 = new PatientRecord('F', 56, TriageLevel.GREEN);


    if (redPatient1.compareTo(redPatient2) >= 0) {
      return false;
    }
    if (redPatient2.compareTo(redPatient1) <= 0) {
      return false;
    }
    if (yellowPatient1.compareTo(yellowPatient2) >= 0) {
      return false;
    }
    if (yellowPatient2.compareTo(yellowPatient1) <= 0) {
      return false;
    }
    if (greenPatient1.compareTo(greenPatient2) >= 0) {
      return false;
    }
    if (greenPatient2.compareTo(greenPatient1) <= 0) {
      return false;
    }

    return true;
  }

  /**
   * Tests whether patients in the same triage level and with the same order of arrival are equal
   * (compareTo should return 0). Even though this case will not be possible in your priority queue,
   * it is required for testing the full functionality of the compareTo() method. Hint: you will
   * need to use the resetCounter() to create equivalent PatientRecords.
   * 
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   *         detected
   * @see PatientRecord#compareTo(PatientRecord)
   */
  public static boolean testPatientRecordCompareToSameTriageSameArrival() {
    PatientRecord.resetCounter();

    PatientRecord redPatient1 = new PatientRecord('F', 9, TriageLevel.RED);
    PatientRecord.resetCounter();

    PatientRecord redPatient2 = new PatientRecord('M', 31, TriageLevel.RED);
    PatientRecord.resetCounter();

    PatientRecord yellowPatient1 = new PatientRecord('M', 35, TriageLevel.YELLOW);
    PatientRecord.resetCounter();

    PatientRecord yellowPatient2 = new PatientRecord('F', 73, TriageLevel.YELLOW);
    PatientRecord.resetCounter();

    PatientRecord greenPatient1 = new PatientRecord('F', 13, TriageLevel.GREEN);
    PatientRecord.resetCounter();

    PatientRecord greenPatient2 = new PatientRecord('F', 56, TriageLevel.GREEN);

    // Test cases for the same triage level and the same order of arrival
    if (redPatient1.compareTo(redPatient2) != 0) {
      return false;
    }
    if (yellowPatient1.compareTo(yellowPatient2) != 0) {
      return false;
    }
    if (greenPatient1.compareTo(greenPatient2) != 0) {
      return false;
    }

    return true;
  }

  /**
   * Tests the functionality of the constructor for PriorityCareAdmissions Should implement at least
   * the following tests: 
   *
   * - Calling the PriorityCareAdmissions with an invalid capacity should throw an
   * IllegalArgumentException 
   * - Calling the PriorityCareAdmissions with a valid capacity should not throw any errors, and
   * should result in a new PriorityCareAdmissions which is empty, has size 0, a capacity equal to
   * the capacity that was passed as a parameter.
   *
   * @return true if the constructor of PriorityCareAdmissions functions properly, false otherwise
   * @see PriorityCareAdmissions#PriorityCareAdmissions(int)
   */
  public static boolean testConstructor() {
    try {
      PriorityCareAdmissions invalidCapacityAdmissions = new PriorityCareAdmissions(-1);
      return false; // Should throw IllegalArgumentException and not reach this line
    } catch (IllegalArgumentException e) {
      // Expected behavior
    }

    // Test for valid capacity
    try {
      int validCapacity = 10;
      PriorityCareAdmissions validCapacityAdmissions = new PriorityCareAdmissions(validCapacity);
      if (validCapacityAdmissions.isEmpty() &&
          validCapacityAdmissions.size() == 0 &&
          validCapacityAdmissions.capacity() == validCapacity) {
        return true;
      } else {
        return false;
      }
    } catch (Exception e) {
      return false;
    }
  }


  /**
   * Tests the functionality of peek() method by calling peek on an empty queue and verifying it
   * throws a NoSuchElementException.
   * 
   * @return true if PriorityCareAdmissions.peek() exhibits expected behavior, false otherwise.
   */
  public static boolean testPeekEmpty() {
    PriorityCareAdmissions emptyAdmissions = new PriorityCareAdmissions(10);

    try {
      emptyAdmissions.peek();
      return false; // Should throw NoSuchElementException and not reach this line
    } catch (NoSuchElementException e) {
      // Expected behavior
      return true;
    } catch (Exception e) {
      // Unexpected exception
      return false;
    }
  }

  /**
   * Tests the functionality of peek() method by calling peek on a non-empty queue and verifying it
   * 1) returns the PatientRecord having the highest priority (the minimum) and 2) does not remove
   * the PatientRecord from the queue.
   * 
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   *         detected
   */
  public static boolean testPeekNonEmpty() {
    PriorityCareAdmissions nonEmptyAdmissions = new PriorityCareAdmissions(10);

    PatientRecord patient1 = new PatientRecord('F', 30, TriageLevel.GREEN);
    PatientRecord patient2 = new PatientRecord('M', 40, TriageLevel.RED);
    PatientRecord patient3 = new PatientRecord('F', 50, TriageLevel.YELLOW);

    nonEmptyAdmissions.addPatient(patient1);
    nonEmptyAdmissions.addPatient(patient2);
    nonEmptyAdmissions.addPatient(patient3);

    PatientRecord peekedPatient = nonEmptyAdmissions.peek();

    if (peekedPatient != patient2) {
      return false; // Incorrect PatientRecord returned
    }

    PatientRecord peekedPatientAgain = nonEmptyAdmissions.peek();
    if (peekedPatientAgain != patient2) {
      return false; // PatientRecord should not be removed from the queue
    }

    return true;
  }

  /**
   * Tests the functionality of addPatient() method by calling addPatient() on an empty queue and
   * ensuring the method 1) adds the PatientRecord and 2) increments the size.
   * 
   * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false
   *         otherwise.
   */
  public static boolean testAddPatientEmpty() {
    PriorityCareAdmissions emptyAdmissions = new PriorityCareAdmissions(10);
    PatientRecord patient1 = new PatientRecord('F', 30, TriageLevel.GREEN);

    if (emptyAdmissions.size() != 0) {
      return false; // The queue should be initially empty
    }

    emptyAdmissions.addPatient(patient1);

    if (emptyAdmissions.size() != 1) {
      return false; // The size should be incremented to 1
    }

    PatientRecord peekedPatient = emptyAdmissions.peek();
    if (peekedPatient != patient1) {
      return false; // The added PatientRecord should be the one returned by peek()
    }
    return true;
  }


  /**
   * Tests the functionality of addPatient() method by calling addPatient() on a non-empty queue and
   * ensuring the method 1) adds the PatientRecord at the proper position and 2) increments the
   * size. Try add at least 5 PatientRecords.
   * 
   * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false otherwise
   */
  public static boolean testAddPatientNonEmpty() {
    PriorityCareAdmissions nonEmptyAdmissions = new PriorityCareAdmissions(10);
    PatientRecord patient1 = new PatientRecord('F', 30, TriageLevel.GREEN);
    PatientRecord patient2 = new PatientRecord('M', 40, TriageLevel.RED);
    PatientRecord patient3 = new PatientRecord('F', 50, TriageLevel.YELLOW);
    PatientRecord patient4 = new PatientRecord('M', 60, TriageLevel.YELLOW);
    PatientRecord patient5 = new PatientRecord('F', 70, TriageLevel.GREEN);

    nonEmptyAdmissions.addPatient(patient1);
    nonEmptyAdmissions.addPatient(patient2);
    nonEmptyAdmissions.addPatient(patient3);
    nonEmptyAdmissions.addPatient(patient4);
    nonEmptyAdmissions.addPatient(patient5);

    if (nonEmptyAdmissions.size() != 5) {
      return false; // The size should be 5 after adding 5 PatientRecords
    }

    // Check the order of the PatientRecords after adding them
    if (nonEmptyAdmissions.peek()!= patient2) {
      return false; // RED patient should be the first one
    }
    nonEmptyAdmissions.removeBestRecord();
    if (nonEmptyAdmissions.peek() != patient3) {
      return false; // First YELLOW patient should be the second one
    }
    nonEmptyAdmissions.removeBestRecord();

    if (nonEmptyAdmissions.peek() != patient4) {
      return false; // Second YELLOW patient should be the third one
    }
    nonEmptyAdmissions.removeBestRecord();

    if (nonEmptyAdmissions.peek() != patient1) {
      return false; // First GREEN patient should be the fourth one
    }
    nonEmptyAdmissions.removeBestRecord();

    if (nonEmptyAdmissions.peek() != patient5) {
      return false; // Second GREEN patient should be the fifth one
    }

    return true;
  }


  /**
   * Tests the functionality of addPatient() method by calling addPatient() on a full queue and
   * ensuring the method throws an IllegalStateException.
   * 
   * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false
   *         otherwise.
   */
  public static boolean testAddPatientFull() {
    int capacity = 5;
    PriorityCareAdmissions admissions = new PriorityCareAdmissions(capacity);

    for (int i = 0; i < capacity; i++) {
      admissions.addPatient(new PatientRecord('M', 25, TriageLevel.YELLOW));
    }

    try {
      admissions.addPatient(new PatientRecord('F', 30, TriageLevel.RED));
    } catch (IllegalStateException e) {
      return true;
    } catch (RuntimeException e) {
      // If Mouna's broken implementation throws a different type of exception, return false
      if (e.getMessage().contains("Warning: Full Admissions Queue!")) {
        return false;
      }
    }

    return false;
  }

  /**
   * Tests the functionality of addPatient() method by calling addPatient() with a null
   * PatientRecord and ensuring the method throws a NullPointerException.
   * 
   * @return true if PriorityCareAdmissions.addPatient() exhibits expected behavior, false
   *         otherwise.
   */
  public static boolean testAddPatientNull() {
    int capacity = 5;
    PriorityCareAdmissions admissions = new PriorityCareAdmissions(capacity);

    try {
      admissions.addPatient(null);
    } catch (NullPointerException e) {
      return true;
    }

    return false;
  }


  /**
   * Tests the functionality of removeBestRecord() method by calling removeBestRecord() on an empty
   * queue.
   * 
   * @return true if PriorityCareAdmissions.removeBestRecord() throws a NoSuchElementException,
   *         false otherwise
   */
  public static boolean testRemoveBestRecordEmpty() {
    int capacity = 5;
    PriorityCareAdmissions admissions = new PriorityCareAdmissions(capacity);

    try {
      admissions.removeBestRecord();
    } catch (NoSuchElementException e) {
      return true;
    }

    return false;
  }


  /**
   * Tests the functionality of removeBestRecord() method by calling removeBestRecord() on a queue
   * of size one.
   * 
   * @return true if PriorityCareAdmissions.removeBestRecord() returns the correct PatientRecord and
   *         size is 0
   */
  public static boolean testRemoveBestRecordSizeOne() {
    int capacity = 5;
    PriorityCareAdmissions admissions = new PriorityCareAdmissions(capacity);
    PatientRecord patient = new PatientRecord('M', 25, TriageLevel.YELLOW);

    admissions.addPatient(patient);

    try {
      PatientRecord removedPatient = admissions.removeBestRecord();
      if (removedPatient.equals(patient) && admissions.size() == 0) {
        return true;
      }
    } catch (Exception e) {
      // Ignore any unexpected exceptions
    }

    return false;
  }

  /**
   * Tests the functionality of removeBestRecord() methods. 
   * 
   * The removeBestRecord() method must remove, and return the patient record with the highest
   * priority in the queue. The size must be decremented by one, each time the removeBestRecord()
   * method is successfully called. 
   * 
   * Remove the best record from a queue whose size is at least 6. Consider cases where
   * percolate-down recurses on left and right.
   * 
   * @return true if PriorityCareAdmissions.removeBestRecord() returns the correct PatientRecord
   *         each time it is called and size is appropriately decremented, false otherwise
   */
  public static boolean testRemoveBestRecordNonEmpty() {
    int capacity = 10;
    PriorityCareAdmissions admissions = new PriorityCareAdmissions(capacity);

    PatientRecord[] patients = new PatientRecord[] {
        new PatientRecord('M', 25, TriageLevel.YELLOW),
        new PatientRecord('F', 30, TriageLevel.RED),
        new PatientRecord('M', 40, TriageLevel.GREEN),
        new PatientRecord('F', 50, TriageLevel.YELLOW),
        new PatientRecord('M', 60, TriageLevel.RED),
        new PatientRecord('F', 70, TriageLevel.GREEN),
        new PatientRecord('M', 80, TriageLevel.YELLOW)
    };

    for (PatientRecord patient : patients) {
      admissions.addPatient(patient);
    }

    try {
      PatientRecord removedPatient1 = admissions.removeBestRecord();
      if (!removedPatient1.equals(patients[1])) {
        return false;
      }

      PatientRecord removedPatient2 = admissions.removeBestRecord();
      if (!removedPatient2.equals(patients[4])) {
        return false;
      }

      PatientRecord removedPatient3 = admissions.removeBestRecord();
      if (!removedPatient3.equals(patients[0])) {
        return false;
      }

      boolean correctSize = admissions.size() == (patients.length - 3);

      return correctSize;
    } catch (Exception e) {
      // Ignore any unexpected exceptions
    }

    return false;
  }

  /**
   * Tests the functionality of the clear() method.
   * Should implement at least the following scenarios:
   * - clear can be called on an empty queue with no errors
   * - clear can be called on a non-empty queue with no errors
   * - After calling clear(), the queue should contain zero PatientRecords.
   * - After calling clear(), the size should be 0
   *
   * @return true if PriorityCareAdmissions.clear() functions properly
   */
  public static boolean testClear() {
    // Test clear on an empty queue
    PriorityCareAdmissions emptyAdmissions = new PriorityCareAdmissions(5);
    try {
      emptyAdmissions.clear();
    } catch (Exception e) {
      return false; // clear should not throw any exceptions on an empty queue
    }

    // Test clear on a non-empty queue
    PriorityCareAdmissions nonEmptyAdmissions = new PriorityCareAdmissions(5);
    nonEmptyAdmissions.addPatient(new PatientRecord('M', 25, TriageLevel.YELLOW));
    nonEmptyAdmissions.addPatient(new PatientRecord('F', 30, TriageLevel.RED));

    try {
      nonEmptyAdmissions.clear();
    } catch (Exception e) {
      return false; // clear should not throw any exceptions on a non-empty queue
    }

    if (nonEmptyAdmissions.size() != 0) {
      return false; // size should be 0 after calling clear()
    }

    return true;
  }


  /**
   * Tests toString() method of PriorityCareAdmissions class.
   *
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   *         detected
   */
  public static boolean testToString() {
    PatientRecord.resetCounter();
    PriorityCareAdmissions admissions = new PriorityCareAdmissions(5);

    PatientRecord[] patients = new PatientRecord[] {
        new PatientRecord('M', 25, TriageLevel.YELLOW),
        new PatientRecord('F', 30, TriageLevel.RED),
        new PatientRecord('M', 40, TriageLevel.GREEN),
        new PatientRecord('F', 50, TriageLevel.YELLOW)
    };

    for (PatientRecord patient : patients) {
      admissions.addPatient(patient);
    }

    String expectedString = "13003: 30F (RED) - not seen\n" + "22502: 25M (YELLOW) - not seen\n" + "15005: 50F (YELLOW) - not seen\n" + "24004: 40M (GREEN) - not seen\n";

    if (!admissions.toString().equals(expectedString)) {
      System.out.println(admissions.toString() + "\n" + expectedString);
      return false;
    }

    return true;
  }


  /**
   * Runs all the tester methods defined in this class.
   * 
   * @return true if no bugs are detected.
   */
  public static boolean runAllTests() {

    return testPatientRecordCompareToDifferentTriage()
        && testPatientRecordCompareToSameTriageDifferentArrival()
        && testPatientRecordCompareToSameTriageSameArrival() && testPeekEmpty()
        && testPeekNonEmpty() && testAddPatientEmpty() && testAddPatientNonEmpty()
        && testAddPatientFull() && testAddPatientNull() && testRemoveBestRecordNonEmpty()
        && testRemoveBestRecordEmpty() && testRemoveBestRecordSizeOne() && testClear()
        && testToString();
  }

  /**
   * Main method to run this tester class.
   * 
   * @param args list of input arguments if any
   */
  public static void main(String[] args) {
    System.out.println("runAllTests: " + (runAllTests() ? "Pass" : "Failed!"));
    System.out.println("testPatientRecordCompareToDifferentTriage: "
        + (testPatientRecordCompareToDifferentTriage() ? "Pass" : "Failed!"));
    System.out.println("testPatientRecordCompareToSameTriageDifferentArrival: "
        + (testPatientRecordCompareToSameTriageDifferentArrival() ? "Pass" : "Failed!"));
    System.out.println("testPatientRecordCompareToSameTriageSameArrival: "
        + (testPatientRecordCompareToSameTriageSameArrival() ? "Pass" : "Failed!"));
    System.out.println("testConstructor: " + (testConstructor() ? "Pass" : "Failed!"));
    System.out.println("testPeekEmpty: " + (testPeekEmpty() ? "Pass" : "Failed!"));
    System.out.println("testPeekNonEmpty: " + (testPeekNonEmpty() ? "Pass" : "Failed!"));
    System.out.println("testAddPatientEmpty: " + (testAddPatientEmpty() ? "Pass" : "Failed!"));
    System.out
        .println("testAddPatientNonEmpty: " + (testAddPatientNonEmpty() ? "Pass" : "Failed!"));
    System.out.println("testAddPatientFull: " + (testAddPatientFull() ? "Pass" : "Failed!"));
    System.out.println("testAddPatientNull: " + (testAddPatientNull() ? "Pass" : "Failed!"));
    System.out.println(
        "testRemoveBestRecordNonEmpty: " + (testRemoveBestRecordNonEmpty() ? "Pass" : "Failed!"));
    System.out.println(
        "testRemoveBestRecordEmpty: " + (testRemoveBestRecordEmpty() ? "Pass" : "Failed!"));
    System.out.println(
        "testRemoveBestRecordSizeOne: " + (testRemoveBestRecordSizeOne() ? "Pass" : "Failed!"));
    System.out.println("testClear: " + (testClear() ? "Pass" : "Failed!"));
    System.out.println("testToString: " + (testToString() ? "Pass" : "Failed!"));
  }

}
