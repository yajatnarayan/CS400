///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           UserAge
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//N/A

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////
import java.util.ArrayList;
import java.util.Arrays;

/**
 * A class that allows a user to remove long words (length > 6) from an array of strings.
 *
 * @author (your name)
 */
public class RemoveLongWords {
   
    /**
     * Removes any long words (len > 6) from an array of strings.
     * Creates and returns a new array containing only the remaining words.
     * 
     * @param words an array of words  
     * @return a new array containing only the words of length <= 6 
     */ 
    public static String[] removeLongWords(String [] words) {
        ArrayList<String> word = new ArrayList<>();

        for(int i = 0; i< words.length; i++){
            if(!(words[i].length()>6)){
                word.add(words[i]);
            }
        }
        String[] results = new String[word.size()];
        for(int i =0; i< results.length;i++){
            results[i] = word.get(i);
        }
        return results;
    }
   
    /**
     * Calls the removeLongWords method with a variety of inputs to test that
     * it is functioning correctly.
     * 
     * @param args not used
     */ 
    public static void main(String[] args) {

        String [] input = {"apples", "strawberry", "juice", "frog", "mushroom", "tree"};
        String [] result = removeLongWords(input);

        // Helper method Arrays.toString() converts int[] to a String
        System.out.println(Arrays.toString(result)); // Should print [apples, juice, frog, tree]
		
        // Add your own test cases to make sure your implementation works correctly
    }
}
