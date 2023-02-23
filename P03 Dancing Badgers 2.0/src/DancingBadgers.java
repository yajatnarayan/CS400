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


import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Random;

import processing.core.PImage;

/**
 * This is the main class for the p03 Dancing Bangers II program
 */
public class DancingBadgers {

  private static PImage backgroundImage; // backgound image
  private static ArrayList<Badger> badgers; // array storing badger objects
  private static Random randGen; // Generator of random numbers
  private static int badgersCountMax;
  private static ArrayList<Thing> things;
  private static ArrayList<StarshipRobot> robots;


  /**
   * Driver method to run this graphic application
   *
   * @param args
   */
  public static void main(String[] args) {
    Utility.runApplication();
  }

  /**
   * Defines initial environment properties of this graphic application
   */
  public static void setup() {
    backgroundImage = Utility.loadImage("images" + File.separator + "background.png");
    badgers = new ArrayList<Badger>();
    randGen = new Random();
    badgersCountMax = 5;

    Thing.setProcessing();
    StarshipRobot.setProcessing();

    things = new ArrayList<Thing>();

    Thing thing1 = new Thing(50, 50, "target.png");
    Thing thing2 = new Thing(750, 550, "target.png");
    Thing thing3 = new Thing(750, 50, "shoppingCounter.png");
    Thing thing4 = new Thing(50, 550, "shoppingCounter.png");

    things.add(thing1);
    things.add(thing2);
    things.add(thing3);
    things.add(thing4);

    robots = new ArrayList<StarshipRobot>();

    StarshipRobot one = new StarshipRobot(thing3, thing1, 3);
    StarshipRobot two = new StarshipRobot(thing4, thing2, 3);

    robots.add(one);
    robots.add(two);
  }


  /**
   * Callback method that draws and updates the application display window. This method runs in an
   * infinite loop until the program exits.
   */
  public static void draw() {
    Utility.background(Utility.color(255, 218, 185));
    Utility.image(backgroundImage, Utility.width() / 2, Utility.height() / 2);

    for (int i = 0; i < things.size(); i++)
      things.get(i).draw();

    for (int i = 0; i < badgers.size(); i++)
      badgers.get(i).draw();

    for (int i = 0; i < robots.size(); i++) {
      robots.get(i).draw();
    }
  }

  /**
   * Callback method called each time the user presses the mouse
   */
  public static void mousePressed() {
    for (int i = 0; i < badgers.size(); i++)
      if (badgers.get(i).isMouseOver()) {
        badgers.get(i).startDragging();
        break;
      }
  }

  /**
   * Callback method called each time the mouse is released
   */
  public static void mouseReleased() {
    for (int i = 0; i < badgers.size(); i++)
      badgers.get(i).stopDragging();
  }


  /**
   * Callback method called each time the user presses a key
   */
  public static void keyPressed() {

    switch (Character.toUpperCase(Utility.key())) {
      case 'B': // add new badgers as long as the maximum numbers of badgers allowed to be
        // present in the field is not reached
        if (badgers.size() != 5) {
          badgers.add(
              new Badger(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height())));
          break;
        }

        break;

      case 'R': // delete the badger being pressed
        for (int i = 0; i < badgers.size(); i++) {
          if (badgers.get(i).isMouseOver()) {
            badgers.remove(i);
            break;
          }
        }
        break;
    }
  }
}

