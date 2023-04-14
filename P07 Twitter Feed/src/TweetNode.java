//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    TweetNode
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
 * The TweetNode class represents a node in a linked list of tweets.
 */
public class TweetNode extends Object {

  private TweetNode nextTweet;

  private Tweet tweet;

  /**
   * Creates a new TweetNode object with the given Tweet.
   *
   * @param tweet the tweet associated with this node
   */
  public TweetNode(Tweet tweet) {
    this.tweet = tweet;
  }

  /**
   * Creates a new TweetNode object with the given Tweet and next TweetNode.
   *
   * @param tweet the tweet associated with this node
   * @param next  the next TweetNode in the linked list
   */
  public TweetNode(Tweet tweet, TweetNode next) {
    this.tweet = tweet;
    this.nextTweet = next;
  }

  /**
   * Gets the tweet associated with this node.
   *
   * @return the tweet associated with this node
   */
  public Tweet getTweet() {
    return tweet;
  }

  /**
   * Gets the next TweetNode in the linked list.
   *
   * @return the next TweetNode in the linked list
   */
  public TweetNode getNext() {
    return nextTweet;
  }

  /**
   * Sets the next TweetNode in the linked list.
   *
   * @param next the next TweetNode in the linked list
   */
  public void setNext(TweetNode next) {
    this.nextTweet = next;
  }
}
