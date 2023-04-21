//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    BottleFactoryTester
// Course:   CS 300 Spring 2023
//
// Author:   Yajat Narayan
// Email:    yjnarayan@wisc.edu
// Lecturer: Hobbes LeGault
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:            NA
// Partner Email:           NA
// Partner Lecturer's Name: NA
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   __ Write-up states that pair programming is allowed for this assignment.
//   __ We have both read and understand the course Pair Programming Policy.
//   __ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This utility class implements tester methods to check the correctness of the implementation of
 * classes defined in p08 Bottle Factory program.
 */
public class BottleFactoryTester {

  /**
   * Ensures the correctness of the constructor and methods defined in the Bottle class
   *
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   * detected
   */
  public static boolean bottleTester() {
    Bottle.resetBottleCounter();

    // test equals method

    // test toString method

    Bottle bottle1 = new Bottle("Blue");
    Bottle bottle2 = new Bottle("Blue");
    Bottle bottle3 = new Bottle("Green");

    // Test equals method
    if (!bottle1.equals(bottle1) || bottle1.equals(bottle2) || bottle1.equals(bottle3)) {
      return false;
    }

    // Test toString method
    String test = bottle1.toString();
    String expected = "SN1Blue:Empty:Open";
    return test.equals(expected);
  }

  /**
   * Ensures the correctness of the constructor and methods defined in the LinkedBottleQueue class
   *
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   * detected
   */
  public static boolean linkedBottleQueueTester() {
    Bottle.resetBottleCounter();

    // Test constructor - verify fields and exception behavior (when capacity is invalid)
    try {
      LinkedBottleQueue invalidQueue = new LinkedBottleQueue(-1);
      System.out.print("HERE");
      return false; // Should not reach this line
    } catch (IllegalArgumentException e) {
      // Expected exception
    } catch (Exception e) {
      return false;
    }

    LinkedBottleQueue queue = new LinkedBottleQueue(10);

    // Test enqueue, dequeue and peek methods using different scenarios
    // 1) All methods on an empty queue
    if (!queue.isEmpty() || queue.isFull() || queue.size() != 0) {
      System.out.print("HERE");
      return false;
    }
    try {
      queue.peek();
      System.out.print("HERE");
      return false;
    } catch (NoSuchElementException e) {
      // Expected exception
    } catch (Exception e) {
      return false;
    }
    try {
      queue.dequeue();
      System.out.print("HERE");
      return false;
    } catch (NoSuchElementException e) {
      // Expected exception
    } catch (Exception e) {
      return false;
    }

    // 2) All methods on a full queue
    for (int i = 0; i < 10; i++) {
      queue.enqueue(new Bottle("Blue"));
    }

    if (queue.isEmpty() || !queue.isFull() || queue.size() != 10) {
      System.out.print("HERE");
      return false;
    }
    try {
      queue.enqueue(new Bottle("Red"));
      System.out.print("HERE");
      return false;
    } catch (IllegalStateException e) {
      // Expected exception
    } catch (Exception e) {
      return false;
    }

    // 3) All methods on a partially filled queue
    queue.dequeue();
    if (queue.isEmpty() || queue.isFull() || queue.size() != 9) {
      System.out.print("HERE");
      return false;
    }

    /* 4) Verify queue contents (using peek and size) after a sequence of
     * enqueue-dequeue and dequeue-enqueue
     */
    queue.enqueue(new Bottle("Red"));
    queue.dequeue();
    queue.enqueue(new Bottle("Green"));
    if (queue.isEmpty() || !queue.isFull() || queue.size() != 10) {
      System.out.print("HERE" + queue.isFull());
      return false;
    }
    Bottle peekedBottle = queue.peek();
    if (!peekedBottle.getSerialNumber().equals("SN3Blue")) {
      System.out.println(queue);
      System.out.print(peekedBottle.getSerialNumber());
      return false;
    }

    // 5) Enqueue until queue is full and dequeue until queue is empty
    while (!queue.isEmpty()) {
      queue.dequeue();
    }
    if (!queue.isEmpty() || queue.isFull() || queue.size() != 0) {
      return false;
    }

    // Test copy method
    queue.enqueue(new Bottle("Blue"));
    queue.enqueue(new Bottle("Red"));
    LinkedBottleQueue copiedQueue = (LinkedBottleQueue) queue.copy();
    if (copiedQueue.size() != queue.size() || !copiedQueue.peek().equals(queue.peek())) {
      System.out.println("here");

      return false;
    }

    // Test toString method
    String queueString = queue.toString();
    String expectedString = "SN14Blue:Empty:Open\nSN15Red:Empty:Open\n";
    if (!queueString.equals(expectedString)) {
      System.out.println(queueString);

      return false;
    }

    return true;
  }

