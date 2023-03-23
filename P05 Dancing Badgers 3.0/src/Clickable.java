//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Clickable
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


/**
 * This interface models Clickable objects in a graphic application
 */
public interface Clickable {

  /**
   * Implements the behavior to be run each time the mouse is pressed.
   */
  void mousePressed();

  /**
   * Implements the behavior to be run each time the mouse is released.
   */
  void mouseReleased();

}
