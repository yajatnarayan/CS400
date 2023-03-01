//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    ExceptionalCareTester
// Course:   CS 300 Spring 2023
//
// Author:   Yajat Narayan
// Email:    yjnarayan@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:            Travis Johnson
// Partner Email:           trjohnson34@wisc.edu
// Partner Lecturer's Name: Hobbes LeGault
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   _X_ Write-up states that pair programming is allowed for this assignment.
//   _X_ We have both read and understand the course Pair Programming Policy.
//   _X_ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////
import java.io.File;

// Javadoc style class header goes here
public class ExceptionalCareTester {

  /**
   * This test method is provided for you in its entirety, to give you a model for testing an
   * instantiable class. This method verifies the correctness of your PatientRecord class.
   *
   * In this test, we create two PatientRecords with different information and use the accessor
   * methods to verify that both contain the correct information and have the correct String
   * representation.
   *
   * @return true if and only if all scenarios pass, false otherwise
   * @author hobbes
   */
  public static boolean testPatientRecord() {
    // FIRST: reset the patient counter so this tester method can be run independently
    PatientRecord.resetCounter();

    // (1) create two PatientRecords with different, valid input
    // no exceptions should be thrown, so let's be safe:
    PatientRecord test1 = null, test2 = null;
    try {
      test1 = new PatientRecord('M', 17, PatientRecord.YELLOW);
      test2 = new PatientRecord('X', 21, PatientRecord.GREEN);
    } catch (Exception e) {
      return false;
    }

    // (2) verify their data fields:
    {
      // CASE_NUMBER
      int expected1 = 21701;
      int expected2 = 32102;
      if (test1.CASE_NUMBER != expected1 || test2.CASE_NUMBER != expected2) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }
    {
      // triage
      int expected1 = PatientRecord.YELLOW;
      int expected2 = PatientRecord.GREEN;
      if (test1.getTriage() != expected1 || test2.getTriage() != expected2) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }
    {
      // gender
      char expected1 = 'M';
      char expected2 = 'X';
      if (test1.getGender() != expected1 || test2.getGender() != expected2) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }
    {
      // age
      int expected1 = 17;
      int expected2 = 21;
      if (test1.getAge() != expected1 || test2.getAge() != expected2) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }
    {
      // orderOfArrival
      int expected1 = 1;
      int expected2 = 2;
      if (test1.getArrivalOrder() != expected1 || test2.getArrivalOrder() != expected2) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }
    {
      // hasBeenSeen - try the mutator too
      if (test1.hasBeenSeen() || test2.hasBeenSeen()) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
      test1.seePatient();
      if (!test1.hasBeenSeen() || test2.hasBeenSeen()) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }

    // (3) verify their string representations
    {
      String expected1 = "21701: 17M (YELLOW)";
      String expected2 = "32102: 21X (GREEN)";
      if (!test1.toString().equals(expected1) || !test2.toString().equals(expected2)) {
        System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
        return false;
      }
    }

    // (4) finally, verify that the constructor throws an exception for an invalid triage value
    try {
      new PatientRecord('F', 4, -17);
      // if we get here, no exception was thrown and the test fails
      System.out.println(test1.CASE_NUMBER + " " + test2.CASE_NUMBER);
      return false;
    } catch (IllegalArgumentException e) {
      // correct exception type, but it should have a message:
      if (e.getMessage() == null || e.getMessage().isBlank())
        return false;
    } catch (Exception e) {
      // incorrect exception type
      return false;
    }

    // if we've gotten this far, we haven't failed either of the scenarios, so our test passes!
    return true;
  }

  /**
   * Tests the ExceptionalCareAdmissions constructor with valid input.
   *
   * @return true if the constructor works as expected, false otherwise
   */
  public static boolean testAdmissionsConstructorValid() {
    PatientRecord.resetCounter();
    // (1) verify that a normal, valid-input constructor call does NOT throw an exception
    try {
      ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(3);
    } catch (IllegalArgumentException e) {
      System.out.println("0");
      return false;
    }
    // (2) verify that a just-created object has size 0, is not full, has no seen patients, and
    ExceptionalCareAdmissions admission = new ExceptionalCareAdmissions(3);
    if (admission.size() != 0) {
      System.out.println("1");
      return false;
    }
    if (admission.isFull()) {
      System.out.println("2");
      return false;
    }
    if (admission.getNumberSeenPatients() != 0) {
      System.out.println("3");
      return false;
    }
    if (admission.toString().length() != 0) {
      System.out.println("4");
      return false;
    }

    // its toString() is an empty string
    return true;
  }

