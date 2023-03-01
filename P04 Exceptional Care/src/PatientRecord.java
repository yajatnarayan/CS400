//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    PatientRecord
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
public class PatientRecord {
  private static int patientCounter;
  static final int RED = 0;
  public static final int YELLOW = 1;
  public static final int GREEN = 2;
  public final int CASE_NUMBER;
  private final int triage;
  private final char gender;
  private final int age;
  private final int orderOfArrival;
  private boolean hasBeenSeen;

  /**
   * Creates a new patient record and assigns it a CASE_NUMBER using the provided information. Be
   * careful to record the orderOfArrival before creating a CASE_NUMBER, as the counter will advance
   * when the static helper method generateCaseNumber() is called.
   *
   * @param gender the gender of the patient, represented as a single character ('M' for male, 'F'
   *               for female, or 'X' for non-binary)
   * @param age    the age of the patient
   * @param triage the triage level of the patient, represented as an integer (0 for RED, 1 for
   *               YELLOW, 2 for GREEN)
   * @throws IllegalArgumentException if the triage level is not valid (i.e. not 0, 1, or 2)
   */
  public PatientRecord(char gender, int age, int triage) throws IllegalArgumentException {
    if (triage < 0 || triage > 2) {
      throw new IllegalArgumentException("Invalid triage level");
    }
    this.gender = gender;
    this.age = age;
    this.triage = triage;
    this.orderOfArrival = patientCounter;
    this.CASE_NUMBER = generateCaseNumber(gender, age);

  }

  /**
   * Generates a unique case number based on the patient's gender, age, and the order of their
   * arrival
   *
   * @param gender the gender of the patient (F, M, or X)
   * @param age    the age of the patient
   * @return an integer representing the patient's unique case number
   */
  public static int generateCaseNumber(char gender, int age) {
    int number = 0;

    switch (Character.toUpperCase(gender)) {
      case ('F'):
        number = 10000;
        break;
      case ('M'):
        number = 20000;
        break;
      case ('X'):
        number = 30000;
        break;
      default:
        number = 40000;
        break;
    }

    number += (age % 100) * 100;

    number += patientCounter;
    patientCounter++;

    return number;
  }

  /**
   * Resets the static patientCounter to 1.
   */
  public static void resetCounter() {
    patientCounter = 1;
  }

  /**
   * Returns the triage level of this patient.
   *
   * @return triage of the patient
   */
  public int getTriage() {
    return triage;
  }

  /**
   * Returns the gender level of this patient.
   *
   * @return gender of the patient
   */
  public char getGender() {
    return gender;
  }

  /**
   * Returns the age level of this patient.
   *
   * @return age of the patient
   */
  public int getAge() {
    return age;
  }

  /**
   * Accessor method for order of arrival
   *
   * @return this PatientRecord's orderOfArrival value
   */
  public int getArrivalOrder() {
    return orderOfArrival;
  }

  /**
   * Accessor method for hasBeenSeen
   *
   * @return true if this patient has been seen, false otherwise
   */
  public boolean hasBeenSeen() {
    return this.hasBeenSeen;
  }

  /**
   * Marks this patient as having been seen. There is no way to undo this action.
   */
  public void seePatient() {
    hasBeenSeen = true;
  }

  /**
   * Creates and returns a String representation of this PatientRecord using its data field values:
   * [CASE_NUMBER]: [AGE][GENDER] ([TRIAGE]) Note that the [] are not actually included in the
   * result. For example, a 17-year-old male who was the first person to arrive and has triage level
   * YELLOW would have the toString() 21701: 17M (YELLOW)
   *
   * @return a String representation of this PatientRecord
   */
  @Override
  public String toString() {
    String tri = "";
    if (triage == 0) {
      tri = "RED";
    }
    if (triage == 1) {
      tri = "YELLOW";
    }
    if (triage == 2) {
      tri = "GREEN";
    }

    return CASE_NUMBER + ": " + age + "" + gender + " (" + tri + ")";
  }


}
