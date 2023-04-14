import java.util.Iterator;
import java.util.NoSuchElementException;
//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    ChronoTwiterator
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

/**
 * This class implements the Iterator interface to iterate over a linked list of tweets in
 * chronological order.
 */
public class ChronoTwiterator implements Iterator<Tweet> {
  private TweetNode next;

  /**
   * Creates a new ChronoTwiterator object starting from the specified TweetNode.
   *
   * @param startNode The starting TweetNode for the iterator
   */
  public ChronoTwiterator(TweetNode startNode) {
    this.next = startNode;
  }

  /**
   * Returns true if there is another tweet to iterate over, false otherwise.
   *
   * @return true if there is another tweet to iterate over, false otherwise
   */
  @Override
  public boolean hasNext() {
    return next != null;
  }

  /**
   * Returns the next tweet in the iteration.
   *
   * @return the next tweet in the iteration
   * @throws NoSuchElementException if there are no more tweets to iterate over
   */
  @Override
  public Tweet next() throws NoSuchElementException {
    if (next == null) {
      throw new NoSuchElementException("No more tweets to iterate");
    }

    Tweet currentTweet = next.getTweet();
    next = next.getNext();
    return currentTweet;
  }
}
