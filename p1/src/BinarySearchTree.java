import java.util.LinkedList;
import java.util.Stack;

/**
 * Binary Search Tree implementation with a Node inner class for representing the nodes of the tree.
 * We will turn this Binary Search Tree into a self-balancing tree as part of project 1 by modifying
 * its insert functionality. In week 0 of project 1, we will start this process by implementing tree
 * rotations.
 */
public class BinarySearchTree<T extends Comparable<T>> implements SortedCollectionInterface<T> {

  /**
   * This class represents a node holding a single value within a binary tree.
   */
  protected static class Node<T> {
    public T data;

    // up stores a reference to the node's parent
    public Node<T> up;
    // The down array stores references to the node's children:
    // - down[0] is the left child reference of the node,
    // - down[1] is the right child reference of the node.
    // The @SupressWarning("unchecked") annotation is use to supress an unchecked
    // cast warning. Java only allows us to instantiate arrays without generic
    // type parameters, so we use this cast here to avoid future casts of the
    // node type's data field.
    @SuppressWarnings("unchecked")
    public Node<T>[] down = (Node<T>[]) new Node[2];

    public Node(T data) {
      this.data = data;
    }

    /**
     * @return true when this node has a parent and is the right child of that parent, otherwise
     * return false
     */
    public boolean isRightChild() {
      return this.up != null && this.up.down[1] == this;
    }

  }


  protected Node<T> root; // reference to root node of tree, null when empty
  protected int size = 0; // the number of values in the tree

  /**
   * Inserts a new data value into the tree. This tree will not hold null references, nor duplicate
   * data values.
   *
   * @param data to be added into this binary search tree
   * @return true if the value was inserted, false if is was in the tree already
   * @throws NullPointerException when the provided data argument is null
   */
  public boolean insert(T data) throws NullPointerException {
    if (data == null)
      throw new NullPointerException("Cannot insert data value null into the tree.");
    return this.insertHelper(new Node<>(data));
  }

  /**
   * Performs a naive insertion into a binary search tree: adding the new node in a leaf position
   * within the tree. After this insertion, no attempt is made to restructure or balance the tree.
   *
   * @param newNode the new node to be inserted
   * @return true if the value was inserted, false if is was in the tree already
   * @throws NullPointerException when the provided node is null
   */
  protected boolean insertHelper(Node<T> newNode) throws NullPointerException {
    if (newNode == null)
      throw new NullPointerException("new node cannot be null");

    if (this.root == null) {
      // add first node to an empty tree
      this.root = newNode;
      size++;
      return true;
    } else {
      // insert into subtree
      Node<T> current = this.root;
      while (true) {
        int compare = newNode.data.compareTo(current.data);
        if (compare == 0) {
          return false;
        } else if (compare < 0) {
          // insert in left subtree
          if (current.down[0] == null) {
            // empty space to insert into
            current.down[0] = newNode;
            newNode.up = current;
            this.size++;
            return true;
          } else {
            // no empty space, keep moving down the tree
            current = current.down[0];
          }
        } else {
          // insert in right subtree
          if (current.down[1] == null) {
            // empty space to insert into
            current.down[1] = newNode;
            newNode.up = current;
            this.size++;
            return true;
          } else {
            // no empty space, keep moving down the tree
            current = current.down[1];
          }
        }
      }
    }
  }

  /**
   * Performs the rotation operation on the provided nodes within this tree. When the provided child
   * is a left child of the provided parent, this method will perform a right rotation. When the
   * provided child is a right child of the provided parent, this method will perform a left
   * rotation. When the provided nodes are not related in one of these ways, this method will throw
   * an IllegalArgumentException.
   *
   * @param child  is the node being rotated from child to parent position (between these two node
   *               arguments)
   * @param parent is the node being rotated from parent to child position (between these two node
   *               arguments)
   * @throws IllegalArgumentException when the provided child and parent node references are not
   *                                  initially (pre-rotation) related that way
   */
  protected void rotate(Node<T> child, Node<T> parent) throws IllegalArgumentException {
    if (child != null && parent != null) {
      if (!child.up.equals(parent)) {
        throw new IllegalArgumentException("Given parent is not the parent of the child");
      }
      if (child.isRightChild()) {
        if (parent.up == null) {
          root = child;
        } else {
          if (parent.isRightChild()) {
            parent.up.down[1] = child;
          } else {
            parent.up.down[0] = child;
          }
        }

        parent.down[1] = child.down[0];
        if (parent.down[1] != null) {
          parent.down[1].up = parent;
        }
        child.down[0] = parent;
        child.up = parent.up;
        parent.up = child;
      } else {
        if (parent.up == null) {
          root = child;
        } else {
          if (parent.isRightChild()) {
            parent.up.down[1] = child;
          } else {
            parent.up.down[0] = child;
          }
        }

        parent.down[0] = child.down[1];
        if (parent.down[0] != null) {
          parent.down[0].up = parent;
        }
        child.down[1] = parent;
        child.up = parent.up;
        parent.up = child;
      }
    }

  }