  /**
   * Ensures the correctness of the constructor and methods defined in the CircularBottleQueue
   * class
   *
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   * detected
   */
  public static boolean circularBottleQueueTester() {

    // test constructor - verify fields and exception behavior
    try {
      CircularBottleQueue invalidQueue = new CircularBottleQueue(-1);
      return false;
    } catch (IllegalArgumentException e) {
    }

    /* test enqueue, dequeue and peek methods using different scenarios
     * 1) all 3 methods on an empty queue
     * 2) all 3 methods on a full queue
     * 3) all 3 methods on a partially filled queue
     * 4) Verify queue contents and size after a sequence of enqueue-dequeue and
     *    dequeue-enqueue
     * 5) Enqueue until queue is full and dequeue until queue is empty
     */

    // test copy method

    // test toString method

    CircularBottleQueue queue = new CircularBottleQueue(3);

    try {
      queue.peek();
      return false;
    } catch (NoSuchElementException e) {
    }

    try {
      queue.dequeue();
      return false;
    } catch (NoSuchElementException e) {
    }

    Bottle b1 = new Bottle("Red");
    Bottle b2 = new Bottle("Green");
    Bottle b3 = new Bottle("Blue");

    queue.enqueue(b1);
    queue.enqueue(b2);
    queue.enqueue(b3);

    try {
      queue.enqueue(new Bottle("Yellow"));
      return false;
    } catch (IllegalStateException e) {
    }

    if (!queue.peek().equals(b1)) {
      return false;
    }

    if (!queue.dequeue().equals(b1)) {
      return false;
    }

    queue.dequeue();
    queue.enqueue(new Bottle("Yellow"));

    if (!queue.peek().equals(b3)) {
      return false;
    }

    queue.dequeue();
    queue.enqueue(new Bottle("Purple"));
    queue.enqueue(new Bottle("Orange"));

    if (queue.size() != 3) {
      System.out.println("Here");
      return false;
    }

    queue.dequeue();
    queue.dequeue();
    queue.dequeue();

    if (!queue.isEmpty()) {
      System.out.println("Here");
      return false;
    }

    queue.enqueue(b1);
    queue.enqueue(b2);
    QueueADT<Bottle> copiedQueue = queue.copy();

    if (copiedQueue.size() != queue.size() || !copiedQueue.peek().equals(queue.peek())) {
      System.out.println("Here");
      return false;
    }

    String expectedString = b1 + "\n" + b2 + "\n";
    if (!queue.toString().equals(expectedString)) {
      System.out.println("Here");
      return false;
    }

    return true;
  }

  /**
   * Ensures the correctness of the constructor and methods defined in the BottleQueueIterator
   * class
   *
   * @return true if the tester verifies a correct functionality and false if at least one bug is
   * detected
   */
  public static boolean bottleQueueIteratorTester() {
    Bottle.resetBottleCounter();

    /*
     *  test 01: Create a LinkedBottleQueue with at least n bottles and
     *  use the bottleQueueIterator to traverse the queue. Verify if all
     *  the bottles are returned correctly
     */
    LinkedBottleQueue linkedQueue = new LinkedBottleQueue(5);
    for (int i = 0; i < 5; i++) {
      Bottle bottle = new Bottle("Blue");
      linkedQueue.enqueue(bottle);
    }

    Iterator<Bottle> linkedQueueIterator = linkedQueue.iterator();
    int linkedQueueCount = 0;
    while (linkedQueueIterator.hasNext()) {
      linkedQueueCount++;
      linkedQueueIterator.next();
    }

    if (linkedQueueCount != 5) {
      return false;
    }
    /*
     *  test 02: Create a CircularBottleQueue with at least n bottles and
     *  use the bottleQueueIterator to traverse the queue. Verify if all
     *  the bottles are returned correctly
     */

    LinkedBottleQueue linkedQueueTest3 = new LinkedBottleQueue(3);
    for (int i = 0; i < 3; i++) {
      Bottle bottle = new Bottle("Green");
      linkedQueueTest3.enqueue(bottle);
    }

    Iterator<Bottle> linkedQueueIteratorTest3 = linkedQueueTest3.iterator();
    while (linkedQueueIteratorTest3.hasNext()) {
      linkedQueueIteratorTest3.next();
    }

    if (linkedQueueTest3.isEmpty()) {
      return false;
    }

    CircularBottleQueue circularQueueTest3 = new CircularBottleQueue(3);
    for (int i = 0; i < 3; i++) {
      Bottle bottle = new Bottle("Yellow");
      circularQueueTest3.enqueue(bottle);
    }

    Iterator<Bottle> circularQueueIteratorTest3 = circularQueueTest3.iterator();
    while (circularQueueIteratorTest3.hasNext()) {
      circularQueueIteratorTest3.next();
    }

    return !circularQueueTest3.isEmpty();
  }

  /**
   * Runs all the tester methods defined in this class.
   *
   * @return true if no bugs are detected.
   */
  public static boolean runAllTests() {
    System.out.println("bottleTester: " + (bottleTester() ? "Pass" : "Failed!"));
    System.out.println(
        "bottleQueueIterator: " + (bottleQueueIteratorTester() ? "Pass" : "Failed!"));
    System.out.println(
        "linkedBottleQueueTester: " + (linkedBottleQueueTester() ? "Pass" : "Failed!"));
    System.out.println(
        "circularBottleQueueTester: " + (circularBottleQueueTester() ? "Pass" : "Failed!"));

    return bottleTester() && bottleQueueIteratorTester() && linkedBottleQueueTester() && circularBottleQueueTester();
  }

  /**
   * Main method to run this tester class.
   *
   * @param args list of input arguments if any
   */
  public static void main(String[] args) {
    System.out.println("runAllTests: " + (runAllTests() ? "Pass" : "Failed!"));
  }

}
