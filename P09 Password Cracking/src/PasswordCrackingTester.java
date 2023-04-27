//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    PasswordCrackingTester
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
 * This class test the Password, PasswordStorage, and PasswordNode classes.
 *
 * @author Michelle & Yajat Narayan
 */
public class PasswordCrackingTester {

  /**
   * Validates the constructor and accessor methods of PasswordStorage, specifically the
   * getComparisonCriteria(), size(), and isEmpty() methods, as well as accessing the protected data
   * field root.
   *
   * Be sure to try making multiple PasswordStorage objects with different Attributes.
   *
   * @return true if the basic accessor methods work as expected, false otherwise
   */
  public static boolean testBasicPasswordStorageMethods() {
    try {
      // Test constructor and getComparisonCriteria()
      PasswordStorage storage1 = new PasswordStorage(Attribute.OCCURRENCE);
      PasswordStorage storage2 = new PasswordStorage(Attribute.STRENGTH_RATING);
      PasswordStorage storage3 = new PasswordStorage(Attribute.HASHED_PASSWORD);

      if (storage1.getComparisonCriteria() != Attribute.OCCURRENCE || storage2.getComparisonCriteria() != Attribute.STRENGTH_RATING || storage3.getComparisonCriteria() != Attribute.HASHED_PASSWORD) {
        System.out.println("Error: Constructor or getComparisonCriteria() not working properly.");
        return false;
      }

      // Test size() and isEmpty() methods for empty PasswordStorage
      if (storage1.size() != 0 || storage2.size() != 0 || storage3.size() != 0) {
        System.out.println("Error: size() method not working for empty PasswordStorage.");
        return false;
      }

      if (!storage1.isEmpty() || !storage2.isEmpty() || !storage3.isEmpty()) {
        System.out.println("Error: isEmpty() method not working for empty PasswordStorage.");
        return false;
      }

      // Manually insert a node into storage1 to test non-empty PasswordStorage
      Password testPassword = new Password("password1", 10);
      storage1.addPassword(testPassword);

      // Test size() and isEmpty() methods for non-empty PasswordStorage
      if (storage1.size() != 1 || storage2.size() != 0 || storage3.size() != 0) {
        System.out.println(storage1.size());
        return false;
      }

      if (storage1.isEmpty() || !storage2.isEmpty() || !storage3.isEmpty()) {
        System.out.println("Error: isEmpty() method not working for non-empty PasswordStorage.");
        return false;
      }

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
    return true;
  }

  /**
   * Validates the Password class compareTo() method. Create at least two DIFFERENT Password objects
   * and compare them on each of the Attribute values. See the writeup for details on how the
   * various comparisons are expected to work. a
   *
   * @return true if Password's compareTo() works as expected, false otherwise
   */
  public static boolean testPasswordCompareTo() {
    Password password1 = new Password("password1", 10);
    Password password2 = new Password("password2", 20);
    Password password3 =
        new Password("password1", 10); // same password and occurrences as password1
    Password password4 =
        new Password("password3", 10); // different password but same occurrences as password1

    if (password1.equals(password4)) {
      return false;
    }

    // Test comparison by OCCURRENCE
    if (password1.compareTo(password2, Attribute.OCCURRENCE) >= 0) {
      System.out.println("7");
      return false;
    }
    if (password2.compareTo(password1, Attribute.OCCURRENCE) <= 0) {
      System.out.println("6");
      return false;
    }

    // Test comparison by STRENGTH_RATING
    if (password1.compareTo(password2, Attribute.STRENGTH_RATING) != 0) {
      return false;
    }
    if (password2.compareTo(password1, Attribute.STRENGTH_RATING) != 0) {
      System.out.println("4");
      return false;
    }

    // Test comparison by HASHED_PASSWORD
    int expected = "password1".compareTo("password2");
    int actual = password1.compareTo(password2, Attribute.HASHED_PASSWORD);
    if (actual < 0) {
      System.out.println(expected + " " + actual);
      return false;
    }

    actual = password2.compareTo(password1, Attribute.HASHED_PASSWORD);
    if (actual > 0) {
      System.out.println("2");
      return false;
    }

    // Test compareTo when Password objects are equal
    for (Attribute a : Attribute.values()) {
      if (password1.compareTo(password3, a) != 0) {
        System.out.println("1");
        return false;
      }
    }

    return true;
  }

  /**
   * Validates the incomplete methods in PasswordNode, specifically isLeafNode(),
   * numberOfChildren(), hasLeftChild() and hasRightChild(). Be sure to test all possible
   * configurations of a node in a binary tree!
   *
   * @return true if the status methods of PasswordNode work as expected, false otherwise
   */
  public static boolean testNodeStatusMethods() {
    Password p1 = new Password("password1", 5);
    Password p2 = new Password("password2", 10);
    Password p3 = new Password("password3", 15);

    PasswordNode leafNode = new PasswordNode(p1);
    PasswordNode leftChildNode = new PasswordNode(p2, new PasswordNode(p3), null);
    PasswordNode rightChildNode = new PasswordNode(p2, null, new PasswordNode(p3));
    PasswordNode twoChildrenNode = new PasswordNode(p2, new PasswordNode(p1), new PasswordNode(p3));

    if (!leafNode.isLeafNode() || leftChildNode.isLeafNode() || rightChildNode.isLeafNode() || twoChildrenNode.isLeafNode()) {
      return false;
    }

    if (leafNode.hasRightChild() || leftChildNode.hasRightChild() || !rightChildNode.hasRightChild() || !twoChildrenNode.hasRightChild()) {
      return false;
    }

    if (leafNode.hasLeftChild() || !leftChildNode.hasLeftChild() || rightChildNode.hasLeftChild() || !twoChildrenNode.hasLeftChild()) {
      return false;
    }

    if (leafNode.numberOfChildren() != 0 || leftChildNode.numberOfChildren() != 1 || rightChildNode.numberOfChildren() != 1 || twoChildrenNode.numberOfChildren() != 2) {
      return false;
    }

    return true;
  }

  /**
   * Tests the toString() method of the PasswordStorage class. Verifies that the method: 1. Returns
   * an empty string for an empty tree. 2. Returns the correct string for a tree with a single node.
   * 3. Returns the correct string for a larger tree, representing an in-order traversal of the
   * tree.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testToString() {
    try {
      PasswordStorage bst = new PasswordStorage(Attribute.OCCURRENCE);

      // empty is empty string
      String expected = "";
      String actual = bst.toString();
      if (!actual.equals(expected)) {
        System.out.println("toString() does not return the proper value on an empty tree!");
        return false;
      }

      // size one only returns 1 thing
      Password p = new Password("1234567890", 15000);
      PasswordNode rootNode = new PasswordNode(p);

      bst.root = rootNode; // here I am manually building the tree by editing the root node
      // directly to be the node of my choosing

      expected = p.toString() + "\n";
      actual = bst.toString();
      if (!actual.equals(expected))
        return false;


      // big tree returns in-order traversal
      Password p2 = new Password("test", 500);
      Password p3 = new Password("iloveyou", 765);
      Password p4 = new Password("qwerty", 250);
      Password p5 = new Password("admin", 1002);
      Password p6 = new Password("password", 2232);
      Password p7 = new Password("abc123", 2090);

      PasswordNode p4Node = new PasswordNode(p4);
      PasswordNode p3Node = new PasswordNode(p3);
      PasswordNode p7Node = new PasswordNode(p7);
      PasswordNode p6Node = new PasswordNode(p6, p7Node, null);
      PasswordNode p5Node = new PasswordNode(p5, null, p6Node);
      PasswordNode p2Node = new PasswordNode(p2, p4Node, p3Node);
      rootNode = new PasswordNode(p, p2Node, p5Node);
      bst.root = rootNode;

      expected =
          p4.toString() + "\n" + p2.toString() + "\n" + p3.toString() + "\n" + p.toString() + "\n" + p5.toString() + "\n" + p7.toString() + "\n" + p6.toString() + "\n";
      actual = bst.toString();

      if (!actual.equals(expected))
        return false;

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }

    return true;
  }

  /**
   * Tests the isValidBST() method of the PasswordStorage class. Verifies that the method: 1.
   * Returns true for an empty tree. 2. Returns true for a tree with a single node. 3. Returns false
   * for a small, obviously invalid tree. 4. Returns false for a tree with one valid subtree and
   * another subtree having a violation a couple of layers deep. 5. Returns true for a valid, larger
   * tree. 6. Returns false for a tree with a violation involving subtrees.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testIsValidBST() {
    try {
      PasswordStorage bst = new PasswordStorage(Attribute.OCCURRENCE);

      // empty tree is a valid bst
      /*
       * String expected = ""; String actual = bst.toString();
       */
      if (!bst.isValidBST()) {
        System.out.println("isValidBST() says that an empty tree is not a valid BST!");
        return false;
      }

      // size one is a bst
      Password p = new Password("1234567890", 1000);
      PasswordNode rootNode = new PasswordNode(p);

      bst.root = rootNode; // here I am manually building the tree by editing the root node
      // directly to be the node of my choosing

      if (!bst.isValidBST()) {
        System.out.println("isValidBST() says that a tree of size 1 is not a valid BST!");
        return false;
      }

      Password p2 = new Password("test", 500);
      Password p3 = new Password("iloveyou", 765);
      Password p4 = new Password("qwerty", 250);
      Password p5 = new Password("admin", 1002);
      Password p6 = new Password("password", 2232);
      Password p7 = new Password("abc123", 2090);

      // works on indentifying small obviously invalid tree
      PasswordNode p7Node = new PasswordNode(p7);
      PasswordNode p3Node = new PasswordNode(p3);
      rootNode = new PasswordNode(p, p7Node, p3Node);
      bst.root = rootNode;
      if (bst.isValidBST())
        return false;

      // tree with only one subtree being valid, other subtree has a violation a couple layers deep


      PasswordNode p4Node = new PasswordNode(p4);
      p7Node = new PasswordNode(p7);
      p3Node = new PasswordNode(p3);
      PasswordNode p6Node = new PasswordNode(p6, null, p7Node);
      PasswordNode p5Node = new PasswordNode(p5, null, p6Node);
      PasswordNode p2Node = new PasswordNode(p2, p4Node, p3Node);
      rootNode = new PasswordNode(p, p2Node, p5Node);
      bst.root = rootNode;

      if (bst.isValidBST()) {
        System.out.println(
            "isValidBST() says that a tree with only one valid subtree is a valid bst");
        return false;
      }


      // works on valid large tree
      p4Node = new PasswordNode(p4);
      p3Node = new PasswordNode(p3);
      p7Node = new PasswordNode(p7);
      p6Node = new PasswordNode(p6, p7Node, null);
      p5Node = new PasswordNode(p5, null, p6Node);
      p2Node = new PasswordNode(p2, p4Node, p3Node);
      rootNode = new PasswordNode(p, p2Node, p5Node);
      bst.root = rootNode;

      if (!bst.isValidBST())
        return false;

      PasswordNode one = new PasswordNode(p4);
      PasswordNode three = new PasswordNode(p3, one, null);
      PasswordNode two = new PasswordNode(p2, null, three);
      bst.root = two;

      if (bst.isValidBST()) {
        System.out.println("bad bst is valid");
        return false;
      }


    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }

