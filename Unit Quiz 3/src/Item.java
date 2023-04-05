import java.util.Objects;

/**
 * This class models Item Objects. Items are comparable with respect to the values of their prices.
 */
class Item implements
    Comparable<Item> { // TODO Define the Item class to implement the Comparable interface.
  // An Item must be compared to another Item, ONLY.
  private final String name; // name of this item
  private final int price; // price of this item
  // PROVIDED CONSTRUCTOR

  /**
   * Creates a new Item object with specific name and price
   *
   * @param name  name of this item. We assume the name is not null and not blank
   * @param price price of this item. We assume price is a positive integer
   */
  public Item(String name, int price) {
    this.name = name;
    this.price = price;
  }
  // PROVIDED Item.toString method

  /**
   * Returns a String representation of this item formatted as "name($price)"
   *
   * @return a String representation of this item
   */
  @Override
  public String toString() {
    return name + "($" + price + ")";
  }

  /**
   * Checks whether this Item equals another object passed as input
   *
   * @return true if other is instanceof Item and has the exact same values for name and price as
   * this Item.
   */
  @Override
  public boolean equals(Object other) {
    if (this == other)
      return true;
    if (other == null || !(other instanceof Item item))
      return false;
    return price == item.price && (Objects.equals(name, item.name));
  }


  // TODO Override/Implement the Comparable.compareTo method.
  // Items are compared with respect to their prices.
  // Item.compareTo method MUST take an input parameter of type Item
  // The compareTo method compares this item to the other item passed as input
  // It returns zero if this item and the other item have the same value of price, a negative
  // integer if the price of this item is less than the price of the other input Item and, a
  // positive integer otherwise.
  // For instance, an item with price 3 is less than an item with price 10
  public int compareTo(Item other) {
    return this.price - other.price;
  }
}
// Checkpoint: SAVE YOUR SOURCE FILE (Ctrl/Cmd + S)
