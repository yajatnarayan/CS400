//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    ExceptionalCareAdmissions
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
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;


public class ExceptionalCareAdmissions {
  private final PatientRecord[] patientsList;
  private int size;

  /**
   * Constructs a new ExceptionalCareAdmissions instance with the specified capacity.
   *
   * @param capacity the maximum number of patients that can be admitted to the hospital
   * @throws IllegalArgumentException if the provided capacity is less than or equal to zero
   */
  public ExceptionalCareAdmissions(int capacity) throws IllegalArgumentException {
    if (capacity <= 0) {
      throw new IllegalArgumentException("Provided capacity is less than or equal to zero");
    } else {
      patientsList = new PatientRecord[capacity];
    }
    size = 0;
  }

  /**
   * Returns true if the hospital is at maximum capacity, and false otherwise.
   *
   * @return true if the hospital is full; false otherwise
   */
  public boolean isFull() {
    return size == patientsList.length;
  }

  /**
   * Returns the current number of patients admitted to the hospital.
   *
   * @return the number of patients currently admitted to the hospital
   */
  public int size() {
    return size;
  }

  /**
   * Returns the number of patients who have been seen.
   *
   * @return the number of patients who have been seen
   */
  public int getNumberSeenPatients() {
    int counter = 0;
    if (patientsList == null) {
      return counter;
    }
    for (int i = 0; i < size; i++) {
      if (patientsList[i].hasBeenSeen()) {
        counter++;
      }
    }
    return counter;
  }

  /**
   * Returns the admission index for the specified patient record. The admission index is the
   * position in the list where the patient should be admitted based on their triage level.
   *
   * @param rec the patient record to determine the admission index for
   * @return the admission index for the patient
   * @throws IllegalStateException if the hospital is at maximum capacity and has seen patients, or
   *                               if new patients cannot be admitted for another reason
   */
  public int getAdmissionIndex(PatientRecord rec) throws IllegalStateException {
    if (size == patientsList.length) {
      if (getNumberSeenPatients() > 0) {
        throw new IllegalStateException("cleanPatientsList()");
      } else {
        throw new IllegalStateException("Cannot admit new patients");
      }
    }

    int index = 0;
    for (int i = 0; i < size; i++) {
      if (patientsList[i].getTriage() <= rec.getTriage()) {
        index = i + 1;
      }
    }

    return index;
  }

  /**
   * Adds the specified patient record to the hospital's list of admitted patients at the specified
   * index.
   *
   * @param rec   the patient record to add to the list of admitted patients
   * @param index the index at which to add the patient record
   * @throws IllegalStateException    if the hospital is at maximum capacity and cannot admit new
   *                                  patients, or if there are already seen patients
   * @throws IllegalArgumentException if the provided index is invalid for the current patient list
   */
  public void addPatient(PatientRecord rec, int index)
      throws IllegalStateException, IllegalArgumentException {
    if (patientsList.length == size) {
      if (getNumberSeenPatients() == 0) {
        throw new IllegalStateException("Cannot admit new patients");
      } else {
        throw new IllegalStateException("cleanPatientsList()");
      }
    }

    if (index > size || index < 0) {
      throw new IllegalArgumentException("Invalid index for the patient array");
    }

    for (int i = size - 1; i >= index; i--) {
      patientsList[i + 1] = patientsList[i];
    }

    patientsList[index] = rec;
    size++;
  }

  /**
   * Marks the patient with the specified case ID as seen.
   *
   * @param caseID the case ID of the patient to mark as seen
   * @throws IllegalStateException    if the list of admitted patients is empty
   * @throws IllegalArgumentException if the provided case ID is invalid and does not correspond to
   *                                  an admitted patient
   */
  public void seePatient(int caseID) throws IllegalStateException, IllegalArgumentException {

    if (size == 0) {
      throw new IllegalStateException("Patients list is empty");
    }

    boolean valid = false;

    for (int i = 0; i < size; i++) {
      if (patientsList[i].CASE_NUMBER == caseID) {
        valid = true;
        patientsList[i].seePatient();
      }
    }

    if (!valid) {
      throw new IllegalArgumentException("Invalid ID number");
    }
  }

  /**
   * Returns a summary of the hospital's patient list, including the total number of patients, the
   * number of patients who have been seen by a doctor, and the number of patients in each triage
   * level category.
   *
   * @return a string containing the summary information for the hospital's patient list
   */
  public String getSummary() {
    int red = 0;
    int yellow = 0;
    int green = 0;

    for (int i = 0; i < size; i++) {
      if (patientsList[i].getTriage() == PatientRecord.RED) {
        red++;
      }
      if (patientsList[i].getTriage() == PatientRecord.YELLOW) {
        yellow++;
      }
      if (patientsList[i].getTriage() == PatientRecord.GREEN) {
        green++;
      }
    }
    return "Total number of patients: " + size + "\n" + "Total number seen: " + getNumberSeenPatients() + "\n" + "RED: " + red + "\n" + "YELLOW: " + yellow + "\n" + "GREEN: " + green + "\n";
  }

  /**
   * Cleans the patient list by removing all patients who have not been seen by a doctor and writing
   * their information to a specified file.
   *
   * @param file the file to write the information for patients who have not been seen by a doctor
   */
  public void cleanPatientsList(File file) {
    try {
      PrintWriter writer = new PrintWriter(file.getPath());
      int newSize = 0;
      for (int i = 0; i < size; i++) {
        if (!patientsList[i].hasBeenSeen() && patientsList != null) {
          writer.write(patientsList[i].toString() + "\n");
          patientsList[newSize] = patientsList[i];
          newSize++;
        }
      }
      writer.close();
      size = newSize;
      for (int j = size; j < patientsList.length; j++) {
        patientsList[j] = null;
      }
    } catch (IOException e) {
      System.out.print(e.getMessage());
    }
  }

  /**
   * Returns a string representation of the patient records in the list.
   *
   * @return a string containing information about the patient records in the list
   */
  public String toString() {
    String returnValue = "";
    for (PatientRecord r : patientsList) {
      returnValue += (r != null) ? r + "\n" : "";
    }
    return returnValue.trim();
  }
}
