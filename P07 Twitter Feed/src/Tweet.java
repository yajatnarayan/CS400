import java.util.Calendar;
import java.util.Date;
//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Tweet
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
 * The Tweet class represents a tweet made by a user.
 */
public class Tweet {

  private static final int MAX_LENGTH = 280;

  private static Calendar dateGenerator;

  private User user;

  private String text;

  private int numLikes;

  private int numRetweets;

  private Date timestamp;

  /**
   * Creates a new Tweet object with the given user and text content.
   *
   * @param user the user who made the tweet
   * @param text the text content of the tweet
   * @throws NullPointerException     if either user or text is null
   * @throws IllegalStateException    if dateGenerator is null
   * @throws IllegalArgumentException if text exceeds the maximum length of MAX_LENGTH characters
   */
  public Tweet(User user, String text) {
    if (user == null || text == null) {
      throw new NullPointerException("User and text must not be null.");
    }
    if (dateGenerator == null) {
      throw new IllegalStateException("Date generator must be initialized.");
    }
    if (text.length() > MAX_LENGTH) {
      throw new IllegalArgumentException(
          "Text exceeds the maximum length of " + MAX_LENGTH + " characters.");
    }

    this.user = user;
    this.text = text;
    this.numLikes = 0;
    this.numRetweets = 0;
    this.timestamp = dateGenerator.getTime();
  }

  /**
   * Sets the calendar object to be used for tweet timestamp generation.
   *
   * @param c the calendar object to be used for tweet timestamp generation
   */
  public static void setCalendar(Calendar c) {
    dateGenerator = c;
  }

  /**
   * Gets the text content of the tweet.
   *
   * @return the text content of the tweet
   */
  public String getText() {
    return text;
  }

  /**
   * Gets the total engagement (likes + retweets) of the tweet.
   *
   * @return the total engagement of the tweet
   */
  public int getTotalEngagement() {
    return numLikes + numRetweets;
  }

  /**
   * Returns whether or not the user who made the tweet is verified.
   *
   * @return true if the user is verified, false otherwise
   */
  public boolean isUserVerified() {
    return user.isVerified();
  }

  /**
   * Gets the like ratio of the tweet.
   *
   * @return the like ratio of the tweet, or -1 if there is no engagement on the tweet
   */
  public double getLikesRatio() {
    int totalEngagement = getTotalEngagement();
    if (totalEngagement == 0) {
      return -1;
    }
    return (double) numLikes / totalEngagement;
  }

  /**
   * Increases the number of likes the tweet has received by one.
   */
  public void like() {
    numLikes++;
  }

  /**
   * Increases the number of retweets the tweet has received by one.
   */
  public void retweet() {
    numRetweets++;
  }

  /**
   * Determines whether this Tweet object is equal to another object.
   *
   * @param o the object to compare this Tweet object to
   * @return true if the given object is equal to this Tweet object, false otherwise
   */
  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    Tweet otherTweet = (Tweet) o;
    return text.equals(otherTweet.text) && timestamp.equals(otherTweet.timestamp) && user.toString()
        .equals(otherTweet.user.toString());
  }

  /**
   * Returns a string representation of the tweet object.
   *
   * @return a string representation of the tweet object, including the user who made the tweet, the
   * timestamp of the tweet, the text content of the tweet, and the number of likes and retweets the
   * tweet has received
   */
  @Override
  public String toString() {
    return "tweet from " + user.toString() + " at " + timestamp + ":\n" + "-- " + text + "\n-- likes: " + numLikes + "\n-- retweets: " + numRetweets;
  }
}
