//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    PasswordStorage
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

import java.util.NoSuchElementException;

/**
 * Class to modify a binary search tree (BST) that contains only Password objects.
 *
 * @author Michelle & Yajat Narayan
 */
public class PasswordStorage {

  protected PasswordNode root; //the root of this BST that contains passwords
  private int size; //how many passwords are in the BST
  private final Attribute COMPARISON_CRITERIA;
      //what password information to use to determine order in the tree

  /**
   * Constructor that creates an empty BST and sets the comparison criteria.
   *
   * @param comparisonCriteria, the Attribute that will be used to determine order in the tree
   */
  public PasswordStorage(Attribute comparisonCriteria) {
    this.COMPARISON_CRITERIA = comparisonCriteria;
  }

  /**
   * Getter for this BST's criteria for determining order in the three
   *
   * @return the Attribute that is being used to make comparisons in the tree
   */
  public Attribute getComparisonCriteria() {
    return this.COMPARISON_CRITERIA;
  }

  /**
   * Getter for this BST's size.
   *
   * @return the size of this tree
   */
  public int size() {
    return this.size;
  }

  /**
   * Determines whether or not this tree is empty.
   *
   * @return true if it is empty, false otherwise
   */
  public boolean isEmpty() {
    return root == null;
  }

  /**
   * Provides in-order String representation of this BST, with each Password on its own line. The
   * String representation ends with a newline character ('\n')
   *
   * @return this BST as a string
   */
  @Override
  public String toString() {
    return toStringHelper(this.root);
  }

  /**
   * Recursive method the uses an in-order traversal to create the string representation of this
   * tree.
   *
   * @param currentNode, the root of the current tree
   * @return the in-order String representation of the tree rooted at current node
   */
  private String toStringHelper(PasswordNode currentNode) {
    if (currentNode == null) {
      return "";
    }
    String leftSubtree = toStringHelper(currentNode.getLeft());
    String rightSubtree = toStringHelper(currentNode.getRight());
    return leftSubtree + currentNode.getPassword().toString() + "\n" + rightSubtree;
  }

  /**
   * Determines whether or not this tree is actually a valid BST.
   *
   * @return true if it is a BST, false otherwise
   */
  public boolean isValidBST() {
    return isValidBSTHelper(this.root, Password.getMinPassword(), Password.getMaxPassword());
  }

  /**
   * Recurisvely determines if the the tree rooted at the current node is a valid BST. That is,
   * every value to the left of currentNode is "less than" the value in currentNode and every value
   * to the right of it is "greater than" it.
   *
   * @param currentNode, the root node of the current tree
   * @param lowerBound,  the smallest possible password
   * @param upperBound,  the largest possible password
   * @return true if the tree rooted at currentNode is a BST, false otherwise
   */
  private boolean isValidBSTHelper(PasswordNode currentNode, Password lowerBound,
      Password upperBound) {
    //MUST BE IMPLEMENTED RECURSIVELY

    // BASE CASE 1: the tree rooted at currentNode is empty, which does not violate any BST rules

    if (currentNode == null) {
      return true;
    }

    // BASE CASE 2: the current Password is outside of the upper OR lower bound for this subtree, which is against
    //              the rules for a valid BST
    Password currentPassword = currentNode.getPassword();
    if (currentPassword.compareTo(lowerBound,
        COMPARISON_CRITERIA) <= 0 || currentPassword.compareTo(upperBound,
        COMPARISON_CRITERIA) >= 0) {
      return false;
    }

    // If we do not have a base case situation, we must use recursion to verify currentNode's child subtrees

    // RECURSIVE CASE 1: Check that the left subtree contains only Passwords greater than lowerBound and less than
    //                   currentNode's Password; return false if this property is NOT satisfied

    // RECURSIVE CASE 2: Check that the right subtree contains only Passwords greater than currentNode's Password
    //                   and less than upperBound; return false if this property is NOT satisfied

    // COMBINE RECURSIVE CASE ANSWERS: this is a valid BST if and only if both case 1 and 2 are valid
    return isValidBSTHelper(currentNode.getLeft(), lowerBound, currentPassword) && isValidBSTHelper(
        currentNode.getRight(), currentPassword, upperBound);
  }

  /**
   * Returns the password that matches the criteria of the provided key. Ex. if the COMPARISON
   * CRITERIA is OCCURRENCE and the key has an occurrence of 10 it will return the password stored
   * in the tree with occurrence of 10
   *
   * @param key, the password that contains the information for the password we are searching for
   * @return the Password that matches the search criteria, if it does not exist in the tree it this
   * will be null
   */
  public Password lookup(Password key) {
    return lookupHelper(key, root);
  }

  /**
   * Recursive helper method to find the matching password in this BST
   *
   * @param key,         password containing the information we are searching for
   * @param currentNode, the node that is the current root of the tree
   * @return the Password that matches the search criteria, if it does not exist in the tree it this
   * will be null
   */
  private Password lookupHelper(Password key, PasswordNode currentNode) {
    if (currentNode == null) {
      return null; // The key is not found in the tree
    }

    Password currentPassword = currentNode.getPassword();
    int comparison = key.compareTo(currentPassword, COMPARISON_CRITERIA);

    if (comparison == 0) {
      return currentPassword; // The key matches the current password
    } else if (comparison < 0) {
      // The key is "less than" the current password, search the left subtree
      return lookupHelper(key, currentNode.getLeft());
    } else {
      // The key is "greater than" the current password, search the right subtree
      return lookupHelper(key, currentNode.getRight());
    }
  }