  /**
   * Tests the ExceptionalCareAdmissions constructor when given an invalid input (capacity <= 0)
   *
   * @return true if the constructor throws an IllegalArgumentException, false otherwise.
   */
  public static boolean testAdmissionsConstructorError() {
    // (1) verify that calling the constructor with capacity <= 0 causes an IllegalArgumentException
    try {
      ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(-1);
    } catch (IllegalArgumentException e) {
      return true;
    }
    return false;
  }

  /**
   * Tests the valid addition of patients to an ExceptionalCareAdmissions object.
   *
   * @return true if all test cases pass, false otherwise
   */
  public static boolean testAddPatientValid() {
    // (1) add a new patient to an empty list - since you cannot use Arrays.deepEquals() here
    // anymore, verify the contents of the patientsList using ExceptionalCareAdmissions.toString()
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(10);

    PatientRecord patient = new PatientRecord('M', 98, PatientRecord.YELLOW);
    admissions.addPatient(patient, admissions.getAdmissionIndex(patient));
    String expected = "29801: 98M (YELLOW)";
    String actual = admissions.toString();
    if (!expected.equals(actual)) {
      return false;
    }
    // (2) add a new patient to the end of the list
    PatientRecord test = new PatientRecord('M', 9, PatientRecord.GREEN);
    admissions.addPatient(test, admissions.getAdmissionIndex(test));
    expected = "29801: 98M (YELLOW)\n" + "20902: 9M (GREEN)";
    actual = admissions.toString();
    if (!expected.equals(actual)) {
      return false;
    }
    // (3) add a new patient to the beginning of the list
    PatientRecord tester = new PatientRecord('M', 9, PatientRecord.RED);
    admissions.addPatient(tester, admissions.getAdmissionIndex(tester));
    expected = "20903: 9M (RED)\n" + "29801: 98M (YELLOW)\n" + "20902: 9M (GREEN)";
    actual = admissions.toString();
    if (!expected.equals(actual)) {
      System.out.println(actual);
      return false;
    }
    return true;
  }

  /**
   * This test method is provided for you in its entirety, to give you a model for verifying a
   * method which throws exceptions. This method tests addPatient() with two different, full
   * patientsList arrays; one contains seen patients and one does not.
   *
   * We assume for the purposes of this method that the ExceptionalCareAdmissions constructor and
   * PatientRecord constructor are working properly.
   *
   * This method must NOT allow ANY exceptions to be thrown from the tested method.
   *
   * @return true if and only if all scenarios pass, false otherwise
   * @author hobbes
   */
  public static boolean testAddPatientError() {
    // FIRST: reset the patient counter so this tester method can be run independently
    PatientRecord.resetCounter();

    ////// (1) a full Admissions object that contains no seen patients

    // create a small admissions object and fill it with patients. i'm filling the list
    // in decreasing order of triage, so the addPatient() method has to do the least
    // amount of work.
    ExceptionalCareAdmissions full = new ExceptionalCareAdmissions(3);
    full.addPatient(new PatientRecord('M', 18, PatientRecord.RED), 0);
    full.addPatient(new PatientRecord('M', 5, PatientRecord.YELLOW), 1);

    // saving one patient in a local variable so we can mark them "seen" later
    PatientRecord seenPatient = new PatientRecord('F', 20, PatientRecord.GREEN);
    full.addPatient(seenPatient, 2);

    try {
      full.addPatient(new PatientRecord('F', 17, PatientRecord.GREEN), 3);
      // if we get here, no exception was thrown and the test fails
      System.out.println("Here");
      return false;
    } catch (IllegalStateException e) {
      // this is the correct type of exception, but for this method we expect a specific
      // error message so we have one more step to verify:
      String message = e.getMessage();
      String expected = "Cannot admit new patients";
      if (!message.equals(expected)) {
        System.out.println(message);
        return false;
      }
    } catch (Exception e) {
      // this is the incorrect exception type, and we can just fail the test now
      System.out.println("message");
      return false;
    }

    ////// (2) a full Admissions object that contains at least one seen patient

    // since we have a reference to the patient at index 2, we'll just mark them seen here
    seenPatient.seePatient();

    try {
      full.addPatient(new PatientRecord('F', 17, PatientRecord.GREEN), 3);
      // if we get here, no exception was thrown and the test fails
      System.out.println("message");

      return false;
    } catch (IllegalStateException e) {
      // this is the correct type of exception again, but we expect a different error
      // message this time:
      String message = e.getMessage();
      String expected = "cleanPatientsList()";
      if (!message.equals(expected)) {
        System.out.println("message");

        return false;
      }
    } catch (Exception e) {
      // this is the incorrect exception type, and the test fails here
      System.out.println("message");

      return false;
    }

    // if we've gotten this far, we haven't failed either of the scenarios, so our test passes!
    return true;
  }

