//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    User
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
 * The User class represents a user of the application.
 */
public class User extends Object {

  private boolean isVerified;

  private String username;

  /**
   * Creates a new User object with the given username.
   *
   * @param username the username for the new user object
   * @throws IllegalArgumentException if the given username is null, empty, or contains an asterisk
   */
  public User(String username) throws IllegalArgumentException {
    if (username == null || username.trim().length() == 0 || username.contains("*")) {
      throw new IllegalArgumentException();
    } else {
      this.username = username;
    }
  }

  /**
   * Gets the username of the user.
   *
   * @return the username of the user
   */
  public String getUsername() {
    return username;
  }

  /**
   * Returns whether or not the user is verified.
   *
   * @return true if the user is verified, false otherwise
   */
  public boolean isVerified() {
    return isVerified;
  }

  /**
   * Sets the user as verified.
   */
  public void verify() {
    isVerified = true;
  }

  /**
   * Revokes the user's verification.
   */
  public void revokeVerification() {
    isVerified = false;
  }

  /**
   * Returns a string representation of the user object, in the format "@username" if the user is
   * not verified or "@username*" if the user is verified.
   *
   * @return a string representation of the user object
   */
  public String toString() {
    return "@" + username + (isVerified ? "*" : "");
  }
}
