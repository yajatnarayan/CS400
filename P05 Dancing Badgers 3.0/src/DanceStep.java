//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    DanceStep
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
 * This enumeration defines a Badger dance step in p05 Dancing Badgers program
 *
 * @author Mouna
 */
public enum DanceStep {
  /**
   * defines the one dance step Up
   */
  UP("Up", 0, 0.0f, -100.0f),

  /**
   * defines the one dance step DOWN
   */
  DOWN("Down", 1, 0.0f, 100.0f),

  /**
   * defines the one dance step LEFT
   */
  LEFT("Left", 2, -64.0f, 0.0f),

  /**
   * defines the one dance step RIGHT
   */
  RIGHT("Right", 3, 64.0f, 0.0f);

  /**
   * Defines one x-dance move of this DanceStep
   */
  private final float dx;
  /**
   * Defines one y-dance move of this DanceStep
   */
  private final float dy;

  /**
   * Private constructor to NOT be called from the outside of this enumeration.
   *
   * @param name    name of this dance step
   * @param ordinal order of this dance step
   * @param dx      x-move
   * @param dy      y-move
   */
  DanceStep(final String name, final int ordinal, final float dx, final float dy) {
    this.dx = dx;
    this.dy = dy;
  }

  /**
   * Gets the next position with respect to (x,y) coordinates provided as input.
   *
   * @param x x-position of a given step
   * @param y y-position of a given step
   * @return a perfect size one dimensional array storing the x and y coordinates of the next
   * position. (x-position stored at index 0 and y-position stored at index 1).
   */
  public float[] getPositionAfter(final float x, final float y) {
    return new float[] {x + this.dx, y + this.dy};
  }
}