  /**
   * Test the functionality of getAdmissionIndex() method under valid conditions. Create an
   * ExceptionalCareAdmissions object and add several PatientRecords to it. Test getting the index
   * of a PatientRecord that should go at the end, beginning, and middle of the list.
   *
   * @return true if all tests pass, false otherwise.
   */
  public static boolean testGetIndexValid() {
    PatientRecord.resetCounter();
    // create an Admissions object and add a few Records to it, leaving some space
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(10);

    PatientRecord patient1 = new PatientRecord('M', 9, PatientRecord.YELLOW);
    PatientRecord patient2 = new PatientRecord('F', 8, PatientRecord.YELLOW);
    PatientRecord patient3 = new PatientRecord('X', 12, PatientRecord.GREEN);

    admissions.addPatient(patient1, admissions.getAdmissionIndex(patient1));
    admissions.addPatient(patient2, admissions.getAdmissionIndex(patient2));
    admissions.addPatient(patient3, admissions.getAdmissionIndex(patient3));

    // (1) get the index of a PatientRecord that should go at the END
    if (admissions.getAdmissionIndex(new PatientRecord('X', 1, PatientRecord.GREEN)) != 3) {
      System.out.println(
          admissions.getAdmissionIndex(new PatientRecord('X', 1, PatientRecord.GREEN)));
      return false;
    }
    // (2) get the index of a PatientRecord that should go at the BEGINNING
    if (admissions.getAdmissionIndex(new PatientRecord('X', 1, PatientRecord.RED)) != 0) {
      System.out.println(
          admissions.getAdmissionIndex(new PatientRecord('X', 1, PatientRecord.RED)));
      return false;
    }
    // (3) get the index of a PatientRecord that should go in the MIDDLE
    if (admissions.getAdmissionIndex(new PatientRecord('X', 1, PatientRecord.YELLOW)) != 2) {
      System.out.println(
          admissions.getAdmissionIndex(new PatientRecord('X', 1, PatientRecord.YELLOW)));
      return false;
    }
    return true;
  }

