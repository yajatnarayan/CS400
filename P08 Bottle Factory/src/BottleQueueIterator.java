//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    BottleQueueIterator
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
 * BottleQueueIterator is a class that implements an iterator for queues of Bottle objects. It is
 * designed to work with the QueueADT interface.
 */
public class BottleQueueIterator extends Object implements Iterator<Bottle> {
  private QueueADT<Bottle> bottleQueue;

  /**
   * Constructor for the BottleQueueIterator class.
   *
   * @param queue the queue to be iterated over
   * @throws IllegalArgumentException if the queue is null
   */
  public BottleQueueIterator(QueueADT<Bottle> queue) throws IllegalArgumentException {
    if (queue == null) {
      throw new IllegalArgumentException();
    }
    this.bottleQueue = queue.copy();

  }

  /**
   * Checks if the iterator has more elements to return.
   *
   * @return true if there are more elements, false otherwise
   */
  @Override
  public boolean hasNext() {
    return !bottleQueue.isEmpty();
  }

  /**
   * Returns the next Bottle object in the iterator.
   *
   * @return the next Bottle object in the iterator
   * @throws NoSuchElementException if there are no more elements to return
   */
  @Override
  public Bottle next() {
    if (!hasNext()) {
      throw new NoSuchElementException();
    }
    return bottleQueue.dequeue();
  }
}