  /**
   * Returns the best (max) password in this BST
   *
   * @return the best password in this BST
   * @throws NoSuchElementException if the BST is empty
   */
  public Password getBestPassword() {
    if (isEmpty()) {
      throw new NoSuchElementException("The BST is empty.");
    }

    PasswordNode currentNode = root;
    while (currentNode.getRight() != null) {
      currentNode = currentNode.getRight();
    }

    return currentNode.getPassword();
  }

  /**
   * Returns the worst password in this BST
   *
   * @return the worst password in this BST
   * @throws NoSuchElementException if the BST is empty
   */
  public Password getWorstPassword() {
    if (isEmpty()) {
      throw new NoSuchElementException("The BST is empty.");
    }

    PasswordNode currentNode = root;
    while (currentNode.getLeft() != null) {
      currentNode = currentNode.getLeft();
    }

    return currentNode.getPassword();
  }

  /**
   * Adds the Password to this BST.
   *
   * @param toAdd, the password to be added to the tree
   * @throws IllegalArgumentException if the (matching) password object is already in the tree
   */
  public void addPassword(Password toAdd) {
    if (isEmpty()) {
      root = new PasswordNode(toAdd);
      size++;
    } else {
      if (addPasswordHelper(toAdd, root)) {
        size++;
      } else {
        throw new IllegalArgumentException("Password is already in the tree.");
      }
    }
  }

  /**
   * Recursive helper that traverses the tree and adds the password where it belongs
   *
   * @param toAdd,       the password to add to the tree
   * @param currentNode, the node that is the current root of the (sub)tree
   * @return true if it was successfully added, false otherwise
   */
  private boolean addPasswordHelper(Password toAdd, PasswordNode currentNode) {
    int comparison = toAdd.compareTo(currentNode.getPassword(), COMPARISON_CRITERIA);
    if (comparison < 0) {
      if (currentNode.hasLeftChild()) {
        return addPasswordHelper(toAdd, currentNode.getLeft());
      } else {
        currentNode.setLeft(new PasswordNode(toAdd));
        return true;
      }
    } else if (comparison > 0) {
      if (currentNode.hasRightChild()) {
        return addPasswordHelper(toAdd, currentNode.getRight());
      } else {
        currentNode.setRight(new PasswordNode(toAdd));
        return true;
      }
    }
    return false;
  }

  /**
   * Removes the matching password from the tree
   *
   * @param toRemove, the password to be removed from the tree
   * @throws NoSuchElementException if the password is not in the tree
   */
  public void removePassword(Password toRemove) {
    if (isEmpty()) {
      throw new NoSuchElementException("The tree is empty. Cannot remove password.");
    }
    if (!this.lookup(toRemove).toString().equals(toRemove.toString())) {
      throw new NoSuchElementException();
    }
    root = removePasswordHelper(toRemove, root);
    size--;
  }

  /**
   * Recursive helper method to that removes the password from this BST.
   *
   * @param toRemove,    the password to be removed from the tree
   * @param currentNode, the root of the tree we are removing from
   * @return the PasswordNode representing the NEW root of this subtree now that toRemove has been
   * removed. This may still be currentNode, or it may have changed!
   */
  private PasswordNode removePasswordHelper(Password toRemove, PasswordNode currentNode) {

    //BASE CASE: current tree is empty
    if (currentNode == null) {
      throw new NoSuchElementException("Password not found in the tree.");
    }

    int comparison = toRemove.compareTo(currentNode.getPassword(), COMPARISON_CRITERIA);

    //RECURSIVE CASE: toRemove is in the left subtree, continue searching

    //RECURSIVE CASE: toRemove is in the right subtree, continue searching

    //otherwise we found the node to remove!
    //BASE CASE: current node has no children
    //BASE CASE(S): current node has one child (one for the left and right respectively)
    //RECURSIVE CASE: currentNode has 2 children
    //1)Find the predecessor password [HINT: Write a private helper method!] 
    //2)Make new node for the predecessor password. It should have same left and right subtree as the current node.
    //3)Replace currentNode with the new predecessor node
    //4)Remove the (duplicate) predecessor from the current tree and update the left subtree

    if (comparison < 0) {
      currentNode.setLeft(removePasswordHelper(toRemove, currentNode.getLeft()));
    } else if (comparison > 0) {
      currentNode.setRight(removePasswordHelper(toRemove, currentNode.getRight()));
    } else {
      // Node to remove found
      if (currentNode.getLeft() == null && currentNode.getRight() == null) {
        return null;
      } else if (currentNode.getLeft() != null && currentNode.getRight() == null) {
        return currentNode.getLeft();
      } else if (currentNode.getLeft() == null && currentNode.getRight() != null) {
        return currentNode.getRight();
      } else {
        // Node has two children
        PasswordNode predecessorNode = currentNode.getLeft();
        while (predecessorNode.getRight() != null) {
          predecessorNode = predecessorNode.getRight();
        }
        currentNode = predecessorNode;
        currentNode.setLeft(
            removePasswordHelper(predecessorNode.getPassword(), currentNode.getLeft()));
      }
    }

    return currentNode; //LEAVE THIS LINE AS IS
  }
}
