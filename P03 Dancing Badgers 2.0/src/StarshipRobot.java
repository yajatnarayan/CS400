//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    StarshipRobot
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
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * This class models a StarshipRobot object in the P03 Dancing Badgers programming assignment
 */
public class StarshipRobot {
  private static PApplet processing;
  private final int speed;
  private final PImage image;
  private float x;
  private float y;
  private Thing source;
  private Thing destination;


  /**
   * Constructs a new StarshipRobot object with the specified source, destination, and speed.
   *
   * @param source      the Thing object representing the start point of this StarshipRobot
   * @param destination the Thing object representing the destination point of this StarshipRobot
   * @param speed       the movement speed of this StarshipRobot
   */
  public StarshipRobot(Thing source, Thing destination, int speed) {
    image = processing.loadImage("images" + File.separator + "starshipRobot.png");

    // source: Thing objet referring to the start point of this StarshipRobot
    this.source = source;

    // destination: Thing object referring to the destination point of this StarshipRobot
    this.destination = destination;

    // speed: movement speed of this StarshipRobot.
    this.speed = speed;

    this.x = source.getX();

    this.y = source.getY();
  }

  /**
   * Returns the image associated with this StarshipRobot object.
   *
   * @return the image associated with this StarshipRobot object
   */

  public PImage image() {
    // returns a reference to the PImage of the current StarshipRobot object
    return image;
  }

  /**
   * Returns the x-coordinate of this StarshipRobot object.
   *
   * @return the x-coordinate of this StarshipRobot object
   */
  public float getX() {
    // returns the x-position of the current StarshipRobot object
    return x;
  }

  /**
   * Returns the y-coordinate of this StarshipRobot object.
   *
   * @return the y-coordinate of this StarshipRobot object
   */
  public float getY() {
    // returns the y-position of the current StarshipRobot object
    return y;
  }

  /**
   * Sets the x-coordinate of this StarshipRobot object.
   *
   * @param x the new x-coordinate for this StarshipRobot object
   */
  public void setX(float x) {
    // sets the x-position of the current StarshipRobot object
    this.x = x;
  }

  /**
   * Sets the y-coordinate of this StarshipRobot object.
   *
   * @param y the new y-coordinate for this StarshipRobot object
   */
  public void setY(float y) {
    // sets the y-position of the current StarshipRobot object
    this.y = y;
  }

  /**
   * Sets the static processing field of the Badger class to the current processing PApplet. This
   * method should be called once at the beginning of the program to initialize the static field.
   */
  public static void setProcessing() {
    // sets the processing PApplet static field to the processing
    // of the Badger class.
    processing = Badger.getProcessing();
  }

  /**
   * Draws this StarshipRobot to the display window at its current (x,y) position. This method calls
   * processing.image() to display the image associated with this StarshipRobot.
   */
  public void draw() {
    // draws this StarshipRobot to the display window at its current
    // (x,y) position by calling processing.image() method
    processing.image(image, x, y);
    go();
  }

  /**
   * Moves this StarshipRobot towards its destination point at a speed determined by its speed
   * field. This method computes the distance between the current position and the destination, and
   * then moves the StarshipRobot towards the destination by a fraction of that distance equal to
   * its speed. This results in smooth, continuous movement towards the destination.
   */
  private void moveTowardsDestination() {
    float dx = destination.getX() - x;
    float dy = destination.getY() - y;
    int d = (int) Math.sqrt(dx * dx + dy * dy);
    x = x + (speed * dx) / d;
    y = y + (speed * dy) / d;
  }

  /**
   * Moves this StarshipRobot towards its destination point at a speed determined by its speed
   * field, and checks if it has reached its destination. This method calls moveTowardsDestination()
   * to update the position of the StarshipRobot, and then checks if it has reached its destination
   * by calling isOver(). If the StarshipRobot has reached its destination, this method swaps its
   * source and destination fields.
   */
  public void go() {
    moveTowardsDestination();
    if (isOver(this.destination)) {
      Thing temp = this.source;
      this.source = this.destination;
      this.destination = temp;
    }

  }

  /**
   * Determines whether this StarshipRobot is over a specified Thing object by comparing the
   * coordinates and dimensions of their image areas. This method takes a Thing object as input and
   * calculates the coordinates of the image area for both this StarshipRobot and the specified
   * Thing object. It then compares these coordinates to determine whether the two image areas
   * overlap, and returns a boolean value accordingly.
   *
   * @param thing the Thing object to check for overlap with this StarshipRobot
   * @return true if the image area of this StarshipRobot overlaps with the image area of the
   * specified Thing, false otherwise.
   */
  public boolean isOver(Thing thing) {
    float bottom = this.y + this.image.height / 2;
    float top = this.y - this.image.height / 2;
    float right = this.x + this.image.height / 2;
    float left = this.x - this.image.height / 2;
    float destinationBottom = thing.getY() + thing.image().height / 2;
    float destinationTop = thing.getY() - thing.image().height / 2;
    float destinationRight = thing.getX() + thing.image().width / 2;
    float destinationLeft = thing.getX() - thing.image().width / 2;

    return (bottom >= destinationTop && top <= destinationBottom && right >= destinationLeft && left <= destinationRight);
  }

}
