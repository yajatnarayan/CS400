import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

public class Backend implements BackendInterface {
    @Override
    public String readDataFromFile(String file) throws FileNotFoundException {
        if (file == null) {
            throw new FileNotFoundException();
        }
        String output = "";
        File myObj = new File(file);

        Scanner myReader = new Scanner(myObj);

        while (myReader.hasNextLine()) {
            output += myReader.nextLine() + "\n";
        }
        myReader.close();
        return output;
    }
    @Override
    public ArrayList<MovieClass> getMoviesWithMinimumDuration(int minDuration) {
        ArrayList<MovieClass> result = new ArrayList<>();
        if(minDuration >= 77) {
            result.add(new MovieClass("Movie1", "Sports", 2004, "USA", 77));
        }
        return result;
    }

    @Override
    public ArrayList<MovieClass> getMoviesWithinThreshold(int minDuration, int maxDuration) {
        ArrayList<MovieClass> result = new ArrayList<>();
        if(minDuration <= 77 && maxDuration >= 77) {
            result.add(new MovieClass("Movie1", "Sports", 2004, "USA", 77));
        }
        return result;
    }
}