    return true;
  }

  /**
   * Tests the lookup() method of the PasswordStorage class. Verifies that the method: 1. Returns
   * the correct Password object for the target password. 2. Returns null for a non-existing
   * password. The test is performed on a PasswordStorage instance with the Attribute set to
   * HASHED_PASSWORD.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testLookup() {
    // Create a PasswordStorage object
    PasswordStorage storage = new PasswordStorage(Attribute.HASHED_PASSWORD);

    // Add some Password objects to the storage
    Password p1 = new Password("abc123", 100);
    Password p2 = new Password("password", 1000);
    Password p3 = new Password("qwerty", 123);
    Password p4 = new Password("abc123123", 45);
    Password p5 = new Password("hello", 1267);
    Password p6 = new Password("qwerty123", 131);
    Password p7 = new Password("what?!234", 182);
    Password p8 = new Password("password456", 25);
    Password p9 = new Password("qwerty456", 1275);
    storage.addPassword(p1);
    storage.addPassword(p2);
    storage.addPassword(p3);
    storage.addPassword(p4);
    storage.addPassword(p5);
    storage.addPassword(p6);
    storage.addPassword(p7);
    storage.addPassword(p8);
    storage.addPassword(p9);
    // Define a target password and a non-existing password
    Password target = new Password("what?!234", 182);
    Password nonExistent = new Password("notFound", 50);

    // Test lookup for the target password
    Password lookupResult1 = storage.lookup(target);

    if (lookupResult1 != null && target != null) {
      if (lookupResult1.compareTo(target, Attribute.HASHED_PASSWORD) != 0) {
        return false;
      }
    }

    target = new Password("abc123123", 45);
    Password lookupResult3 = storage.lookup(target);

    if (lookupResult3 != null && target != null) {
      if (lookupResult3.compareTo(target, Attribute.HASHED_PASSWORD) != 0) {
        return false;
      }
    }
    target = new Password("qwerty456", 1275);
    Password lookupResult4 = storage.lookup(target);

    if (lookupResult4 != null && target != null) {
      if (lookupResult4.compareTo(target, Attribute.HASHED_PASSWORD) != 0) {
        return false;
      }
    }

    // Test lookup for the non-existing password
    Password lookupResult2 = storage.lookup(nonExistent);

    // Return false if any test fails


    if (lookupResult1 == null) {
      return false;
    }
    if (lookupResult3 == null) {
      return false;
    }
    if (lookupResult4 == null) {
      return false;
    }

    if (lookupResult2 != null) {
      return false;
    }

    // Return true if all tests pass
    return true;
  }


  /**
   * Tests the addPassword() method of the PasswordStorage class. Verifies that the method: 1. Adds
   * the Password objects to the storage. 2. The added Password objects can be looked up and matched
   * correctly. The test is performed on a PasswordStorage instance with the Attribute set to
   * OCCURRENCE.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testAddPassword() {
    // Create a PasswordStorage object
    PasswordStorage storage = new PasswordStorage(Attribute.OCCURRENCE);

    // Add some Password objects to the storage
    Password p1 = new Password("abc123", 100);
    Password p2 = new Password("password", 1000);
    Password p3 = new Password("qwerty", 500);
    storage.addPassword(p1);
    storage.addPassword(p2);
    storage.addPassword(p3);

    // Check if the added passwords are present in the storage
    Password storedP1 = storage.lookup(p1);
    Password storedP2 = storage.lookup(p2);
    Password storedP3 = storage.lookup(p3);

    // Test if the added passwords match the stored ones
    if (storedP1 == null || !storedP1.toString().equals(p1.toString())) {
      return false;
    }
    if (storedP2 == null || !storedP2.toString().equals(p2.toString())) {
      return false;
    }
    if (storedP3 == null || !storedP3.toString().equals(p3.toString())) {
      return false;
    }

    // Return true if all the added passwords match the stored ones
    return true;
  }

  /**
   * Tests the removePassword() method of the PasswordStorage class. Verifies that the method: 1.
   * Removes the specified Password object from the storage. 2. The other Password objects remain in
   * the storage after the removal. 3. The storage is updated correctly after the removal. The test
   * is performed on a PasswordStorage instance with the Attribute set to HASHED_PASSWORD.
   *
   * @return true if all test cases pass, false otherwise.
   */
  public static boolean testRemovePassword() {
    // Create a PasswordStorage object
    PasswordStorage storage = new PasswordStorage(Attribute.HASHED_PASSWORD);

    // Add some Password objects to the storage
    Password p1 = new Password("abc123", 100);
    Password p2 = new Password("password", 1000);
    Password p3 = new Password("qwerty", 123);
    Password p4 = new Password("abc123123", 45);
    Password p5 = new Password("hello", 1267);
    Password p6 = new Password("qwerty123", 131);
    Password p7 = new Password("what?!234", 182);
    Password p8 = new Password("password456", 25);
    Password p9 = new Password("qwerty456", 1275);
    storage.addPassword(p1);
    storage.addPassword(p2);
    storage.addPassword(p3);
    storage.addPassword(p4);
    storage.addPassword(p5);
    storage.addPassword(p6);
    storage.addPassword(p7);
    storage.addPassword(p8);
    storage.addPassword(p9);

    System.out.println(storage.toString());
    // Remove a password from the storage
    storage.removePassword(p3);

    System.out.println(storage.toString());

    // Test if the password was successfully removed
    if (storage.lookup(p3) != null) {
      return false;
    }

    // Check if the other passwords are still present in the storage
    Password storedP1 = storage.lookup(p1);
    Password storedP4 = storage.lookup(p4);

    if (storedP1 == null || !storedP1.toString().equals(p1.toString())) {
      return false;
    }
    if (storedP4 == null || !storedP4.toString().equals(p4.toString())) {
      return false;
    }

    String expected =
        "abc123(6367c48dd193d56ea7b0baad25b19455e529f5ee): 100 [9.5]\n" + "qwerty(b1b3773a05c0ed0176787a4f1574ff0075f7521e): 500 [7.75]\n";
    String actual = storage.toString();

    if (!expected.equals(actual)) {
      return false;
    }

    // Test removing a non-existent password

    // Return true if all tests passed
    return true;
  }

  public static void main(String[] args) {
    runAllTests();
  }

  public static boolean runAllTests() {
    boolean compareToPassed = testPasswordCompareTo();
    boolean nodeStatusPassed = testNodeStatusMethods();
    boolean basicMethodsPassed = testBasicPasswordStorageMethods();
    boolean toStringPassed = testToString();
    boolean isValidBSTPassed = testIsValidBST();
    boolean lookupPassed = testLookup();
    boolean addPasswordPassed = testAddPassword();
    boolean removePasswordPassed = testRemovePassword();

    System.out.println("Password compareTo: " + (compareToPassed ? "PASS" : "FAIL"));
    System.out.println("PasswordNode Status Methods: " + (nodeStatusPassed ? "PASS" : "FAIL"));
    System.out.println("PasswordStorage Basic Methods: " + (basicMethodsPassed ? "PASS" : "FAIL"));
    System.out.println("PasswordStorage toString: " + (toStringPassed ? "PASS" : "FAIL"));
    System.out.println("PasswordStorage isValidBST: " + (isValidBSTPassed ? "PASS" : "FAIL"));
    System.out.println("PasswordStorage lookup: " + (lookupPassed ? "PASS" : "FAIL"));
    System.out.println("PasswordStorage addPassword: " + (addPasswordPassed ? "PASS" : "FAIL"));
    System.out.println(
        "PasswordStorage removePassword: " + (removePasswordPassed ? "PASS" : "FAIL"));

    // AND ANY OTHER ADDITIONAL TEST METHODS YOU MAY WANT TO WRITE!

    return compareToPassed && nodeStatusPassed && basicMethodsPassed && toStringPassed && isValidBSTPassed && lookupPassed && addPasswordPassed && removePasswordPassed;
  }

}
