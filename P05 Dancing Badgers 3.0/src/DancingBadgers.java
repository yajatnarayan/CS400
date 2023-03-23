//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    DancingBadgers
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
import java.util.Random;
import java.util.ArrayList;
import java.io.File;

import processing.core.PApplet;
import processing.core.PImage;


/**
 * This class represents a graphic application of Dancing Badgers. It extends PApplet to make use of
 * Processing's functionalities. The application displays badgers dancing according to a sequence of
 * predefined dance steps.
 */

public class DancingBadgers extends PApplet {

  private static PImage backgroundImage;
  private static int badgersCountMax;
  private boolean danceShowOn;
  private static Random randGen;
  private static ArrayList<Thing> things;

  // array storing badgers dance show steps
  private static final DanceStep[] badgersDanceSteps =
      new DanceStep[] {DanceStep.LEFT, DanceStep.RIGHT, DanceStep.RIGHT, DanceStep.LEFT,
          DanceStep.DOWN, DanceStep.LEFT, DanceStep.RIGHT, DanceStep.RIGHT, DanceStep.LEFT,
          DanceStep.UP};
  // array storing the positions of the dancing badgers at the start of the dance show
  private static final float[][] startDancePositions =
      new float[][] {{300, 250}, {364, 250}, {428, 250}, {492, 250}, {556, 250}};

  /**
   * Defines initial environment properties of this graphic application. This method initializes all
   * the data fields defined in this class.
   */
  @Override
  public void setup() {
    danceShowOn = false;
    this.getSurface().setTitle("P5 Dancing Badgers"); // displays the title of the screen
    this.textAlign(3, 3); // sets the alignment of the text
    this.imageMode(3); // interprets the x and y position of an image to its center
    this.focused = true; // confirms that this screen is "focused", meaning
    this.backgroundImage = loadImage("images" + File.separator + "background.png");
    this.randGen = new Random();
    this.badgersCountMax = 5;

    Thing.setProcessing(this);
    Badger.setProcessing(this);

    things = new ArrayList<Thing>();

    // create 4 Things and add them to the things list
    things.add(new Thing(50, 50, "target.png"));
    things.add(new Thing(750, 550, "target.png"));
    things.add(new Thing(750, 50, "shoppingCounter.png"));
    things.add(new Thing(50, 550, "shoppingCounter.png"));
    // it is active and will accept mouse and keyboard input.
    // TODO complete the implementation of this method
    // create 2 startship robots and add them to the robots list
    things.add(new StarshipRobot(things.get(2), things.get(0), 3));
    things.add(new StarshipRobot(things.get(3), things.get(1), 5));

    things.add(new Basketball(50, 300));
    things.add(new Basketball(750, 300));

  }

  /**
   * Sets the size of the display window of this graphic application
   */
  @Override
  public void settings() {
    this.size(800, 600);
  }

  /**
   * This method is called in a loop to continuously draw the scene on the canvas. It renders the
   * background image and draws all the things.
   */
  @Override
  public void draw() {
    background(color(255, 218, 185));
    image(backgroundImage, width / 2, height / 2);
    for (int i = 0; i < things.size(); i++)
      things.get(i).draw();


  }

  /**
   * This method is called whenever a key is pressed. It provides functionality for adding or
   * removing badgers, clearing moving things, starting or stopping the dance show based on the key
   * pressed.
   */
  public void keyPressed() {
    switch (Character.toUpperCase(key)) {
      case 'B': // add new badgers as long as the maximum numbers of badgers allowed to be
        // present in the field is not reached
        if (badgersCountMax > badgersCount() && !danceShowOn) {
          things.add(
              new Badger(randGen.nextInt(width), randGen.nextInt(height), badgersDanceSteps));
        }
        break;
      case 'R': // delete the badger being pressed
        for (int i = 0; i < things.size(); i++) {
          if (!danceShowOn && things.get(i).isMouseOver() && things.get(i) instanceof Badger) {
            things.remove(i);
            break;
          }
        }
        break;
      case 'C':
        for (int i = things.size() - 1; i >= 0; i--) {
          if (things.get(i) instanceof MovingThing) {
            things.remove(i);
          }
        }
        danceShowOn = false;
        break;
      case 'D':
        danceShowOn = true;
        setStartDancePositions();
        for (int i = 0; i < things.size(); i++) {
          if (things.get(i) instanceof Badger) {
            ((Badger) things.get(i)).startDancing();
          }
        }
        break;
      case 'S':
        danceShowOn = false;
        for (int i = 0; i < things.size(); i++) {
          if (things.get(i) instanceof Badger) {
            ((Badger) things.get(i)).stopDancing();
          }
        }
        break;
    }
  }


  /**
   * This method is called when the mouse is pressed. It detects if any badger or moving thing is
   * clicked and starts dragging it.
   */
  public void mousePressed() {
    // traverse the list of badgers abd start dragging the first clicked one
    for (int i = 0; i < things.size(); i++) {
      if (things.get(i).isMouseOver() && things.get(i) instanceof Clickable) {
        ((Clickable) things.get(i)).mousePressed();
        break;
      }
    }
  }

  /**
   * This method is called when the mouse is released. It stops dragging any badger or moving thing
   * that is being dragged.
   */
  public void mouseReleased() {
    // traverse the list of badgers and stop dragging any badger
    for (int i = 0; i < things.size(); i++) {
      if (things.get(i) instanceof Clickable) {
        ((Clickable) things.get(i)).mouseReleased();
        break;
      }
    }
  }


  /**
   * Sets the starting positions for the dancing badgers. It removes the current badgers and adds
   * new ones at the specified starting positions.
   */
  private void setStartDancePositions() {
    int badgersDancing = 0;
    for (int i = things.size() - 1; i >= 0; i--) {
      if (things.get(i) instanceof Badger) {
        things.remove(i);
        things.add(new Badger(startDancePositions[badgersDancing][0],
            startDancePositions[badgersDancing][1], badgersDanceSteps));
        badgersDancing++;
        if (badgersDancing >= startDancePositions.length) {
          break;
        }
      }
    }
  }

  /**
   * Counts the number of badgers currently on the canvas.
   *
   * @return the number of badgers.
   */
  public int badgersCount() {
    int count = 0;
    for (int i = 0; i < things.size(); i++) {
      if (things.get(i) instanceof Badger) {
        count++;
      }
    }
    return count; // Placeholder value
  }


  /**
   * The main method for the DancingBadgers application. It launches the PApplet with the
   * DancingBadgers class.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {
    PApplet.main("DancingBadgers");
  }

}
