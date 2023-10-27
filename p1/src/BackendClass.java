import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.io.File;

public class BackendClass implements BackendInterface {
  public IterableMultiKeyRBT<MovieClass> movieRBT = new IterableMultiKeyRBT<>();

  @Override
  public IterableMultiKeyRBT<MovieClass> readDataFromFile(String file)
      throws FileNotFoundException {
    File myObj = new File(file);

    Scanner myReader = new Scanner(myObj);
    ArrayList<String> reader;
    boolean quote;
    String line;
    int firstChar = 0;

    if (myReader.hasNextLine()) {
      myReader.nextLine();
    }
    while (myReader.hasNextLine()) {
      reader = new ArrayList<>();
      line = myReader.nextLine();
      firstChar = 0;
      quote = false;
      for (int i = 0; i < line.length(); i++) {
        if (line.charAt(i) == ',' && !quote) {
          reader.add(line.substring(firstChar, i));
          firstChar = i + 1;
        } else if (line.charAt(i) == '\"') {
          quote = !quote;
        }
      }
      reader.add(line.substring(firstChar));
      if (reader.size() >= 6) {
        movieRBT.insertSingleKey(
            new MovieClass(reader.get(1), reader.get(3), Integer.parseInt(reader.get(2)),
                reader.get(5), Integer.parseInt(reader.get(4))));
      }
    }
    myReader.close();
    return movieRBT;
  }

  @Override
  public IterableMultiKeyRBT<MovieClass> getMoviesWithMinimumDuration(int minDuration) {
    IterableMultiKeyRBT<MovieClass> output = new IterableMultiKeyRBT<>();
    movieRBT.setIterationStartPoint(new MovieClass("", "", 0, "", minDuration));
    Iterator<MovieClass> movies = movieRBT.iterator();

    while (movies.hasNext()) {
      MovieClass movie = movies.next();
      output.insertSingleKey(movie);
    }
    return output;
  }

  @Override
  public IterableMultiKeyRBT<MovieClass> getMoviesWithinThreshold(int minDuration,
      int maxDuration) {
    IterableMultiKeyRBT<MovieClass> output = new IterableMultiKeyRBT<>();
    movieRBT.setIterationStartPoint(new MovieClass("", "", 0, "", minDuration));
    Iterator<MovieClass> movies = movieRBT.iterator();

    while (movies.hasNext()) {
      MovieClass movie = movies.next();
      if (movie.getDuration() > maxDuration) {
        return output;
      }
      output.insertSingleKey(movie);
    }
    return output;
  }

  public static void main(String[] args) {
    BackendClass backend = new BackendClass();
    Frontend frontend = new Frontend(backend, new Scanner(""));
    frontend.StartCommandLoop(new Scanner(System.in));
  }
}
