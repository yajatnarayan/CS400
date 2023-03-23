//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Basketball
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


/**
 * This class represents a Basketball object that extends the Thing class and implements the
 * Clickable interface. A Basketball object can be drawn on the canvas and can be rotated when
 * clicked.
 */
public class Basketball extends Thing implements Clickable {
  private int rotations;
  public float rotation;


  /**
   * Constructs a new Basketball object with the specified x and y coordinates.
   *
   * @param x the x-coordinate of the Basketball object.
   * @param y the y-coordinate of the Basketball object.
   */
  public Basketball(float x, float y) {
    super(x, y, File.separator + "basketball.png");
    this.rotation = (float) (Math.PI / 2);
    this.rotations = 0;
  }

  /**
   * Draws the Basketball object on the canvas with the current rotation.
   */
  @Override
  public void draw() {
    if (processing == null)
      return;

    processing.pushMatrix();
    processing.translate(x, y);
    processing.rotate(this.rotations * rotation);
    processing.image(image(), 0.0f, 0.0f);
    processing.popMatrix();
  }

  /**
   * Called when the mouse is pressed on the Basketball object. If the mouse is over the object, it
   * rotates the object.
   */
  @Override
  public void mousePressed() {
    if (isMouseOver()) {
      rotate();
    }
  }

  /**
   * Called when the mouse is released on the Basketball object. The Basketball object does nothing
   * when the mouse is released.
   */
  @Override
  public void mouseReleased() {
    // A basketball object does nothing when the mouse is released.
  }

  /**
   * Rotates the Basketball object by incrementing the rotation counter.
   */
  public void rotate() {
    rotations++;
  }
}
