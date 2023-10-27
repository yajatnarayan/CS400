// --== CS400 Fall 2023 File Header Information ==--
// Name: Travis Johnson
// Email: trjohnson34@wisc.edu
// Group: C39
// TA: Manas Trivedi
// Lecturer: <name of your lecturer>
// Notes to Grader: <optional extra notes>

import java.util.Iterator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.NoSuchElementException;
import java.util.Stack;

public class IterableMultiKeyRBT<T extends Comparable<T>> extends RedBlackTree<KeyListInterface<T>>
    implements IterableMultiKeySortedCollectionInterface<T> {

  private int numKeys; // number of keys in the tree
  private Comparable<T> iterationStartPoint; // data point where iteration is supposed to start

  /**
   * constructor for the tree class
   */
  public IterableMultiKeyRBT() {
    this.numKeys = 0;
    this.iterationStartPoint = null;
  }

  /**
   * Inserts a single key into the tree
   *
   * @param key object to insert
   * @return a boolean if the key is original or not
   */
  @Override
  public boolean insertSingleKey(T key) {
    numKeys += 1;
    KeyList<T> keyList = new KeyList<>(key);
    if (contains(keyList)) {
      Node<KeyListInterface<T>> node = findNode(keyList);
      if (node.data instanceof KeyList) {
        node.data.addKey(key);
      }
      return false;
    }
    insert(keyList);
    return true;
  }

  /**
   * Gets the number of keys in the tree
   *
   * @return
   */
  @Override
  public int numKeys() {
    return numKeys;
  }

  /**
   * Helper method that gets a stack of all the nodes with higher data values on a direct path to
   * the iterationStartPoint
   *
   * @return the stack that is retrieved
   */

  private Stack<Node<KeyListInterface<T>>> getStartStack() {
    Stack<Node<KeyListInterface<T>>> stack = new Stack<>();
    Node<KeyListInterface<T>> currentNode = root;
    if (iterationStartPoint == null) {
      while (currentNode != null) {
        stack.push(currentNode);
        currentNode = currentNode.down[0];
      }
    } else {
      while (currentNode != null) {
        T data = currentNode.data.iterator().next();
        if (iterationStartPoint.compareTo(data) < 0) {
          stack.push(currentNode);
          currentNode = currentNode.down[0];
        } else if (iterationStartPoint.compareTo(data) > 0) {
          currentNode = currentNode.down[1];
        } else {
          stack.push(currentNode);
          break;
        }
      }
    }
    return stack;
  }

  /**
   * Returns an iteration of all the keys greater than or equal to the iteration start point, or all
   * if iteration start point is null
   *
   * @return the iteration of the tree
   */
  @Override
  public Iterator<T> iterator() {
    Iterator<T> iter = new Iterator<T>() {
      Stack<Node<KeyListInterface<T>>> stack = getStartStack();
      Iterator<T> currentIterator = (stack.isEmpty()) ? null : stack.peek().data.iterator();

      @Override
      public boolean hasNext() {
        if (currentIterator != null && currentIterator.hasNext()) {
          return true;
        }

        while (!stack.isEmpty()) {
          Node<KeyListInterface<T>> currentNode = stack.pop().down[1];
          while (currentNode != null) {
            stack.push(currentNode);
            currentNode = currentNode.down[0];
          }
          if (!stack.isEmpty()) {
            currentIterator = stack.peek().data.iterator();
            if (currentIterator.hasNext()) {
              return true;
            }
          }
        }

        return false;
      }

      @Override
      public T next() {
        if (hasNext()) {
          return currentIterator.next();
        }
        throw new NoSuchElementException();
      }
    };
    return iter;
  }

  /**
   * sets the iteration start point
   *
   * @param startPoint the start point to set for iterations
   */
  @Override
  public void setIterationStartPoint(Comparable<T> startPoint) {
    iterationStartPoint = startPoint;
  }

  /**
   * Inserts a original data point into the tree
   *
   * @param data the data being inserted
   * @return true if the key is inserted correctly
   * @throws NullPointerException if data is null
   */
  @Override
  public boolean insert(KeyListInterface<T> data) throws NullPointerException {
    return super.insert(data);
  }

  /**
   * Checks if the new data is already in the tree
   *
   * @param data the data we're checking thats already in the tree
   * @return true if the data is already in the tree
   */
  @Override
  public boolean contains(Comparable<KeyListInterface<T>> data) {
    return findNode(data) != null;
  }

  /**
   * returns size of the tree
   *
   * @return size of the tree
   */
  @Override
  public int size() {
    return super.size();
  }

  /**
   * checks if the tree is empty
   *
   * @return true if the tree is empty
   */
  @Override
  public boolean isEmpty() {
    return numKeys == 0;
  }

  /**
   * clears and resets the tree
   */
  @Override
  public void clear() {
    numKeys = 0;
    super.clear();
  }

  /**
   * Tests the insertSingleKey method to make sure that it allows for a first node with unique data
   * is accepted, but a node without unique data is not accepted
   */
  @Test
  public void testInsertSingleKey() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    // Node with unique data should be inserted correctly
    Assertions.assertTrue(tree.insertSingleKey(5), "Expected to be successfully inserted");
    // Node with non-unique data should not be inserted correctly
    Assertions.assertFalse(tree.insertSingleKey(5), "Expected to not be successfully inserted");

    //adding more keys to the tree
    tree.insertSingleKey(7);
    tree.insertSingleKey(9);

    // the following tests make sure the RBT is still working as intended
    // as well as that the node containing the keys with data 5 is one node
    // not split into two

    KeyList<Integer> variable = new KeyList<>(7);
    Assertions.assertEquals(tree.root, tree.findNode(variable));

    variable = new KeyList<>(9);
    Assertions.assertEquals(tree.root.down[1], tree.findNode(variable));

    variable = new KeyList<>(5);
    Assertions.assertEquals(tree.root.down[0], tree.findNode(variable));

    Assertions.assertNull(tree.root.down[1].down[1]);
    Assertions.assertNull(tree.root.down[1].down[0]);
  }

  /**
   * Tests the method numKeys to make sure it returns the number of keys in the tree
   */
  @Test
  public void testNumKeys() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();
    if (tree.numKeys() != 0) {
      Assertions.fail();
    }
    // inserts a key, makes sure that numKeys is updated
    tree.insertSingleKey(1);
    if (tree.numKeys() != 1) {
      Assertions.fail();
    }
    // inserts another key, makes sure that numKeys is updated
    tree.insertSingleKey(5);
    if (tree.numKeys() != 2) {
      Assertions.fail();
    }

    tree.insertSingleKey(7);
    Assertions.assertEquals(tree.numKeys, 3);
  }

  /**
   * Tests the iterator method for the tree. Makes sure that values are returned in the right order
   */
  @Test
  public void testIterator() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    // inserts single keys out of order
    tree.insertSingleKey(1);
    tree.insertSingleKey(9);
    tree.insertSingleKey(7);
    tree.insertSingleKey(7);
    tree.insertSingleKey(4);

    Iterator<Integer> iterator = tree.iterator();

    // following lines make sure the iterator returns the correct values
    Assertions.assertEquals(1, iterator.next());
    Assertions.assertEquals(4, iterator.next());
    Assertions.assertEquals(7, iterator.next());
    Assertions.assertTrue(iterator.hasNext());
    Assertions.assertEquals(7, iterator.next());
    Assertions.assertTrue(iterator.hasNext());
    Assertions.assertEquals(9, iterator.next());
    Assertions.assertFalse(iterator.hasNext());

    try { // makes sure that the correct exception is thrown whenever we try to get an invalid next
      iterator.next();
      Assertions.fail();
    } catch (NoSuchElementException e) {
    } catch (Exception e) {
      Assertions.fail();
    }

    tree.iterationStartPoint = 4; // sets the iterationStartPoint so we can test that

    iterator = tree.iterator();

    Assertions.assertEquals(4, iterator.next());
    Assertions.assertTrue(iterator.hasNext());
    Assertions.assertEquals(7, iterator.next());
    Assertions.assertEquals(7, iterator.next());
    Assertions.assertEquals(9, iterator.next());

    // just a more rigorous test, making sure duplicates are correctly printed

    tree.insertSingleKey(13);
    tree.insertSingleKey(13);
    tree.insertSingleKey(15);
    tree.insertSingleKey(17);
    tree.insertSingleKey(11);
    tree.insertSingleKey(12);
    tree.insertSingleKey(10);
    tree.insertSingleKey(13);

    tree.iterationStartPoint = 7; // changes start point to a duplicate, making sure it still works
    iterator = tree.iterator();

    Assertions.assertEquals(7, iterator.next());
    Assertions.assertTrue(iterator.hasNext());
    Assertions.assertEquals(7, iterator.next());
    Assertions.assertEquals(9, iterator.next());
    Assertions.assertTrue(iterator.hasNext());
    Assertions.assertEquals(10, iterator.next());
    Assertions.assertEquals(11, iterator.next());
    Assertions.assertEquals(12, iterator.next());
    Assertions.assertEquals(13, iterator.next());
    Assertions.assertEquals(13, iterator.next());
    Assertions.assertEquals(13, iterator.next());
    Assertions.assertEquals(15, iterator.next());
    Assertions.assertEquals(17, iterator.next());
  }

  /**
   * Tests the clear method of the tree
   */
  @Test
  public void testClear() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    // inserts single keys
    tree.insertSingleKey(1);
    tree.insertSingleKey(9);
    tree.insertSingleKey(7);
    tree.insertSingleKey(4);

    //makes sure they're inserted correctly
    Assertions.assertEquals(4, tree.numKeys());

    tree.clear();
    //makes sure the tree is cleared correctly
    Assertions.assertEquals(0, tree.numKeys());
    Assertions.assertNull(tree.root);
  }

  /**
   * Tests the isEmpty method of the tree
   */
  @Test
  public void testIsEmpty() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    Assertions.assertTrue(tree.isEmpty());

    // inserts single key
    tree.insertSingleKey(1);

    //makes sure the tree is no longer empty after a key is entered
    Assertions.assertFalse(tree.isEmpty());
  }

  /**
   * tests the getSize method of the tree
   */
  @Test
  public void testSize() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    // inserts single keys
    tree.insertSingleKey(1);
    tree.insertSingleKey(2);

    // makes sure unique keys change the size of the tree
    Assertions.assertEquals(tree.size(), 2);

    tree.insertSingleKey(1);

    // makes sure duplicate keys don't change the size of the tree
    Assertions.assertEquals(tree.size(), 2);
  }

  /**
   * Tests the contains method of the tree
   */
  @Test
  public void testContains() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    Assertions.assertFalse(tree.contains(new KeyList<>(2)));

    // inserts single keys
    tree.insertSingleKey(1);
    tree.insertSingleKey(2);

    // makes sure contains works for unique keys
    Assertions.assertTrue(tree.contains(new KeyList<>(2)));
    Assertions.assertTrue(tree.contains(new KeyList<>(1)));

    tree.insertSingleKey(2);

    // makes sure contains works for duplicate keys
    Assertions.assertTrue(tree.contains(new KeyList<>(2)));
  }

  /**
   * Tests the insert method of the tree
   */
  @Test
  public void testInsert() {
    IterableMultiKeyRBT<Integer> tree = new IterableMultiKeyRBT<>();

    tree.insert(new KeyList<>(2));

    // makes sure that insert is used properly, numKeys isn't incremented since
    // it isn't insert single key
    Assertions.assertEquals(tree.numKeys(), 0);
    Assertions.assertEquals(tree.size(), 1);
    Assertions.assertTrue(tree.contains(new KeyList<>(2)));
  }
}
