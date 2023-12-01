import java.util.LinkedList;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.NoSuchElementException;

public class HashtableMap<KeyType, ValueType> implements MapADT<KeyType, ValueType> {
  protected class Pair {
    public KeyType key;
    public ValueType value;

    public Pair(KeyType key, ValueType value) {
      this.key = key;
      this.value = value;
    }
  }


  protected LinkedList<Pair>[] table;

  @SuppressWarnings("unchecked")
  public HashtableMap(int capacity) {
    table = (LinkedList<Pair>[]) new LinkedList[capacity];
  }

  public HashtableMap() {  // with default capacity = 32
    this(32);
  }

  @Override
  public void put(KeyType key, ValueType value)
      throws IllegalArgumentException, NullPointerException {
    if (key == null) {
      throw new NullPointerException("Key cannot be null");
    }

    if (getSize() >= .75 * getCapacity()) {
      resize();
    }
    int index = key.hashCode() % table.length;
    LinkedList<Pair> list = table[index];
    if (list == null) {
      list = new LinkedList<>();
      table[index] = list;
    }
    for (Pair p : list) {
      if (p.key.equals(key)) {
        throw new IllegalArgumentException("Key already exists");
      }
    }
    list.add(new Pair(key, value));
  }

  private void resize() {
    LinkedList<Pair>[] oldTable = table;
    table = (LinkedList<Pair>[]) new LinkedList[oldTable.length * 2];
    for (LinkedList<Pair> bucket : oldTable) {
      if (bucket != null) {
        for (Pair p : bucket) {
          int index = (p.key.hashCode()) % table.length;
          LinkedList<Pair> list = table[index];
          if (list == null) {
            list = new LinkedList<>();
            table[index] = list;
          }
          list.add(p);
        }
      }
    }
  }

  @Override
  public boolean containsKey(KeyType key) {
    int index = key.hashCode() % table.length;
    LinkedList<Pair> list = table[index];
    if (list != null) {
      for (Pair p : list) {
        if (p.key.equals(key)) {
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public ValueType get(KeyType key) throws NoSuchElementException {
    int index = key.hashCode() % table.length;
    LinkedList<Pair> list = table[index];
    if (list != null) {
      for (Pair p : list) {
        if (p.key.equals(key)) {
          return p.value;
        }
      }
    }
    throw new NoSuchElementException("Key not found");
  }

  @Override
  public ValueType remove(KeyType key) throws NoSuchElementException {
    int index = key.hashCode() % table.length;
    LinkedList<Pair> list = table[index];
    if (list != null) {
      for(Pair p : list){
        if (p.key.equals(key)) {
          list.remove(p);
          return p.value;
        }
      }
    }
    throw new NoSuchElementException("Key not found");
  }

  @Override
  public void clear() {
    for (int i = 0; i < table.length; i++) {
      if (table[i] != null) {
        table[i].clear();
      }
    }
  }

  @Override
  public int getSize() {
    int size = 0;
    for (LinkedList<Pair> list : table) {
      if (list != null) {
        size += list.size();
      }
    }
    return size;
  }

  @Override
  public int getCapacity() {
    return table.length;
  }

  @Test
  public void testPutAndGet() {
    // Test put and get methods, including handling of null and duplicate keys
    HashtableMap<String, String> map = new HashtableMap<>(8);

    map.put("a", "1");
    map.put("b", "2");
    map.put("c", "3");
    map.put("d", "4");
    map.put("e", "5");

    assertThrows(IllegalArgumentException.class, () -> map.put("b", "2"),
        "Duplicate key should throw IllegalArgumentException");
    assertThrows(NullPointerException.class, () -> map.put(null, "3"),
        "Null key should throw NullPointerException");

    assertEquals("1", map.get("a"), "get does not return correct value");
    assertThrows(NoSuchElementException.class, () -> map.get("f"),
        "Non-existent key should throw NoSuchElementException");
  }

  @Test
  public void testContainsKey() {
    // Test containsKey method
    HashtableMap<String, String> map = new HashtableMap<>();

    map.put("a", "1");
    map.put("b", "2");
    map.put("c", "3");
    map.put("d", "4");
    map.put("e", "5");

    assertTrue(map.containsKey("d"), "containsKey should return true for existing key");
    assertFalse(map.containsKey("f"), "containsKey should return false for non-existent key");
  }

  @Test
  public void testRemove() {
    // Test remove method
    HashtableMap<String, String> map = new HashtableMap<>();

    map.put("a", "1");
    map.put("b", "2");
    map.put("c", "3");
    map.put("d", "4");
    map.put("e", "5");

    String removedValue = map.remove("c");

    assertEquals("3", removedValue, "remove should return the correct value");
    assertThrows(NoSuchElementException.class, () -> map.remove("f"),
        "Removing non-existent key should throw NoSuchElementException");
  }

  @Test
  public void testClearAndSize() {
    // Test clear method and size tracking
    HashtableMap<String, String> map = new HashtableMap<>();

    map.put("a", "1");
    map.put("b", "2");
    map.put("c", "3");
    map.put("d", "4");
    map.put("e", "5");

    map.clear();

    assertEquals(0, map.getSize(), "clear should reset the size to 0");
    assertThrows(NoSuchElementException.class, () -> map.get("a"),
        "After clear, getting any key should throw NoSuchElementException");
  }

  @Test
  public void testGetCapacity() {
    // Test getCapacity method
    HashtableMap<String, String> map = new HashtableMap<>();

    assertEquals(32, map.getCapacity(), "getCapacity should return the correct initial capacity");

    map.put("a", "1");
    map.put("b", "2");
    map.put("c", "3");
    map.put("d", "4");
    map.put("e", "5");

    assertEquals(32, map.getCapacity(), "getCapacity should remain the same after adding elements");
  }
}



