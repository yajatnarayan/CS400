import java.io.File;
import java.nio.file.NoSuchFileException;
import java.util.Scanner;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * The Frontend class provides a user interface for interacting with the Backend. It allows users to
 * load data, display statistics, find connections, and exit the application.
 */
public class Frontend implements FrontendInterface {

  private Backend backend; // Assuming Backend implements BackendInterface
  private Scanner scanner;

  /**
   * Constructor for Frontend.
   *
   * @param backend The backend instance to be used by this frontend.
   * @param scanner The scanner for reading user input.
   */
  public Frontend(Backend backend, Scanner scanner) {
    this.backend = backend;
    this.scanner = scanner;
  }

  /**
   * Starts the command loop for the application. Presents options to the user and processes their
   * input.
   */
  @Override
  public void startCommandLoop() {
    boolean loaded = false;
    System.out.println("Welcome to the Social Network!");

    while (true) {
      System.out.println("Enter a command: ");
      System.out.println("1. Specify and load data file");
      System.out.println("2. Show statistics");
      System.out.println("3. Find closest connection");
      System.out.println("4. Exit app");

      String input = scanner.nextLine();
      int choice = 0;

      try {
        choice = Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.println("Invalid input! Please enter a number.");
        continue; // Skip to the next iteration
      }

      switch (choice) {
        case 1:
          System.out.println("Enter the file path: ");
          String filePath = scanner.nextLine();
          try {
            specifyAndLoadData(filePath);
            loaded = true;
          } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
          }
          break;
        case 2:
          if (!loaded) {
            System.out.println("No file loaded. Please load a file first.");
            break;
          }
          showStats();
          break;
        case 3:
          if (!loaded) {
            System.out.println("No file loaded. Please load a file first.");
            break;
          }
          System.out.println("Enter the first participant: ");
          String person1 = scanner.nextLine();
          System.out.println("Enter the second participant: ");
          String person2 = scanner.nextLine();
          findConnection(person1, person2);
          break;
        case 4:
          exit();
          return; // Exit the loop
        default:
          System.out.println("Invalid choice! Please enter a number between 1 and 4.");
      }
    }
  }

  /**
   * Specifies and loads data from the provided file path.
   *
   * @param filePath The path of the file to be loaded.
   * @throws NoSuchFileException if the file does not exist.
   */
  @Override
  public void specifyAndLoadData(String filePath) throws NoSuchFileException {
    File file = new File(filePath);
    if (!file.exists()) {
      System.out.println("File does not exist. Please enter a valid file path.");
      return;
    }

    boolean success = backend.readData(file);
    if (success) {
      System.out.println("Data loaded successfully!");
    } else {
      System.out.println("Failed to load data. Please check the file format.");
    }
  }

  /**
   * Displays the statistics of the currently loaded graph.
   */
  @Override
  public void showStats() {
    String stats = backend.getStatistics();
    System.out.println(stats);
  }

  /**
   * Finds and displays the closest connection between two participants.
   *
   * @param person1 The first participant.
   * @param person2 The second participant.
   */
  @Override
  public void findConnection(String person1, String person2) {
    try {
      List<String> connectionPath = backend.getClosestConnection(person1, person2);
      System.out.println("Closest connection between " + person1 + " and " + person2 + ":");
      connectionPath.forEach(System.out::println);
    } catch (NoSuchElementException e) {
      System.out.println("No connection found or one of the participants does not exist.");
    }
  }

  /**
   * Exits the application.
   */
  @Override
  public void exit() {
    System.out.println("Exiting application.");
    scanner.close();
  }

  /**
   * The main method to start the application.
   *
   * @param args Command-line arguments (not used).
   */
  public static void main(String[] args) {
    Backend backend = new Backend();
    Scanner scan = new Scanner(System.in);
    Frontend main = new Frontend(backend, scan);
    main.startCommandLoop();
  }

}
