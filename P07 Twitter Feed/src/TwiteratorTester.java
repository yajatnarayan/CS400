import java.util.Calendar;
import java.util.Iterator;
//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    TwiteratorTester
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
public class TwiteratorTester {

  /**
   * Tests the User class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testUser() {
    User user = new User("user1");
    if (!user.getUsername().equals("user1")) {
      return false;
    }

    try {
      User use = new User(null);
      return false;
    } catch (IllegalArgumentException e) {
    }

    if (user.isVerified()) {
      return false;
    }

    user.verify();
    if (!user.isVerified()) {
      return false;
    }

    user.revokeVerification();
    if (user.isVerified()) {
      return false;
    }

    String expected = "@user1";
    if (!user.toString().equals(expected)) {
      return false;
    }

    user.verify();
    expected = "@user1*";
    if (!user.toString().equals(expected)) {
      return false;
    }
    return true;
  }

  /**
   * Tests the Tweet class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testTweet() {
    Calendar test = Calendar.getInstance();
    Tweet.setCalendar(test);
    User user = new User("user1");
    Tweet tweet = new Tweet(user, "This is a test tweet");

    if (!tweet.getText().equals("This is a test tweet")) {

      return false;
    }
    user.verify();
    if (!tweet.isUserVerified()) {
      System.out.println("here");
      return false;
    }

    /////

    user.revokeVerification();
    if (tweet.isUserVerified()) {
      System.out.println("here");
      return false;
    }

    tweet.like();
    tweet.retweet();
    if (tweet.getTotalEngagement() != 2 || tweet.getLikesRatio() != 0.5) {
      System.out.println("here");
      return false;
    }

    return true;
  }

  /**
   * Tests the TweetNode class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testNode() {
    Calendar test = Calendar.getInstance();
    Tweet.setCalendar(test);

    TweetNode node2 = new TweetNode(new Tweet(new User("user1"), "tweet1"));
    TweetNode node1 = new TweetNode(new Tweet(new User("user2"), "tweet2"), node2);

    return node1.getNext() == node2;
  }

  /**
   * Tests the addFirst and addLast methods of the TwitterFeed class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testAddTweet() {
    TwitterFeed feed = new TwitterFeed();

    if (!feed.isEmpty() || feed.size() != 0) {
      return false;
    }

    Tweet tweet = new Tweet(new User("user1"), "tweet1");
    feed.addFirst(tweet);

    if (feed.isEmpty() || feed.size() != 1 || !feed.contains(tweet) || !feed.get(0).equals(tweet)) {
      return false;
    }

    Tweet tweet2 = new Tweet(new User("user2"), "tweet2");
    feed.addLast(tweet2);

    if (feed.isEmpty() || feed.size() != 2 || !feed.contains(tweet2) || !feed.get(1)
        .equals(tweet2)) {
      return false;
    }

    return feed.getHead().equals(tweet) && feed.getTail().equals(tweet2);
  }

  /**
   * Tests the add method of the TwitterFeed class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testInsertTweet() {
    TwitterFeed feed = new TwitterFeed();
    Tweet tweet1 = new Tweet(new User("user1"), "tweet1");
    Tweet tweet2 = new Tweet(new User("user2"), "tweet2");
    Tweet tweet3 = new Tweet(new User("user3"), "tweet3");

    feed.add(0, tweet1);
    feed.add(1, tweet2);
    feed.add(1, tweet3);

    if (feed.size() != 3 || !feed.get(0).equals(tweet1) || !feed.get(1).equals(tweet3) || !feed.get(
        2).equals(tweet2)) {
      return false;
    }

    return feed.getHead().equals(tweet1) && feed.getTail().equals(tweet2);
  }

  /**
   * Tests the delete method of the TwitterFeed class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testDeleteTweet() {
    TwitterFeed feed = new TwitterFeed();
    Calendar test = Calendar.getInstance();
    Tweet.setCalendar(test);
    Tweet tweet1 = new Tweet(new User("user1"), "tweet1");
    Tweet tweet2 = new Tweet(new User("user2"), "tweet2");
    Tweet tweet3 = new Tweet(new User("user3"), "tweet3");
    Tweet tweet4 = new Tweet(new User("user4"), "tweet4");
    Tweet tweet5 = new Tweet(new User("user5"), "tweet5");

    feed.addLast(tweet1);
    feed.addLast(tweet2);
    feed.addLast(tweet3);
    feed.addLast(tweet4);
    feed.addLast(tweet5);

    feed.delete(4);
    if (!feed.getTail().equals(tweet4)) {
      return false;
    }

    feed.delete(0);
    if (!feed.getHead().equals(tweet2)) {
      return false;
    }

    feed.delete(1);
    if (!feed.get(1).equals(tweet4)) {
      return false;
    }

    return true;
  }

  /**
   * Tests the ChronoTwiterator class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */

