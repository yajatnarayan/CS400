//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    UrgentCareAdmissions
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


/**
 * This class simulates the admission process for an urgent care facility.
 */
public class UrgentCareAdmissions {
  public static final int RED = 0;
  public static final int YELLOW = 1;
  public static final int GREEN = 2;

  /**
   * This method is used to get the admission index of a patient with a given triage level, if the
   * list is not full.
   *
   * @param triage       The triage level of the patient.
   * @param patientsList A 2D array containing information about patients.
   * @param size         The number of patients in the list.
   * @return The index of the patient's admission in the list. If the list is already full, returns
   * -1.
   */
  public static int getAdmissionIndex(int triage, int[][] patientsList, int size) {
    if (size == patientsList.length) {
      return -1;
    }

    int index = 0;
    for (int i = 0; i < size; i++) {
      if (patientsList[i][2] <= triage) {
        index = i + 1;
      }
    }

    return index;
  }

  /**
   * Adds a new patient record to the patients list if given a valid index and the patient list is
   * not full.
   *
   * @param patientRecord The record of the patient to be added.
   * @param index         The index in the list where the patient record should be added.
   * @param patientsList  The 2D array that holds the records of all patients.
   * @param size          The current number of patients in the list.
   * @return The updated number of patients in the list after adding the new record.
   */
  public static int addPatient(int[] patientRecord, int index, int[][] patientsList, int size) {
    if (index >= patientsList.length - 1 || patientsList.length == size) {
      return size;
    }

    for (int i = size; i > index; i--) {
      patientsList[i] = patientsList[i - 1];
    }

    patientsList[index] = patientRecord;

    return size + 1;
  }

  /**
   * Removes the next patient in the list if the list is not empty.
   *
   * @param patientsList The 2D array that holds the records of all patients.
   * @param size         The current number of patients in the list.
   * @return The updated number of patients in the list after removing the next patient.
   */

  public static int removeNextPatient(int[][] patientsList, int size) {
    if (size == 0) {
      return 0;
    }

    for (int i = 0; i < size; i++) {
      patientsList[i] = patientsList[i + 1];
    }

    return size - 1;
  }

  /**
   * Gets the index of a patient in the list based on their case ID.
   *
   * @param caseID       The case ID of the patient.
   * @param patientsList The 2D array that holds the records of all patients.
   * @param size         The current number of patients in the list.
   * @return The index of the patient in the list, or -1 if the patient is not found.
   */
  public static int getPatientIndex(int caseID, int[][] patientsList, int size) {

    for (int i = 0; i < size; i++) {
      if (patientsList[i][0] == caseID) {
        return i;
      }
    }
    return -1;
  }

  /**
   * Gets the index of the patient who has been waiting the longest if the list contains anything.
   *
   * @param patientsList The 2D array that holds the records of all patients.
   * @param size         The current number of patients in the list.
   * @return The index of the patient who has been waiting the longest, or -1 if the list is empty.
   */
  public static int getLongestWaitingPatientIndex(int[][] patientsList, int size) {
    int min = 999999;
    int index = 0;
    if (size == 0) {
      return -1;
    }
    for (int i = 0; i < size; i++) {
      if (patientsList[i][1] < min) {
        min = patientsList[i][1];
        index = i;
      }
    }
    return index;
  }

  /**
   * Gets a summary of the patients in the list based on their priority level.
   *
   * @param patientsList The 2D array that holds the records of all patients.
   * @param size         The current number of patients in the list.
   * @return A string that summarizes the number of patients in each priority level.
   */
  public static String getSummary(int[][] patientsList, int size) {
    int red = 0;
    int yellow = 0;
    int green = 0;

    for (int i = 0; i < size; i++) {
      if (patientsList[i][2] == RED) {
        red++;
      }
      if (patientsList[i][2] == YELLOW) {
        yellow++;
      }
      if (patientsList[i][2] == GREEN) {
        green++;
      }

    }
    return "Total number of patients: " + size + "\n" + "RED: " + red + "\n" + "YELLOW: " + yellow + "\n" + "GREEN: " + green;
  }


}
