import java.util.Iterator;
import java.util.NoSuchElementException;
//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    TwitterFeed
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
 * The TwitterFeed class represents a linked list of tweets.
 */
public class TwitterFeed extends Object implements ListADT, Iterable<Tweet> {

  private TweetNode head;

  private TweetNode tail;

  private TimelineMode mode;

  private static double ratio;

  private int size;

  /**
   * Creates a new TwitterFeed object with no tweets.
   */
  public TwitterFeed() {
    this.head = null;
    this.mode = TimelineMode.CHRONOLOGICAL;
    ratio = 0.5;
    this.tail = null;
  }

  /**
   * Gets the size of the TwitterFeed.
   *
   * @return the size of the TwitterFeed
   */
  @Override
  public int size() {
    return size;
  }

  /**
   * Determines whether the TwitterFeed is empty.
   *
   * @return true if the TwitterFeed is empty, false otherwise
   */
  @Override
  public boolean isEmpty() {
    return head == null && size == 0;
  }

  /**
   * Determines whether the TwitterFeed contains a given object.
   *
   * @param findObject the object to search for in the TwitterFeed
   * @return true if the TwitterFeed contains the given object, false otherwise
   */
  @Override
  public boolean contains(Object findObject) {
    TweetNode test = head;
    while (test != null) {
      if (test.getTweet().equals(findObject)) {
        return true;
      }
      test = test.getNext();
    }
    return false;
  }

  /**
   * Gets the index of a given object in the TwitterFeed.
   *
   * @param findObject the object to search for in the TwitterFeed
   * @return the index of the given object in the TwitterFeed, or -1 if the object is not found
   */
  @Override
  public int indexOf(Object findObject) {
    int index = 0;

    TweetNode test = head;
    while (test != null) {
      if (test.getTweet().equals(findObject)) {
        return index;
      }
      test = test.getNext();
      index++;
    }
    return -1;
  }

  /**
   * Gets the Tweet at a given index in the TwitterFeed.
   *
   * @param index the index of the Tweet to get
   * @return the Tweet at the given index in the TwitterFeed
   * @throws IndexOutOfBoundsException if the index is out of bounds
   */
  @Override
  public Tweet get(int index) throws IndexOutOfBoundsException {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Invalid index");
    }

    TweetNode tweet = head;

    for (int i = 0; i < index; i++) {
      tweet = tweet.getNext();
    }

    return tweet.getTweet();
  }

  /**
   * Gets the head Tweet in the TwitterFeed.
   *
   * @return the head Tweet in the TwitterFeed
   * @throws NoSuchElementException if the TwitterFeed is empty
   */
  public Tweet getHead() throws NoSuchElementException {
    if (isEmpty()) {
      throw new NoSuchElementException("TwitterFeed is empty");
    }
    return head.getTweet();
  }

  /**
   * Gets the tail Tweet in the TwitterFeed.
   *
   * @return the tail Tweet in the TwitterFeed
   * @throws NoSuchElementException if the TwitterFeed is empty
   */
  public Tweet getTail() throws NoSuchElementException {
    if (isEmpty()) {
      throw new NoSuchElementException("TwitterFeed is empty");
    }
    return tail.getTweet();
  }

  /**
   * Adds a Tweet to the end of the TwitterFeed.
   *
   * @param newObject the Tweet to add to the TwitterFeed
   */
  @Override
  public void addLast(Object newObject) {
    TweetNode node = new TweetNode((Tweet) newObject);
    if (isEmpty()) {
      head = node;
      tail = head;
    } else {
      tail.setNext(node);
      tail = node;
    }
    size++;
  }

  /**
   * Adds a Tweet to the beginning of the TwitterFeed.
   *
   * @param newObject the Tweet to add to the TwitterFeed
   */
  @Override
  public void addFirst(Object newObject) {
    TweetNode node = new TweetNode((Tweet) newObject);
    if (isEmpty()) {
      head = node;
      tail = head;
    } else {
      node.setNext(head);
      head = node;
    }
    size++;
  }

  /**
   * Adds a Tweet to a specific index in the TwitterFeed.
   *
   * @param index     the index at which to add the Tweet
   * @param newObject the Tweet to add to the TwitterFeed
   * @throws IndexOutOfBoundsException if the index is out of bounds
   */
  @Override
  public void add(int index, Object newObject) throws IndexOutOfBoundsException {
    if (index < 0 || index > size) {
      throw new IndexOutOfBoundsException("Invalid index");
    }
    if (index == 0) {
      addFirst(newObject);
    } else if (index == size) {
      addLast(newObject);
    } else {
      TweetNode newNode = new TweetNode((Tweet) newObject);
      TweetNode current = head;
      for (int i = 0; i < index - 1; i++) {
        current = current.getNext();
      }
      newNode.setNext(current.getNext());
      current.setNext(newNode);
      size++;
    }
  }

  /**
   * Deletes the Tweet at a given index in the TwitterFeed.
   *
   * @param index the index of the Tweet to delete
   * @return the Tweet that was deleted
   * @throws IndexOutOfBoundsException if the index is out of bounds
   */
  @Override
  public Object delete(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Invalid index");
    }

    Tweet tweet;
    if (index == 0) {
      tweet = head.getTweet();
      head = head.getNext();
      if (head == null) {
        tail = null;
      }
    } else {
      TweetNode current = head;
      for (int i = 0; i < index - 1; i++) {
        current = current.getNext();
      }
      tweet = current.getNext().getTweet();
      current.setNext(current.getNext().getNext());
      if (current.getNext() == null) {
        tail = current;
      }
    }
    size--;
    return tweet;
  }

  /**
   * Sets the mode in which the TwitterFeed is being displayed.
   *
   * @param m the mode in which to display the TwitterFeed
   */
  public void setMode(TimelineMode m) {
    mode = m;
  }

  /**
   * Returns an iterator over the Tweets in the TwitterFeed.
   *
   * @return an iterator over the Tweets in the TwitterFeed
   */
  @Override
  public Iterator<Tweet> iterator() {
    if (mode == TimelineMode.CHRONOLOGICAL) {
      return new ChronoTwiterator(this.head);
    }
    if (mode == TimelineMode.VERIFIED_ONLY) {
      return new VerifiedTwiterator(this.head);
    }
    if (mode == TimelineMode.LIKE_RATIO) {
      return new RatioTwiterator(this.head, ratio);
    }
    return null;
  }
}
