import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class RedBlackTree<T extends Comparable<T>> extends BinarySearchTree<T> {


  protected static class RBTNode<T extends Comparable<T>> extends Node<T> {
    public int blackHeight = 0;

    public RBTNode(T data) {
      super(data);
    }

    public RBTNode<T> getUp() {
      return (RBTNode<T>) this.up;
    }

    public RBTNode<T> getDownLeft() {
      return (RBTNode<T>) this.down[0];
    }

    public RBTNode<T> getDownRight() {
      return (RBTNode<T>) this.down[1];
    }
  }

  private static boolean isBlack(Node<?> node) throws NullPointerException {
    if (node == null) {
      throw new NullPointerException();
    }
    return node instanceof RBTNode<?> && ((RBTNode<?>) node).blackHeight == 1;
  }

  @Test
  public void testInsertionCase1() {
    RedBlackTree<Integer> rbt = new RedBlackTree<>();
    rbt.insert(10);
    rbt.insert(5);
    rbt.insert(15);

    // Check that the root is black
    if (!isBlack(rbt.root)) {
      System.out.print(isBlack(rbt.root));
      Assertions.fail();
    }

    // Check that left and right children are black
    if (0 != ((RedBlackTree.RBTNode<Integer>) rbt.root.down[0]).blackHeight) {
      System.out.println(((RedBlackTree.RBTNode<Integer>) rbt.root.down[0]).blackHeight);
      Assertions.fail();
    }

    if (0 != ((RedBlackTree.RBTNode<Integer>) rbt.root.down[1]).blackHeight) {
      Assertions.fail();
    }

    //assertEquals(0, ((RedBlackTree.RBTNode<Integer>) rbt.root.down[1]).blackHeight);
  }

  @Test
  public void testInsertionCase2() {
    RedBlackTree<Integer> rbt = new RedBlackTree<>();
    rbt.insert(10);
    rbt.insert(15);
    rbt.insert(5);

    // Check that the root is black
    if (!isBlack(rbt.root)) {
      Assertions.fail();
    }

    // Check that left and right children are black

    if (0 != ((RedBlackTree.RBTNode<Integer>) rbt.root.down[0]).blackHeight) {
      System.out.println(((RedBlackTree.RBTNode<Integer>) rbt.root.down[0]).blackHeight);
      Assertions.fail();
    }

    if (0 != ((RedBlackTree.RBTNode<Integer>) rbt.root.down[1]).blackHeight) {
      Assertions.fail();
    }
    //assert(0, ((RedBlackTree.RBTNode<Integer>) rbt.root.down[0]).blackHeight);
    //assert(0, ((RedBlackTree.RBTNode<Integer>) rbt.root.down[1]).blackHeight);
  }

  @Test
  public void testInsertionCase3() {
    RedBlackTree<Integer> rbt = new RedBlackTree<>();
    rbt.insert(10);
    rbt.insert(5);
    rbt.insert(15);
    rbt.insert(3);
    rbt.insert(7);

    // Check that the root is black
    if (!isBlack(rbt.root)) {
      Assertions.fail();
    }
    // Check the color and blackHeight of nodes
    RedBlackTree.RBTNode<Integer> node5 = (RedBlackTree.RBTNode<Integer>) rbt.root.down[0];
    RedBlackTree.RBTNode<Integer> node10 = (RBTNode<Integer>) rbt.root;
    RedBlackTree.RBTNode<Integer> node15 = (RedBlackTree.RBTNode<Integer>) rbt.root.down[1];
    RedBlackTree.RBTNode<Integer> node3 = (RedBlackTree.RBTNode<Integer>) node5.down[0];
    RedBlackTree.RBTNode<Integer> node7 = (RedBlackTree.RBTNode<Integer>) node5.down[1];

    if (1 != node10.blackHeight) {
      System.out.println(node10.blackHeight);
      Assertions.fail();
    }
    if (1 != node5.blackHeight) {
      Assertions.fail();
    }
    if (1 != node15.blackHeight) {
      Assertions.fail();
    }
    if (0 != node3.blackHeight) {
      System.out.println(node3.blackHeight);
      Assertions.fail();
    }
    if (0 != node7.blackHeight) {
      Assertions.fail();
    }

  }



  public RedBlackTree() {
    super(); // Call the constructor of the parent class (BinarySearchTree)
  }


  protected void enforceRBTreePropertiesAfterInsert(RBTNode<T> node) {

    if (node.getUp() != null && node.getUp().getUp() != null && node.getUp().blackHeight == 0) {
      Node<T> parent = node.up;
      Node<T> grandparent = parent.up;
      Node<T> uncle = (!parent.isRightChild()) ? grandparent.down[1] : grandparent.down[0];
      // Case 3: If the uncle is red, perform reblackHeighting and check the grandparent
      if (uncle != null && ((RBTNode<T>) (uncle)).blackHeight == 0) { // 0 for red
        ((RBTNode<T>) (parent)).blackHeight = 1; // Set parent to black
        ((RBTNode<T>) (uncle)).blackHeight = 1; // Set uncle to black
        ((RBTNode<T>) (grandparent)).blackHeight = 0; // Set grandparent to red
        enforceRBTreePropertiesAfterInsert(
            (RBTNode<T>) grandparent); // Recursively check grandparent
      } else {
        // Case 4: If the uncle is black or null, perform rotations
        if (node.isRightChild()) {
          rotate(node, parent); // Left rotation
        } else {
          rotate(parent, grandparent); // Right rotation
          ((RBTNode<T>) (grandparent)).blackHeight = 0;
          ((RBTNode<T>) (parent)).blackHeight = 1; // Set parent to black
        }
      }
    }

  }

  /**
   * Inserts a new data value into the tree. This tree will not hold null references, nor duplicate
   * data values.
   *
   * @param data to be added into this binary search tree
   * @return true if the value was inserted, false if is was in the tree already
   * @throws NullPointerException when the provided data argument is null
   */
  @Override
  public boolean insert(T data) throws NullPointerException {
    if (data == null) {
      throw new NullPointerException("Invalid data");
    }

    // Instantiate a new RBTNode with the key passed in
    RBTNode<T> newNode = new RBTNode<>(data);

    // Insert the new node into the tree using the insertHelper of BinarySearchTree
    boolean bool = super.insertHelper(newNode);

    // Enforce Red-Black Tree properties after insertion
    enforceRBTreePropertiesAfterInsert(newNode);

    ((RBTNode<T>) root).blackHeight = 1;
    return bool;
  }

}

