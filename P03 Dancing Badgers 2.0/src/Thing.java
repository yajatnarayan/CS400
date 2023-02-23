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
import java.util.ArrayList;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * This class models a Thing object in the P03 Dancing Badgers programming assignment
 */
public class Thing {
  private static PApplet processing;
  private final PImage image;
  private float x;
  private float y;

  /**
   * Constructs a new Thing object with the specified position and image file name.
   *
   * @param x             the x-coordinate of the top left corner of the image
   * @param y             the y-coordinate of the top left corner of the image
   * @param imageFilename the name of the file containing the image for this object
   */
  public Thing(float x, float y, String imageFilename) {
    this.x = x;
    this.y = y;
    image = processing.loadImage("images" + File.separator + imageFilename);
  }

  /**
   * Sets the PApplet object display window where this badger will be drawn
   */
  public static void setProcessing() {
    processing = Badger.getProcessing();
  }

  /**
   * Creates a new badger object positioned at a specific position of the display window.
   */
  public void draw() {
    processing.image(this.image, x, y);
  }

  /**
   * Returns the x-coordinate of this object.
   *
   * @return the x-coordinate of this object
   */
  public float getX() {
    return x;
  }

  /**
   * Returns the y-coordinate of this object.
   *
   * @return the y-coordinate of this object
   */
  public float getY() {
    return y;
  }

  /**
   * Returns the image associated with this object.
   *
   * @return the image associated with this object
   */
  public processing.core.PImage image() {
    return image;
  }

  /**
   * Sets the x-coordinate of this object.
   *
   * @param x the new x-coordinate for this object
   */
  public void setX(float x) {
    this.x = x;
  }

  /**
   * Sets the y-coordinate of this object.
   *
   * @param y the new y-coordinate for this object
   */
  public void setY(float y) {
    this.y = y;
  }


}
