//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Badger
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
 * This class represents a Badger object that extends the MovingThing class and implements the
 * Clickable interface. A Badger object can be drawn on the canvas, can be dragged, and can perform
 * a sequence of dance steps.
 */

public class Badger extends MovingThing implements Clickable {
  private final DanceStep[] danceSteps;
  private boolean isDancing;
  private boolean isDragging;
  private float[] nextDancePosition;
  private static int oldMouseX;
  private static int oldMouseY;
  private int stepIndex;

  /**
   * Constructs a new Badger object with the specified x and y coordinates and dance steps.
   *
   * @param x          the x-coordinate of the Badger object.
   * @param y          the y-coordinate of the Badger object.
   * @param danceSteps the array of dance steps for the Badger object.
   */
  public Badger(float x, float y, DanceStep[] danceSteps) {
    super(x, y, 2, File.separator + "badger.png");
    this.danceSteps = danceSteps;
    this.isDancing = false;
    this.isDragging = false;
    this.nextDancePosition = new float[] {x, y};
    this.stepIndex = 0;

  }

  /**
   * Draws the Badger object on the canvas, dragging the object if necessary, and performing dance
   * steps if the Badger is dancing.
   */
  public void draw() {
    super.draw();
    if (isDragging) {
      drag();
    }
    if (isDancing) {
      dance();
    }
  }

  /**
   * Checks if the Badger object is currently being dragged.
   *
   * @return true if the Badger object is being dragged, false otherwise.
   */
  public boolean isDragging() {
    return isDragging;
  }


  /**
   * Drags the Badger object based on the difference in mouse coordinates. Keeps the Badger object
   * within the canvas boundaries.
   */
  private void drag() {
    int dx = processing.mouseX - oldMouseX;
    int dy = processing.mouseY - oldMouseY;
    x += dx;
    y += dy;

    if (x > 0)
      x = Math.min(x, processing.width);
    else
      x = 0;
    if (y > 0)
      y = Math.min(y, processing.height);
    else
      y = 0;
    oldMouseX = processing.mouseX;
    oldMouseY = processing.mouseY;
  }

  /**
   * Initiates the dragging process for the Badger object.
   */
  public void startDragging() {
    oldMouseX = processing.mouseX;
    oldMouseY = processing.mouseY;
    isDragging = true;
    drag();
  }

  /**
   * Stops the dragging process for the Badger object.
   */
  public void stopDragging() {
    this.isDragging = false;
  }

  /**
   * Handles the mousePressed event for the Badger object. Initiates the dragging process if the
   * Badger object is not dancing.
   */
  @Override
  public void mousePressed() {
    if (!isDancing) {
      startDragging();
    }
  }

  /**
   * Handles the mouseReleased event for the Badger object. Stops the dragging process.
   */
  @Override
  public void mouseReleased() {
    stopDragging();
  }

  /**
   * Moves the Badger object during the dance sequence based on the next dance position.
   *
   * @return true if the distance to the next dance position is less than twice the speed, false
   * otherwise.
   */
  private boolean makeMoveDance() {
    float dx = nextDancePosition[0] - this.x;
    float dy = nextDancePosition[1] - this.y;

    double distance = Math.sqrt(dx * dx + dy * dy);

    double moveRatio = speed / distance;

    this.x += dx * moveRatio;
    this.y += dy * moveRatio;

    isFacingRight = dx > 0;

    return distance < 2 * speed;
  }

  /**
   * Performs the dance sequence by updating the Badger object's position and the step index.
   */
  private void dance() {
    if (makeMoveDance()) {
      nextDancePosition =
          danceSteps[stepIndex].getPositionAfter(nextDancePosition[0], nextDancePosition[1]);
      if (stepIndex == danceSteps.length - 1) {
        stepIndex = 0;
      } else {
        stepIndex++;
      }
    }
  }

  /**
   * Starts the dance sequence for the Badger object.
   */
  public void startDancing() {
    isDancing = true;
    stopDragging();
    stepIndex = 0;
    nextDancePosition =
        danceSteps[stepIndex].getPositionAfter(nextDancePosition[0], nextDancePosition[1]);
  }

  /**
   * Stops the dance sequence for the Badger object.
   */
  public void stopDancing() {
    isDancing = false;
  }
}
