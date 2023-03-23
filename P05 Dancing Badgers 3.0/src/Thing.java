//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Thing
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

import processing.core.PApplet;
import processing.core.PImage;

/**
 * This class models a graphic Thing which can be drawn at a give (x,y) position within the display
 * window of a graphic application.
 */
public class Thing {
  // Fields defined to draw a Thing in the application display window
  /**
   * PApplet object that represents the display window of this graphic application
   */
  protected static PApplet processing; // PApplet object that represents the display window

  /**
   * image of this graphic thing of type PImage
   */
  private processing.core.PImage image; // image of this graphic thing

  /**
   * x-position of this thing in the display window
   */
  protected float x; // x-position of this thing in the display window
  /**
   * y-position of this thing in the display window
   */
  protected float y; // y-position of this thing in the display window

  /**
   * Creates a new graphic Thing located at a specific (x, y) position of the display window
   *
   * @param x             x-coordinate of this thing in the display window
   * @param y             y-coordinate of this thing in the display window
   * @param imageFilename filename of the image of this thing, for instance "name.png"
   */
  public Thing(float x, float y, String imageFilename) {
    // Set drawing parameters
    this.image = processing.loadImage("images" + File.separator + imageFilename);
    // sets the position of this decoration object
    this.x = x;
    this.y = y;
  }

  /**
   * Draws this thing to the display window at its current (x,y) position
   */
  public void draw() {
    // draw the thing at its current position
    processing.image(this.image, this.x, y);

  }

  /**
   * Sets the PApplet object display window where this Thing will be drawn. The processing PApplet
   * static data field should be set to Badger.getProcessing() since Badgers and Thing objects are
   * going to be displayed to the same screen.
   */
  public static void setProcessing(PApplet processing) {
    Thing.processing = processing;
  }

  /**
   * Returns a reference to the image of this thing
   *
   * @return the image of type PImage of the thing object
   */
  public PImage image() {
    return image;
  }

  /**
   * Returns whether the mouse over a object
   *
   * @return true if mouse is over an object and false otherwise.
   */
  public boolean isMouseOver() {
    int badgerWidth = this.image().width;
    int badgerHeight = this.image().height;

    // checks if the mouse is over this badger
    return processing.mouseX >= x - badgerWidth / 2 && processing.mouseX <= x + badgerWidth / 2 && processing.mouseY >= y - badgerHeight / 2 && processing.mouseY <= y + badgerHeight / 2;
  }
}
