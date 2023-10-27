import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Scanner;

public class Frontend implements IndividualFrontendInterface<KeyListInterface<MovieClass>> {
  private Scanner scannerReference;
  private final BackendClass backendReference;
  private final boolean loop = true;

  /**
   * Constructor for the Frontend class.
   *
   * @param backEnd The BackendClass instance to be associated with this Frontend.
   * @param scnr    The Scanner instance to be used for input.
   */
  public Frontend(BackendClass backEnd, Scanner scnr) {
    this.scannerReference = scnr;
    this.backendReference = backEnd;
  }

  /**
   * Starts the command loop for interacting with the Frontend.
   *
   * @param scnr The Scanner instance for reading user input.
   * @return A message indicating the termination of the command loop.
   */
  @Override
  public String StartCommandLoop(Scanner scnr) {
    // Set the scannerReference to the provided Scanner object.
    scannerReference = scnr;
    String output;

    // Start an infinite loop to continuously prompt for user commands.
    while (true) {
      // Display a menu of available commands to the user.
      System.out.print(
          "[1] Load File \n" +
              "[2] Get Movies with Minimum Duration of \n" +
              "[3] Get Movies within threshold \n" +
              "[4] Exit \n" +
              "Enter a command: ");

      // Read the user's command choice.
      int command = commandLoopHelper();

      // Check if the command is invalid (-1), and display an error message if so.
      if (command == -1) {
        System.out.println("Invalid input");
        continue;
      }

      // Handle different user commands.
      if (command == 1) {
        // Command to load a file.
        System.out.println("Please input the name of the file: ");
        String name = scnr.nextLine();
        try {
          // Attempt to load the file and provide feedback.
          LoadFile(name);
          System.out.println("File loaded successfully");
        } catch (NullPointerException e) {
          System.out.println("Invalid input");
        } catch (FileNotFoundException e) {
          System.out.println("Invalid input");
        }
      } else if (command == 2) {
        // Command to get movies with a minimum duration.
        if (isEmpty()) {
          System.out.println("No files loaded");
          continue;
        }
        System.out.println("Please input the minimum duration in minutes: ");
        try {
          command = commandLoopHelper();
          if (command == -1) {
            System.out.println("Invalid min duration bound");
            continue;
          }
          // Retrieve movies with the specified minimum duration and display them.
          output = getMoviesWithMinimumDuration(command);
          if (output.equals("")) {
            System.out.println("No loaded movies match such criteria");
          } else {
            System.out.println(output);
          }
        } catch (Exception e) {
          System.out.println("Invalid input for duration");
        }
      } else if (command == 3) {
        // Command to get movies within a duration threshold.
        if (isEmpty()) {
          System.out.println("No files loaded");
          continue;
        }
        System.out.println("Please input the lower threshold (in minutes): ");
        int low = 0;
        int high = 0;
        low = commandLoopHelper();
        if (low == -1) {
          System.out.println("Invalid lower bound");
          continue;
        }
        System.out.println("Please input the higher threshold (in minutes): ");
        high = commandLoopHelper();
        if (high == -1) {
          System.out.println("Invalid upper bound");
          continue;
        }
        if (low < high) {
          // Retrieve movies within the specified duration threshold and display them.
          output = getMoviesWithinThreshold(low, high);
          if (output.equals("")) {
            System.out.println("No loaded movies match such criteria");
          } else {
            System.out.println(output);
          }
        } else {
          System.out.println("Invalid inputs");
        }
      } else if (command == 4) {
        // Command to exit the command loop.
        ExitCommandLoop();
        break;
      } else {
        // Handle invalid commands.
        System.out.println("Invalid input");
      }
    }
    // Return a message indicating the termination of the command loop.
    return "Command loop terminated.";
  }

  /**
   * Helper method to parse integer input from the user.
   *
   * @return The parsed integer, or -1 if input is not a valid integer.
   */
  private int commandLoopHelper() {
    try {
      int output = Integer.parseInt(scannerReference.nextLine());
      return output;
    } catch (Exception e) {
      return -1;
    }
  }

