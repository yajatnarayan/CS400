import java.nio.file.NoSuchFileException;

/**
 * IndividualFrontendInterface provides an interface for the methods used to interact with the user.
 * It prompts the user to select a command, then requests any necessary detials aobut the command
 * from the user, and then displays the results of the command by using the backend implementation
 */
public interface FrontendInterface {
  //Scanner scnr;
  //BackendInterface backend;

  /**
   * Constructor for the frontend class. It takes the backend instance and a scanner instance that
   * takes user input to interact with the frontend.
   *
   * @param backend Backend instance of the backend class.
   *
   * @param scnr Java.util.Scanner instance used to obtain user input.
   *
   * public IndividualFrontendInterface(BackendInterface backend, Scanner scnr){
   * this.scnr = scnr;
   * this.backend = backend;
   * }
   */

  /**
   * This method starts the main command loops for the user, it allows the user to select a command,
   * requesting necessary details about the command, then displays the results fo the command
   */
  public void startCommandLoop() throws NoSuchFileException;

  /**
   * Method that tries to read a file given by the user. If the file successfully loads, then the
   * method ends. If the file does not load, the method will tell the user there was a problem with
   * the input and will give instructions to the user on how to properly write a file path to
   * successfuly load file. After this, the method will make the user try again. This will repeat
   * until the user enters input that successfully loads a file.
   */
  public void specifyAndLoadData(String filePath) throws NoSuchFileException;

  /**
   * Method that shows all the statistics inside the dataset given. The method will print out a
   * String that shows the number of participants (nodes), number of friendships (edges) and average
   * number of friends of the dataset.
   */
  public void showStats();

  /**
   * Method that grabs user input to find the connection between two participants. The user input
   * should be the name of two participants that are inside the database. The method will first ask
   * the user for the name of the first participant and then for the second participant after the
   * user gives the name of the first participant. If either of the participants do not exist in the
   * dataset, the method will tell the user that the participant does not exist, give them
   * instructions on how to properly write the name of the participant, and then prompt the user to
   * try again. Once the user sends input where both participants exist, the method will find the
   * closest connection between the two participants. The method will print out a string with the
   * names of people that consist of the closest/fastest connection between the first and second
   * participant.
   */
  public void findConnection(String person1, String person2);

  /**
   * Method that closes the user interface (app). It closes the scanner instance and ends the
   * class's instance, meaning the interactive interface cannot be used anymore.
   */
  public void exit();

}
