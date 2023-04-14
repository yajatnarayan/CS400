import java.util.Iterator;
import java.util.NoSuchElementException;
//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    RatioTwiterator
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
 * This class implements the Iterator interface to iterate over a linked list of tweets with a
 * certain threshold of likes ratio.
 */
public class RatioTwiterator extends Object implements Iterator<Tweet> {
  private TweetNode next;
  private final double THRESHOLD;

  /**
   * Creates a new RatioTwiterator object starting from the specified TweetNode and threshold.
   *
   * @param startNode The starting TweetNode for the iterator
   * @param threshold The threshold for the likes ratio
   */
  public RatioTwiterator(TweetNode startNode, double threshold) {
    this.next = startNode;
    this.THRESHOLD = threshold;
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
   * Returns the next tweet in the iteration that satisfies the threshold of likes ratio.
   *
   * @return the next tweet in the iteration that satisfies the threshold of likes ratio
   * @throws NoSuchElementException if there are no more tweets to iterate over
   */
  @Override
  public Tweet next() throws NoSuchElementException {
    if (next == null) {
      throw new NoSuchElementException("No more tweets to iterate");
    }
    if (next.getTweet().getLikesRatio() >= THRESHOLD) {
      Tweet tweet = next.getTweet();
      next = next.getNext();
      return tweet;
    }

    next = next.getNext();
    return next();
  }

}