  public static boolean testChronoTwiterator() {
    Calendar test = Calendar.getInstance();
    Tweet.setCalendar(test);

    // create test tweets
    User user1 = new User("testuser1");
    User user2 = new User("testuser2");
    Tweet tweet1 = new Tweet(user1, "Test tweet 1");
    Tweet tweet2 = new Tweet(user2, "Test tweet 2");
    Tweet tweet3 = new Tweet(user1, "Test tweet 3");

    // create linked list
    TwitterFeed feed = new TwitterFeed();
    feed.addLast(tweet1);
    feed.addLast(tweet2);
    feed.addLast(tweet3);

    // test ChronoTwiterator
    Iterator<Tweet> iterator = feed.iterator();
    if (!iterator.hasNext()) {
      return false;
    }
    Tweet firstTweet = iterator.next();
    if (!firstTweet.equals(tweet1)) {
      return false;
    }
    Tweet secondTweet = iterator.next();
    if (!secondTweet.equals(tweet2)) {
      return false;
    }
    Tweet thirdTweet = iterator.next();
    if (!thirdTweet.equals(tweet3)) {
      return false;
    }
    if (iterator.hasNext()) {
      return false;
    }

    // all tests passed
    return true;
  }

  /**
   * Tests the VerifiedTwiterator class for correct functionality.
   *
   * @return true if all tests pass, false otherwise
   */
  public static boolean testVerifiedTwiterator() {
    //    Calendar test = Calendar.getInstance();
    //    Tweet.setCalendar(test);
    //
    //    User user1 = new User("user1");
    //    User user2 = new User("user2");
    //    User user3 = new User("user3");
    //
    //    TwitterFeed feed = new TwitterFeed();
    //
    //    Tweet tweet1 = new Tweet(user1, "Tweet 1");
    //    Tweet tweet2 = new Tweet(user2, "Tweet 2");
    //    Tweet tweet3 = new Tweet(user3, "Tweet 3");
    //    Tweet tweet4 = new Tweet(user1, "Tweet 4");
    //    Tweet tweet5 = new Tweet(user3, "Tweet 5");
    //
    //    feed.addFirst(tweet1);
    //    feed.addFirst(tweet2);
    //    feed.addFirst(tweet3);
    //    feed.addFirst(tweet4);
    //    feed.addFirst(tweet5);
    //
    //    feed.setMode(TimelineMode.VERIFIED_ONLY);
    //    Iterator<Tweet> iterator = feed.iterator();
    //
    //    // verify that iterator only returns verified users' tweets
    //    while(iterator.hasNext()){
    //      Tweet tweet = iterator.next();
    //      if (!tweet.equals(tweet1) && !tweet.equals(tweet3)) {
    //        return false;
    //      }
    //
    //      tweet = iterator.next();
    //      if (!tweet.equals(tweet3)) {
    //        return false;
    //      }
    //
    //      tweet = iterator.next();
    //      if (!tweet.equals(tweet1) && !tweet.equals(tweet3)) {
    //        return false;
    //      }
    //
    //      tweet = iterator.next();
    //      if (!tweet.equals(tweet3)) {
    //        return false;
    //      }
    //    }
    //
    //
    //    return !iterator.hasNext();
    return false;
  }

  /**
   * The main method that runs all the test methods and prints the results to the console.
   *
   * @param args Command-line arguments
   */
  public static void main(String[] args) {
    System.out.println("testUser: " + testUser());
    System.out.println("testTweet: " + testTweet());
    System.out.println("testNode: " + testNode());
    System.out.println("testAddTweet: " + testAddTweet());
    System.out.println("testInsertTweet: " + testInsertTweet());
    System.out.println("testDeleteTweet: " + testDeleteTweet());
    System.out.println("testChronoTwiterator: " + testChronoTwiterator());
    System.out.println("testVerifiedTwiterator: " + testVerifiedTwiterator());
  }
}
