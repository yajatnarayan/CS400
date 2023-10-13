import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class Frontend implements IndividualFrontendInterface{
  private Scanner scannerReference;
  private Backend backendReference;
  private boolean loop = true;


  public Frontend (Backend backEnd, Scanner scnr){
    this.scannerReference = scnr;
    this.backendReference = backEnd;
  }

    @Override
  public String StartCommandLoop(String str) {
      while (true) {
        System.out.print("Enter a command: ");
        Scanner scan = new Scanner(str);
        String command = str;

        if (command.equals("exit")) {
          ExitCommandLoop();
          break;
        }
      }
      return "Command loop terminated.";
  }

  @Override
  public boolean LoadFile(String fileToLoad) throws NullPointerException, FileNotFoundException {
    return backendReference.readDataFromFile(fileToLoad) != null;
  }

  @Override
  public String getMoviesWithMinimumDuration(int mins) {
    int i = 0;
    String output = "";
    ArrayList<MovieClass> arr = backendReference.getMoviesWithMinimumDuration(mins);
    while(arr.size() < i){
      output += arr.get(i).getTitle();
      i++;
      if(i != arr.size()){
        output += " : ";
      }
    }
    return output;
  }

  @Override
  public String getMoviesWithinThreshold(int firstThreshold,
      int secondThreshold) {
    int i = 0;
    String output = "";
    ArrayList<MovieClass> arr = backendReference.getMoviesWithinThreshold(firstThreshold, secondThreshold);
    while(arr.size() < i){
      output += arr.get(i).getTitle();
      i++;
      if(i != arr.size()){
        output += " : ";
      }
    }
    return output;
  }

  @Override
  public String toString() {
    return " ";
  }

  @Override
  public void ExitCommandLoop() {
    System.out.println("Exiting command loop.");
  }

  @Override
  public boolean insert(Comparable data) throws NullPointerException, IllegalArgumentException {
    //not yet implemented in backend
    return false;
  }

  @Override
  public boolean contains(Comparable data) {
    //not yet implemented in backend
    return false;
  }

  @Override
  public int size() {
    //not yet implemented in backend
    return 0;
  }

  @Override
  public boolean isEmpty() {
    //not yet implemented in backend
    return false;
  }

  @Override
  public void clear() {
    //not yet implemented in backend
  }

  @Override
  public Iterator iterator() {
    //not yet implemented in backend
    return null;
  }
}
