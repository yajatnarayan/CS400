import java.util.EmptyStackException;

public class FancyStackString {

  private DoublyLinkedNode<String> head; // head of the linked list implementing this stack.
  private DoublyLinkedNode<String> tail; // head of the linked list implementing this stack.
  private int size; // Total number of elements stored in this stack. This excludes the dummy node

  public FancyStackString() {
    DoublyLinkedNode<String> dummyNode = new DoublyLinkedNode<>("dummy");
    head = dummyNode;
    tail = dummyNode;
  }

  public boolean isEmpty() {
    return size == 0;
  }

  public int size() {
    return size;
  }

  public String peek() {
    if (isEmpty())
      throw new EmptyStackException();
    return head.getNext().getData();
  }

  public void push(String toAdd) {
    if (toAdd == null || toAdd.isBlank()) {
      throw new NullPointerException(
          "It is NOT allowed to push null references or blank strings " + "into this stack.");
    }
    if (toAdd.equals("dummy")) {
      throw new IllegalArgumentException(
          "It is NOT allowed to push the string \"dummy\" into " + "this stack.");
    }
    DoublyLinkedNode<String> newNode = new DoublyLinkedNode<>(toAdd);
    if (isEmpty()) {
      head.setNext(newNode);
      newNode.setPrevious(head);
      tail = newNode;
    } else {
      DoublyLinkedNode<String> nextNode = head.getNext();
      newNode.setNext(nextNode);
      newNode.setPrevious(head);
      nextNode.setPrevious(newNode);
      head.setNext(newNode);
    }
    size++;
  }

  public String pop() {
    if (isEmpty())
      throw new EmptyStackException();

    String data = head.getNext().getData();
    if (size == 1) {
      head.setNext(null);
      tail = head;
    } else {
      DoublyLinkedNode<String> toRemove = head.getNext();
      DoublyLinkedNode<String> next = toRemove.getNext();
      head.setNext(next);
      next.setPrevious(head);
      toRemove.setNext(null);
      toRemove.setPrevious(null);
    }
    size--;
    return data;
  }

  @Override
  public String toString() {
    String s = "";
    DoublyLinkedNode<String> current = head;
    while (current != null) {
      s += current.getData() + " ";
      current = current.getNext();
    }
    return s.trim();
  }

  public static void demo() {
    FancyStackString stack = new FancyStackString();
    System.out.println("Empty newly created stack: " + stack.isEmpty());
    stack.push("e0");
    stack.push("e1");
    stack.push("e2");
    stack.push("e3");
    System.out.println("stack.peek(): " + stack.peek());
    System.out.println("stack.size(): " + stack.size());
    System.out.println("String representation of the nodes connected in this stack starting from head:");
    System.out.println(stack);
  }

  public static void main(String[] args) {
    demo();
  }
}
