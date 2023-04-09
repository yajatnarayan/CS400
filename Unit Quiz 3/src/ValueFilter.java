import java.util.ArrayList;

public class ValueFilter {
  public static void main(String[] args) {
    ArrayList<Integer> userValues  = new ArrayList<Integer>();

    userValues.add(-8);
    userValues.add(3);
    userValues.add(0);
    userValues.add(-2);
    userValues.add(-6);

    System.out.print("Valid:");

    for (Integer currVal : userValues) {
      if (currVal > 1) {
        System.out.print(" " + currVal);
      }
    }

    System.out.println();
  }
}