  /**
   * Get the size of the tree (its number of nodes).
   *
   * @return the number of nodes in the tree
   */
  public int size() {
    return size;
  }

  /**
   * Method to check if the tree is empty (does not contain any node).
   *
   * @return true of this.size() returns 0, false if this.size() != 0
   */
  public boolean isEmpty() {
    return this.size() == 0;
  }

  /**
   * Checks whether the tree contains the value *data*.
   *
   * @param data a comparable for the data value to check for
   * @return true if *data* is in the tree, false if it is not in the tree
   */
  public boolean contains(Comparable<T> data) {
    // null references will not be stored within this tree
    if (data == null) {
      throw new NullPointerException("This tree cannot store null references.");
    } else {
      Node<T> nodeWithData = this.findNode(data);
      // return false if the node is null, true otherwise
      return (nodeWithData != null);
    }
  }

  /**
   * Removes all keys from the tree.
   */
  public void clear() {
    this.root = null;
    this.size = 0;
  }

  /**
   * Helper method that will return the node in the tree that contains a specific key. Returns null
   * if there is no node that contains the key.
   *
   * @param data the data value for which we want to find the node that contains it
   * @return the node that contains the data value or null if there is no such node
   */
  protected Node<T> findNode(Comparable<T> data) {
    Node<T> current = this.root;
    while (current != null) {
      int compare = data.compareTo(current.data);
      if (compare == 0) {
        // we found our value
        return current;
      } else if (compare < 0) {
        if (current.down[0] == null) {
          // we have hit a null node and did not find our node
          return null;
        }
        // keep looking in the left subtree
        current = current.down[0];
      } else {
        if (current.down[1] == null) {
          // we have hit a null node and did not find our node
          return null;
        }
        // keep looking in the right subtree
        current = current.down[1];
      }
    }
    return null;
  }

  /**
   * This method performs an inorder traversal of the tree. The string representations of each data
   * value within this tree are assembled into a comma separated string within brackets (similar to
   * many implementations of java.util.Collection, like java.util.ArrayList, LinkedList, etc).
   *
   * @return string containing the ordered values of this tree (in-order traversal)
   */
  public String toInOrderString() {
    // generate a string of all values of the tree in (ordered) in-order
    // traversal sequence
    StringBuffer sb = new StringBuffer();
    sb.append("[ ");
    if (this.root != null) {
      Stack<Node<T>> nodeStack = new Stack<>();
      Node<T> current = this.root;
      while (!nodeStack.isEmpty() || current != null) {
        if (current == null) {
          Node<T> popped = nodeStack.pop();
          sb.append(popped.data.toString());
          if (!nodeStack.isEmpty() || popped.down[1] != null)
            sb.append(", ");
          current = popped.down[1];
        } else {
          nodeStack.add(current);
          current = current.down[0];
        }
      }
    }
    sb.append(" ]");
    return sb.toString();
  }

  /**
   * This method performs a level order traversal of the tree. The string representations of each
   * data value within this tree are assembled into a comma separated string within brackets
   * (similar to many implementations of java.util.Collection). This method will be helpful as a
   * helper for the debugging and testing of your rotation implementation.
   *
   * @return string containing the values of this tree in level order
   */
  public String toLevelOrderString() {
    StringBuffer sb = new StringBuffer();
    sb.append("[ ");
    if (this.root != null) {
      LinkedList<Node<T>> q = new LinkedList<>();
      q.add(this.root);
      while (!q.isEmpty()) {
        Node<T> next = q.removeFirst();
        if (next.down[0] != null)
          q.add(next.down[0]);
        if (next.down[1] != null)
          q.add(next.down[1]);
        sb.append(next.data.toString());
        if (!q.isEmpty())
          sb.append(", ");
      }
    }
    sb.append(" ]");
    return sb.toString();
  }

  public String toString() {
    return "level order: " + this.toLevelOrderString() + "\nin order: " + this.toInOrderString();
  }

  // Implement at least 3 tests using the methods below. You can
  // use your notes from lecture for ideas of rotation examples to test with.
  // Make sure to include rotations at the root of a tree in your test cases.
  // Give each of the methods a meaningful header comment that describes what is being
  // tested and make sure your tests have inline comments that help with reading your test code.
  // If you'd like to add additional tests, then name those methods similar to the ones given below.
  // Eg: public static boolean test4() {}
  // Do not change the method name or return type of the existing tests.
  // You can run your tests through the static main method of this class.

