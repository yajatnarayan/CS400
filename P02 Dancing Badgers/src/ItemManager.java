public class ItemManager {
  public static void main(String[] args) {
    Item<Integer> itemInt = new Item<Integer>(25);
    Item<Character> itemChar = new Item<Character>('p');

    itemInt.updateCount(24);
    itemInt.updateCount(29);

    itemChar.updateCount('w');
    itemChar.updateCount('p');
  }
}
