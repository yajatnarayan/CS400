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
// Partner Name:            none
// Partner Email:           none
// Partner Lecturer's Name: none
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   ___ Write-up states that pair programming is allowed for this assignment.
//   ___ We have both read and understand the course Pair Programming Policy.
//   ___ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////


import processing.core.PImage;
import java.io.File;
import java.util.Random;
import processing.core.PApplet;

/**
 * This class simulates badgers dancing around on a court.
 */
public class DancingBadgers {
  private static PImage backgroundImage; // PImage object that represents the
  // background image
  private static Badger[] badgers; // perfect size array storing the badgers
  // present in this application
  private static Random randGen; // Generator of random numbers


  /**
   * The `setup` method initializes the random number generator, loads the background image, and
   * creates an array of Badger objects.
   */
  public static void setup() {
    randGen = new Random();

    //Utility.background(randGen.nextInt());

    // load the image of the background
    backgroundImage = Utility.loadImage("images" + File.separator + "background.png");
    badgers = new Badger[5];
    /*badgers[0] = new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
    badgers[1] = new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
    badgers[2] = new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
    badgers[3] = new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
    badgers[4] = new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));

     */

  }

  /**
   * The `draw` method sets the background color, draws the background image, and then iterates
   * through the array of Badger objects, drawing each one.
   */
  public static void draw() {
    Utility.background(Utility.color(255, 218, 185));

    // Draw the background image to the center of the screen
    Utility.image(backgroundImage, Utility.width() / 2, Utility.height() / 2);

    for (int i = 0; i <= badgers.length - 1; i++) {
      if (badgers[i] != null) {
        badgers[i].draw();
      }
    }
  }

  /**
   * Checks if the mouse is over a specific Badger whose reference is provided as input parameter
   *
   * @param Badger reference to a specific Badger object
   * @return true if the mouse is over the specific Badger object passed as input (i.e. over the
   * image of the Badger), false otherwise
   */
  public static boolean isMouseOver(Badger Badger) {
    PImage badger = Badger.image();

    if (Badger == null) {
      return false;
    }

    float centerX = Badger.getX();
    float centerY = Badger.getY();

    float mouseX = Utility.mouseX();
    float mouseY = Utility.mouseY();


    return (mouseX <= centerX + badger.width / 2) &&
           (mouseX >= centerX - badger.width / 2) &&
           (mouseY <= centerY + badger.height / 2) &&
           (mouseY >= centerY - badger.height / 2);
  }

  /**
   * Callback method called each time the user presses the mouse
   */
  public static void mousePressed() {
    for (int i = 0; i <= badgers.length - 1; i++) {
      if (badgers[i] != null && isMouseOver(badgers[i])) {
        badgers[i].startDragging();
      }
    }

  }

  /**
   * Callback method called each time the mouse is released
   */
  public static void mouseReleased() {
    for (int i = 0; i <= badgers.length - 1; i++) {
      if (badgers[i] != null) {
        badgers[i].stopDragging();
      }
    }

  }

  /**
   * Callback method called each time the user presses a key
   */
  public static void keyPressed() {
    if (Utility.key() == 'b' || Utility.key() == 'B') {
      for (int i = 0; i <= badgers.length - 1; i++) {
        if (badgers[i] == null) {
          badgers[i] =
              new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
          break;
        }
      }
    }
    if (Utility.key() == 'r' || Utility.key() == 'R') {
      for (int i = 0; i <= badgers.length - 1; i++) {
        if (badgers[i] != null) {
          if (isMouseOver(badgers[i])) {
            badgers[i] = null;
            break;
          }
        }
      }
    }
  }

  public static void main(String[] args) {
    Utility.runApplication(); // starts the application

  }
}
