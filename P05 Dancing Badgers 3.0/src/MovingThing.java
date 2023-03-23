//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    MovingThing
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
 * This class represents a MovingThing object that extends the Thing class and implements the
 * Comparable interface for sorting based on speed. A MovingThing object can be drawn on the canvas
 * and has a speed property and a direction (facing right or not).
 */
public class MovingThing extends Thing implements Comparable<MovingThing> {

  protected boolean isFacingRight;
  protected int speed;


  /**
   * Constructs a new MovingThing object with the specified x and y coordinates, speed, and image
   * filename.
   *
   * @param x             the x-coordinate of the MovingThing object.
   * @param y             the y-coordinate of the MovingThing object.
   * @param speed         the speed of the MovingThing object.
   * @param imageFilename the filename of the image used for the MovingThing object.
   */
  public MovingThing(float x, float y, int speed, String imageFilename) {
    super(x, y, imageFilename);
    this.speed = speed;
    this.isFacingRight = true;
  }

  /**
   * Compares this MovingThing object with another MovingThing object based on their speeds.
   *
   * @param o the other MovingThing object to compare with.
   * @return a negative, zero, or positive value if this MovingThing object's speed is less than,
   * equal to, or greater than the other MovingThing object's speed, respectively.
   */
  @Override
  public int compareTo(MovingThing o) {
    return this.speed - o.speed;
  }


  /**
   * Draws the MovingThing object on the canvas with the current direction (facing right or not).
   */
  public void draw() {
    processing.pushMatrix();
    processing.rotate(0.0f);
    processing.translate(x, y);
    if (!isFacingRight) {
      processing.scale(-1.0f, 1.0f);
    }
    processing.image(image(), 0.0f, 0.0f);
    processing.popMatrix();
  }
}