  /**
   * Tests the getAdmissionIndex method of the ExceptionalCareAdmissions class to verify that it
   * throws the correct exceptions when trying to add a patient when the admissions list is full and
   * when there are no patients who have been seen yet in the list.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testGetIndexError() {
    // create an Admissions object and add Records to it until it is full, as in testAddPatientError
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(10);
    int i = 0;
    while (i < 10) {
      admissions.addPatient(new PatientRecord('M', 10, PatientRecord.RED), i);
      i++;
    }
    // (1) verify the exception when there are no patients who have been seen in the list
    try {
      PatientRecord patientRecord = new PatientRecord('M', 10, PatientRecord.RED);
      admissions.getAdmissionIndex(patientRecord);
    } catch (IllegalStateException e) {
      if (e.getMessage() != "Cannot admit new patients") {
        return false;
      }
    }
    // (2) verify the exception when there is at least one patient who has been seen
    admissions = new ExceptionalCareAdmissions(10);
    int j = 0;
    PatientRecord patientRecord = new PatientRecord('M', 10, PatientRecord.RED);
    patientRecord.seePatient();

    while (i < 10) {
      admissions.addPatient(patientRecord, j);
      j++;
    }
    try {
      admissions.getAdmissionIndex(new PatientRecord('M', 10, PatientRecord.RED));
    } catch (IllegalStateException e) {
      if (e.getMessage() != "cleanPatientsList()") {
        return false;
      }
    }
    return true;
  }

  /**
   * Tests basic accessor methods of ExceptionalCareAdmissions class. This method creates an
   * ExceptionalCareAdmissions object, adds patients to it, and verifies the behavior of its basic
   * accessor methods. Specifically, it tests the isFull(), size(), and getNumberSeenPatients()
   * methods.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testAdmissionsBasicAccessors() {
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(10);
    int i = 0;
    while (i < 5) {
      admissions.addPatient(new PatientRecord('M', 10, PatientRecord.RED), i);
      i++;
    }

    // (1) verify isFull() on a non-full and a full Admissions object
    if (admissions.isFull()) {
      System.err.println("here");
      return false;
    }
    // (2) verify size() before and after adding a PatientRecord
    admissions.addPatient(new PatientRecord('M', 12, PatientRecord.RED), 5);
    int expected = 6;
    int actual = admissions.size();

    if (expected != actual) {
      System.out.println("here");

      return false;
    }
    // (3) verify getNumberSeenPatients() before and after seeing a patient
    expected = 0;
    actual = admissions.getNumberSeenPatients();

    if (actual != expected) {
      System.out.println("here");

      return false;
    }

    PatientRecord patientRecord = new PatientRecord('M', 12, PatientRecord.RED);
    patientRecord.seePatient();

    admissions.addPatient(patientRecord, 6);

    expected = 1;
    actual = admissions.getNumberSeenPatients();

    return actual == expected;
    // (see testAddPatientError for a model of how to do this while bypassing seePatient())
  }

  /**
   * Tests the seePatient() method of ExceptionalCareAdmissions class by creating an Admissions
   * object and adding a few PatientRecord objects to it. It saves a shallow copy of at least one of
   * the PatientRecord references and calls seePatient() on the caseID of the saved reference and
   * verifies that its hasBeenSeen() accessor return value changes. It also verifies the
   * getNumberSeenPatients() method before and after seeing a different patient.
   *
   * @return true if all tests pass, false otherwise.
   */
  public static boolean testSeePatientValid() {
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(5);
    PatientRecord patient1 = new PatientRecord('M', 9, PatientRecord.YELLOW);
    PatientRecord patient2 = new PatientRecord('F', 8, PatientRecord.YELLOW);
    PatientRecord patient3 = new PatientRecord('X', 12, PatientRecord.GREEN);
    PatientRecord patient4 = patient3;
    admissions.addPatient(patient1, 0);
    admissions.addPatient(patient2, 1);
    admissions.addPatient(patient3, 2);
    admissions.addPatient(patient4, 3);
    // create an Admissions object and add a few Records to it, saving a shallow copy of
    // at least one of the PatientRecord references

    // (1) call seePatient() on the caseID of your saved reference and verify that its
    // hasBeenSeen() accessor return value changes
    int before = admissions.getNumberSeenPatients();
    patient4.seePatient();
    int after = admissions.getNumberSeenPatients();

    if (!patient3.hasBeenSeen())
      return false;

    return before != after;
    // (2) verify getNumberSeenPatients() before and after seeing a different patient
  }

  /**
   * Verifies that an IllegalArgumentException is thrown when attempting to see a patient with an
   * invalid ID number.
   *
   * @return true if the test passes, false otherwise
   */
  public static boolean testSeePatientError() {
    // (1) verify that seeing a caseID for a patient not in the list causes an IllegalArgumentException
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(5);
    PatientRecord patient1 = new PatientRecord('M', 9, PatientRecord.YELLOW);
    PatientRecord patient2 = new PatientRecord('F', 8, PatientRecord.YELLOW);
    PatientRecord patient3 = new PatientRecord('X', 12, PatientRecord.GREEN);
    PatientRecord patient4 = patient3;
    admissions.addPatient(patient1, 0);
    admissions.addPatient(patient2, 1);
    admissions.addPatient(patient3, 2);
    admissions.addPatient(patient4, 3);

    try {
      admissions.seePatient(13245);
    } catch (IllegalArgumentException w) {
      if (!w.getMessage().equals("Invalid ID number")) {
        return false;
      }
    }
    return true;
  }

  // Tests the getSummary method using arrays in various states

