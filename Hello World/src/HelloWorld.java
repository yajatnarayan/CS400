import java.util.Scanner;

public class HelloWorld {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int numInstances = scanner.nextInt();
    scanner.nextLine(); // consume the newline character

    String[] instances = new String[numInstances];
    for (int i = 0; i < numInstances; i++) {
      instances[i] = scanner.nextLine();
    }

    for (String instance : instances) {
      System.out.println("Hello, " + instance + "!");
    }

    scanner.close();
  }
}
