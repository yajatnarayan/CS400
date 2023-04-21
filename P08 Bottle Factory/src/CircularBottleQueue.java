//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    CircularBottleQueue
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
 * CircularBottleQueue is a class that implements a circular queue data structure for Bottle
 * objects. It implements QueueADT and Iterable interfaces.
 */
public class CircularBottleQueue implements QueueADT<Bottle>, Iterable<Bottle> {
  private Bottle[] bottles;
  private int front;
  private int back;
  private int size;

  /**
   * Constructor for the CircularBottleQueue class.
   *
   * @param capacity the maximum number of elements the queue can hold
   * @throws IllegalArgumentException if the capacity is less than or equal to 0
   */
  public CircularBottleQueue(int capacity) throws IllegalArgumentException {
    if (capacity <= 0) {
      throw new IllegalArgumentException();
    }
    bottles = new Bottle[capacity];
    front = -1;
    back = -1;
    size = 0;
  }

  /**
   * Checks if the queue is empty.
   *
   * @return true if the queue is empty, false otherwise
   */
  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * Checks if the queue is full.
   *
   * @return true if the queue is full, false otherwise
   */
  @Override
  public boolean isFull() {
    return size == bottles.length;
  }


  /**
   * Returns the size of the queue.
   *
   * @return the number of elements in the queue
   */
  @Override
  public int size() {
    return size;
  }


  /**
   * Adds a Bottle object to the back of the queue.
   *
   * @param bottle the Bottle object to be added
   * @throws IllegalStateException if the queue is full
   * @throws NullPointerException  if the Bottle object is null
   */
  @Override
  public void enqueue(Bottle bottle) {
    if (isFull()) {
      throw new IllegalStateException();
    }
    if (bottle == null) {
      throw new NullPointerException();
    }

    back = (back + 1) % bottles.length;
    bottles[back] = bottle;
    size++;

    if (front == -1) {
      front = back;
    }
  }


  /**
   * Removes and returns the Bottle object from the front of the queue.
   *
   * @return the Bottle object at the front of the queue
   * @throws NoSuchElementException if the queue is empty
   */
  @Override
  public Bottle dequeue() {
    if (size == 0) {
      throw new NoSuchElementException();
    }

    Bottle ans = bottles[front];
    bottles[front] = null;
    size--;

    if (isEmpty()) {
      front = -1;
      back = -1;
    } else {
      front = (front + 1) % bottles.length;
    }

    return ans;
  }


  /**
   * Returns the Bottle object at the front of the queue without removing it.
   *
   * @return the Bottle object at the front of the queue
   * @throws NoSuchElementException if the queue is empty
   */
  @Override
  public Bottle peek() {
    if (isEmpty()) {
      throw new NoSuchElementException();
    }
    return bottles[front];
  }

  /**
   * Returns a string representation of the queue.
   *
   * @return a string containing the string representation of each Bottle in the queue
   */
  public String toString() {
    Iterator<Bottle> iterator = iterator();
    String ans = "";
    while (iterator.hasNext()) {
      ans += (iterator.next().toString() + "\n");
    }

    return ans;
  }

  /**
   * Creates a deep copy of the queue.
   *
   * @return a new CircularBottleQueue object with the same elements as this queue
   */
  @Override
  public QueueADT<Bottle> copy() {
    CircularBottleQueue copiedQueue = new CircularBottleQueue(bottles.length);
    for (int i = 0; i < size; i++) {
      copiedQueue.enqueue(bottles[i]);
    }
    return copiedQueue;
  }

  /**
   * Returns an iterator for the CircularBottleQueue.
   *
   * @return an iterator for the CircularBottleQueue
   */
  @Override
  public Iterator<Bottle> iterator() {
    BottleQueueIterator iterator = new BottleQueueIterator(this);
    return iterator;
  }
}