  /**
   * Tests the getSummary method of ExceptionalCareAdmissions class.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testGetSummary() {
    // (1) test getSummary using an empty patientsList
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(10);

    {
      String expected =
          "Total number of patients: 0\n" + "Total number seen: 0\n" + "RED: 0\n" + "YELLOW: 0\n" + "GREEN: 0\n";
      String actual = admissions.getSummary();
      if (!expected.equals(actual)) {
        System.out.println(actual + " !");
        return false;
      }

    }

    // (2) test getSummary using a patientsList with multiple patients at a single triage level
    admissions = new ExceptionalCareAdmissions(10);
    int i = 0;
    while (i < 10) {
      admissions.addPatient(new PatientRecord('M', 10, PatientRecord.RED), i);
      i++;
    }
    {
      String expected =
          "Total number of patients: 10\n" + "Total number seen: 0\n" + "RED: 10\n" + "YELLOW: 0\n" + "GREEN: 0\n";
      String actual = admissions.getSummary();
      if (!expected.equals(actual)) {
        System.out.println(actual + " 1");
        return false;
      }

    }
    // (3) test getSummary using a patientsList with patients at all triage levels

    admissions = new ExceptionalCareAdmissions(5);
    PatientRecord patient1 = new PatientRecord('M', 9, PatientRecord.RED);
    PatientRecord patient2 = new PatientRecord('F', 8, PatientRecord.YELLOW);
    PatientRecord patient3 = new PatientRecord('X', 12, PatientRecord.GREEN);
    PatientRecord patient4 = patient3;
    admissions.addPatient(patient1, 0);
    admissions.addPatient(patient2, 1);
    admissions.addPatient(patient3, 2);
    admissions.addPatient(patient4, 3);

    {
      String expected =
          "Total number of patients: 4\n" + "Total number seen: 0\n" + "RED: 1\n" + "YELLOW: 1\n" + "GREEN: 2\n";
      String actual = admissions.getSummary();
      if (!expected.equals(actual)) {
        System.out.println(actual);
        return false;
      }

    }
    return true;
  }

  /**
   * Tests the cleanPatientsList method of ExceptionalCareAdmissions class.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testCleanList() {
    // create an Admissions object and add a few Records to it
    ExceptionalCareAdmissions admissions = new ExceptionalCareAdmissions(10);
    int i = 0;
    while (i < 10) {
      admissions.addPatient(new PatientRecord('M', 10, PatientRecord.RED), i);
      i++;
    }
    // (1) using ExceptionalCareAdmissions.toString(), verify that a patientsList with NO seen 
    // patients does not change after calling cleanPatientsList()
    String expected = admissions.toString();

    File file = new File("test.txt");
    admissions.cleanPatientsList(file);

    String actual = admissions.toString();

    if (!actual.equals(expected)) {
      return false;
    }

    // (2) call seePatient() for at least two of the records in your patientsList, and use toString()
    // to verify that they have been removed after calling cleanPatientsList()
    admissions = new ExceptionalCareAdmissions(5);
    PatientRecord patient1 = new PatientRecord('M', 9, PatientRecord.RED);
    PatientRecord patient2 = new PatientRecord('F', 8, PatientRecord.YELLOW);
    PatientRecord patient3 = new PatientRecord('X', 12, PatientRecord.GREEN);
    admissions.addPatient(patient1, 0);
    admissions.addPatient(patient2, 1);
    admissions.addPatient(patient3, 2);

    patient1.seePatient();
    patient2.seePatient();
    expected = admissions.toString();

    file = new File("test.txt");
    admissions.cleanPatientsList(file);

    actual = admissions.toString();

    if (actual.equals(expected)) {
      System.out.println(expected);

      System.out.println(actual);
      return false;
    }

    // NOTE: you do NOT need to verify file contents in this test method; please do so manually
    return true;
  }

  /**
   * Runs each of the tester methods and displays the result. Methods with two testers have their
   * output grouped for convenience; a failed test is displayed as "X" and a passed test is
   * displayed as "pass"
   *
   * @param args unused
   * @author hobbes
   */
  public static void main(String[] args) {
    System.out.println("PatientRecord: " + (testPatientRecord() ? "pass" : "X"));
    System.out.println(
        "Admissions Constructor: " + (testAdmissionsConstructorValid() ? "pass" : "X") + ", " + (
            testAdmissionsConstructorError() ?
                "pass" :
                "X"));
    System.out.println("Add Patient: " + (testAddPatientValid() ? "pass" : "X") + ", " + (
        testAddPatientError() ?
            "pass" :
            "X"));
    System.out.println("Get Admission Index: " + (testGetIndexValid() ?
        "pass" :
        "X") + ", " + (testGetIndexError() ? "pass" : "X"));
    System.out.println("Basic Accessors: " + (testAdmissionsBasicAccessors() ? "pass" : "X"));
    System.out.println("See Patient: " + (testSeePatientValid() ? "pass" : "X") + ", " + (
        testSeePatientError() ?
            "pass" :
            "X"));
    System.out.println("Get Summary: " + (testGetSummary() ? "pass" : "X"));
    System.out.println("Clean List: " + (testCleanList() ? "pass" : "X"));
  }

}
