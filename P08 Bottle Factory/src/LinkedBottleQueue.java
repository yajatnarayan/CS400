//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    LinkedBottleQueue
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
 * LinkedBottleQueue is a class that implements a queue data structure for Bottle objects using a
 * singly-linked list. It implements Iterable and QueueADT interfaces.
 */
public class LinkedBottleQueue implements Iterable<Bottle>, QueueADT<Bottle> {
  private LinkedNode<Bottle> front;
  private LinkedNode<Bottle> back;
  private int size;
  private int capacity;

  /**
   * Constructor for the LinkedBottleQueue class.
   *
   * @param capacity the maximum number of elements the queue can hold
   * @throws IllegalArgumentException if the capacity is less than or equal to 0
   */
  public LinkedBottleQueue(int capacity) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("Capacity must be positive.");
    }
    this.capacity = capacity;
    front = null;
    back = null;
    size = 0;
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
   * Checks if the queue is empty.
   *
   * @return true if the queue is empty, false otherwise
   */
  @Override
  public boolean isEmpty() {
    return front == null;
  }

  /**
   * Checks if the queue is full.
   *
   * @return true if the queue is full, false otherwise
   */
  @Override
  public boolean isFull() {
    return size >= capacity;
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
      throw new IllegalStateException("Queue is full.");
    }
    if (bottle == null) {
      throw new NullPointerException("Bottle cannot be null.");
    }

    LinkedNode<Bottle> newNode = new LinkedNode<>(bottle);

    if (isEmpty()) {
      front = newNode;
      back = front;
    } else {
      back.setNext(newNode);
      back = newNode;
    }
    size++;
  }

  /**
   * Removes and returns the Bottle object from the front of the queue.
   *
   * @return the Bottle object at the front of the queue
   * @throws NoSuchElementException if the queue is empty
   */
  @Override
  public Bottle dequeue() {
    if (isEmpty()) {
      throw new NoSuchElementException("queue is empty");
    }

    Bottle bottle = front.getData();
    front = front.getNext();

    if (front == null) {
      back = null;
    }
    size--;

    return bottle;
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
      throw new NoSuchElementException("queue is empty");
    }
    Bottle bottle = front.getData();

    return bottle;
  }

  /**
   * Creates a deep copy of the queue.
   *
   * @return a new LinkedBottleQueue object with the same elements as this queue
   */
  @Override
  public QueueADT<Bottle> copy() {
    LinkedBottleQueue queue = new LinkedBottleQueue(capacity);
    LinkedNode<Bottle> node = front;

    if (node != null) {
      while (node != null) {
        queue.enqueue(node.getData());
        node = node.getNext();
      }
    }
    return queue;
  }

  /**
   * Returns an iterator for the LinkedBottleQueue.
   *
   * @return an iterator for the LinkedBottleQueue
   */
  @Override
  public Iterator<Bottle> iterator() {
    BottleQueueIterator iterator = new BottleQueueIterator(this);
    return iterator;
  }
}