  /**
   * Loads data from a file into the Backend.
   *
   * @param fileToLoad The name of the file to load.
   * @return True if the file was loaded successfully, false otherwise.
   * @throws NullPointerException  If the fileToLoad is null.
   * @throws FileNotFoundException If the file specified by fileToLoad is not found.
   */
  @Override
  public boolean LoadFile(String fileToLoad) throws NullPointerException, FileNotFoundException {
    return backendReference.readDataFromFile(fileToLoad) != null;
  }

  /**
   * Retrieves movies with a minimum duration in minutes.
   *
   * @param mins The minimum duration in minutes.
   * @return A string containing information about matching movies.
   */
  @Override
  public String getMoviesWithMinimumDuration(int mins) {
    int i = 0;
    String output = "";
    IterableMultiKeyRBT<MovieClass> arr = backendReference.getMoviesWithMinimumDuration(mins);
    Iterator<MovieClass> iterator = arr.iterator();
    while (iterator.hasNext()) {
      output += iterator.next().toString() + "\n";
    }
    return output;
  }

  /**
   * Retrieves movies with durations within a specified threshold.
   *
   * @param firstThreshold  The lower threshold in minutes.
   * @param secondThreshold The upper threshold in minutes.
   * @return A string containing information about matching movies.
   */
  @Override
  public String getMoviesWithinThreshold(int firstThreshold, int secondThreshold) {
    int i = 0;
    String output = "";
    IterableMultiKeyRBT<MovieClass> arr =
        backendReference.getMoviesWithinThreshold(firstThreshold, secondThreshold);
    Iterator<MovieClass> iterator = arr.iterator();
    while (iterator.hasNext()) {
      output += iterator.next().toString() + "\n";
    }
    return output;
  }

  /**
   * Returns a string representation of movies with minimum duration.
   *
   * @return A string containing information about movies with minimum duration.
   */
  @Override
  public String toString() {
    String output = "";
    IterableMultiKeyRBT<MovieClass> arr = backendReference.getMoviesWithMinimumDuration(0);
    Iterator<MovieClass> iterator = arr.iterator();
    while (iterator.hasNext()) {
      output += iterator.next().toString() + "\n";
    }
    return output;
  }

  /**
   * Exits the command loop.
   */
  @Override
  public void ExitCommandLoop() {
    System.out.println("Exiting command loop.");
  }

  /**
   * Inserts a key into the data structure.
   *
   * @param key The key to insert.
   * @return True if the key was successfully inserted, false otherwise.
   * @throws NullPointerException If the key is null.
   */
  @Override
  public boolean insert(KeyListInterface<MovieClass> key) throws NullPointerException {
    return backendReference.movieRBT.insert(key);
  }

  /**
   * Checks if the data structure contains a specific data element.
   *
   * @param data The data to check for.
   * @return True if the data is found in the data structure, false otherwise.
   */
  @Override
  public boolean contains(Comparable<KeyListInterface<MovieClass>> data) {
    return backendReference.movieRBT.findNode(data) != null;
  }

  /**
   * Gets the size of the data structure.
   *
   * @return The number of elements in the data structure.
   */
  @Override
  public int size() {
    return backendReference.movieRBT.size();
  }

  /**
   * Checks if the data structure is empty.
   *
   * @return True if the data structure is empty, false otherwise.
   */
  @Override
  public boolean isEmpty() {
    return backendReference.movieRBT.isEmpty();
  }

  /**
   * Clears all elements from the data structure.
   */
  @Override
  public void clear() {
    backendReference.movieRBT = new IterableMultiKeyRBT<>();
  }

  /**
   * Gets an iterator for the data structure.
   *
   * @return An iterator for the data structure.
   */
  @Override
  public Iterator<MovieClass> iterator() {
    return backendReference.movieRBT.iterator();
  }

  /**
   * Main method to run the Frontend application.
   *
   * @param args Command-line arguments (not used in this implementation).
   */
  public static void main(String[] args) {
    BackendClass backend = new BackendClass();
    Frontend frontend = new Frontend(backend, new Scanner(""));
    frontend.StartCommandLoop(new Scanner(System.in));
  }
}