  // This is a basic tester for the rotate method. It checks that an error is thrown if
  // a parent and child are inputted incorrectly, and makes sure that roots, parents,
  // and children all stay in tack and properly in order for basic tree to both the
  // left and right.
  public static boolean testOne() {
    BinarySearchTree<Integer> BST = new BinarySearchTree<>();

    BST.insert(4);
    BST.insert(2);
    BST.insert(3);
    BST.insert(1);

    if (BST.root.data != 4) {
      return false;
    }

    try {
      BST.rotate(BST.findNode(2), BST.findNode(3));
      return false;
    } catch (IllegalArgumentException e) {
    }

    BST.rotate(BST.findNode(3), BST.findNode(2));
    if (BST.root.data != 4) {
      return false;
    }
    if (BST.root.down[0].data != 3) {
      return false;
    }
    if (BST.root.down[0].down[0].data != 2) {
      return false;
    }
    if (BST.root.down[0].down[0].down[0].data != 1) {
      return false;
    }

    BST = new BinarySearchTree<>();
    BST.insert(4);
    BST.insert(5);
    BST.insert(6);
    BST.insert(7);

    BST.rotate(BST.findNode(6), BST.findNode(5));
    if (BST.root.data != 4) {
      return false;
    }
    if (BST.root.down[1].data != 6) {
      return false;
    }
    if (BST.root.down[1].down[0].data != 5) {
      return false;
    }
    if (BST.root.down[1].down[1].data != 7) {
      return false;
    }

    return true;
  }

  // A less conventional tree to the right to make sure that a) the root changes appropriately,
  // and b) everything just works as it should when the root is changed
  public static boolean testTwo() {
    BinarySearchTree<Integer> BST = new BinarySearchTree<>();

    BST.insert(4);
    BST.insert(7);
    BST.insert(6);
    BST.insert(5);

    BST.rotate(BST.findNode(7), BST.findNode(4));

    if (BST.root.data != 7) {
      return false;
    }
    if (BST.root.down[0].data != 4) {
      return false;
    }
    if (BST.root.down[0].down[1].data != 6) {
      return false;
    }
    if (BST.root.down[0].down[1].down[0].data != 5) {
      return false;
    }

    return true;
  }

  // Tests a very large binary tree, making a certain node climb all the way to the top.
  // Tests out a variety of different rotations, and adds a new level to the right side.
  // Just one final check to make sure nodes change to where they are supposed to as well
  // as the root.
  public static boolean testThree() {
    BinarySearchTree<Integer> BST = new BinarySearchTree<>();

    BST.insert(8);
    BST.insert(4);
    BST.insert(12);
    BST.insert(2);
    BST.insert(6);
    BST.insert(10);
    BST.insert(14);
    BST.insert(1);
    BST.insert(3);
    BST.insert(5);
    BST.insert(7);
    BST.insert(9);
    BST.insert(11);
    BST.insert(13);
    BST.insert(15);

    BST.rotate(BST.findNode(7), BST.findNode(6));
    BST.rotate(BST.findNode(7), BST.findNode(4));
    BST.rotate(BST.findNode(7), BST.findNode(8));

    if (BST.root.data != 7) {
      return false;
    }
    if (BST.root.down[0].data != 4) {
      return false;
    }
    if (BST.root.down[1].data != 8) {
      return false;
    }
    if (BST.root.down[0].down[0].data != 2) {
      return false;
    }
    if (BST.root.down[0].down[1].data != 6) {
      return false;
    }
    if (BST.root.down[1].down[1].data != 12) {
      return false;
    }
    if (BST.root.down[0].down[0].down[0].data != 1) {
      return false;
    }
    if (BST.root.down[0].down[0].down[1].data != 3) {
      return false;
    }
    if (BST.root.down[0].down[1].down[0].data != 5) {
      return false;
    }
    if (BST.root.down[1].down[1].down[0].data != 10) {
      return false;
    }
    if (BST.root.down[1].down[1].down[1].data != 14) {
      return false;
    }
    if (BST.root.down[1].down[1].down[0].down[0].data != 9) {
      return false;
    }
    if (BST.root.down[1].down[1].down[0].down[1].data != 11) {
      return false;
    }
    if (BST.root.down[1].down[1].down[1].down[0].data != 13) {
      return false;
    }
    if (BST.root.down[1].down[1].down[1].down[1].data != 15) {
      return false;
    }

    return true;
  }

  /**
   * Main method to run tests. If you'd like to add additional test methods, add a line for each of
   * them.
   *
   * @param args
   */
  public static void main(String[] args) {
    System.out.println("Test 1 passed: " + testOne());
    System.out.println("Test 2 passed: " + testTwo());
    System.out.println("Test 3 passed: " + testThree());
  }

}
