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

import java.io.File;


/**
 * This class represents a StarshipRobot object that extends the MovingThing class. A StarshipRobot
 * object can be drawn on the canvas and moves between a source and a destination.
 */
public class StarshipRobot extends MovingThing {

  private Thing destination;
  private Thing source;


  /**
   * Constructs a new StarshipRobot object with the specified source, destination, and speed.
   *
   * @param source      the source Thing object from which the StarshipRobot starts.
   * @param destination the destination Thing object to which the StarshipRobot moves.
   * @param speed       the speed of the StarshipRobot.
   */
  public StarshipRobot(Thing source, Thing destination, int speed) {
    super(source.x, source.y, speed, File.separator + "starshipRobot.png");
    this.source = source;
    this.destination = destination;
  }

  /**
   * Draws the StarshipRobot object on the canvas and updates its position based on the source and
   * destination.
   */
  public void draw() {
    go();
    super.draw();
  }

  /**
   * Checks if the StarshipRobot object is overlapping with the given Thing object.
   *
   * @param thing the Thing object to check for overlap.
   * @return true if the StarshipRobot object is overlapping with the given Thing object, false
   * otherwise.
   */
  public boolean isOver(Thing thing) {
    float x1 = x - this.image().width / 2;
    float x2 = x + this.image().width / 2;
    float y1 = y - this.image().height / 2;
    float y2 = y + this.image().height / 2;

    float x3 = thing.x - thing.image().width / 2;
    float x4 = thing.x + thing.image().width / 2;
    float y3 = thing.y - thing.image().height / 2;
    float y4 = thing.y + thing.image().height / 2;

    return (x1 < x4) && (x3 < x2) && (y1 < y4) && (y3 < y2);
  }


  /**
   * Moves the StarshipRobot object towards its destination.
   */
  private void moveTowardsDestination() {
    float dx = destination.x - x; // x-move towards destination
    float dy = destination.y - y; // y-move towards destination
    int d = (int) Math.sqrt(dx * dx + dy * dy); // distance to destination
    if (d != 0) { // move!
      x += speed * dx / d;
      y += speed * dy / d;
    }
  }

  /**
   * Moves the StarshipRobot object towards its destination and switches the source and destination
   * if the StarshipRobot reaches its destination.
   */
  public void go() {
    moveTowardsDestination();
    // switch source and destination if this StarshipRobot reached its destination
    if (this.isOver(this.destination)) {
      Thing d = destination;
      destination = source;
      source = d;
    }
  }
}
