///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
// Title:           WaffleGame
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//Received help from: Phoenix Pham
//                    Chase Pritzlaff

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * A data type for keeping track of the different states of a letter in the waffle. CORRECT means
 * the letter in the position in the puzzle is the same letter in the position in the solution.
 * WRONG_POSITION means the letter in the position in the puzzle is in the solution but in a
 * different position. NOT_IN_WORD means the letter in the position in the puzzle is not in the word
 * in the solution. BLANK means a space character in the puzzle and solution which are at 4
 * positions in the waffle grid.
 */
enum Hint {CORRECT, WRONG_POSITION, NOT_IN_WORD, BLANK};

/**
 * This class contains the code for a game similar to https://wafflegame.net/
 *
 * @author Jim Williams
 * @author Yajat Narayan
 */
public class WaffleGame {

    /**
     * Loads a file and uses it as a source of puzzles and solutions to fill
     * two arrays which will be used throughout the game.
     *
     * @param fileName string which reflects the name of a file.
     * @param puzzleNumber   number of the puzzle to use as specified by user.
     * @param puzzle    an empty two-dimensional array that will be loaded with the user specified puzzle.
     * @param solution    an empty two-dimensional array that will be loaded with the solution for the user specified puzzle.
     * @return returns a string which is null, or reflects an error that occurred while executing the method.
     */
    public static String loadPuzzle(String fileName, int puzzleNumber, char[][] puzzle, char[][] solution) throws FileNotFoundException {
        File file = new File(fileName);

        try {
            Scanner scan = new Scanner(file);
            boolean numFound = true;
            if(fileName == null || puzzleNumber <= 0 || puzzle == null || solution == null){
                return "Invalid parameter in loadPuzzle";
            }else {
                while(scan.hasNext() && numFound){
                    if(scan.hasNextInt()){
                        if(scan.nextInt() == puzzleNumber){
                            numFound = false;
                            scan.nextLine();
                            for(int i = 0; i< 5;i++){
                                String a = scan.nextLine();
                                for(int j = 0; j< 5; j++){
                                    try{
                                        puzzle[i][j] = a.toCharArray()[j];
                                    }catch (ArrayIndexOutOfBoundsException e){
                                        return "Invalid puzzle: " + puzzleNumber;
                                    }
                                }
                            }
                            for(int i = 0; i< 5;i++){
                                String a = scan.nextLine();
                                for(int j = 0; j< 5; j++){
                                    try{
                                        solution[i][j] = a.toCharArray()[j];
                                    }catch (ArrayIndexOutOfBoundsException e){
                                        return "Invalid puzzle: " + puzzleNumber;
                                    }
                                }
                            }
                        }
                    }else{
                        scan.nextLine();
                    }
                }
                if(numFound){
                    return "Puzzle not found: " + puzzleNumber;
                }
                for(int i = 0; i< 5;i++){
                    for(int j = 0; j< 5; j++){
                        if(puzzle[i][j] == 0 || solution[i][j] == 0){
                            return "Invalid puzzle: " + puzzleNumber;
                        }
                    }
                }
            }
        }catch(FileNotFoundException e){
            return "Unable to open file: " + fileName;
        }

        return null;

    }


    /**
     * Prints the current state of the puzzle using a key to
     * help the user make moves.
     *
     * @param puzzle a two-dimensional array which holds the current state of the puzzle.
     * @param hints a two-dimensional array which holds the "hints" for the puzzle based on the
     *              current puzzle.
     */
    public static void printPuzzle(char[][] puzzle, Hint[][] hints) {
        String l = null;
        int rowNumber = 0;
        String columnNumber = "    0  1  2  3  4 ";
        System.out.println(columnNumber);

        for(int i =0; i < 5; i++){
            System.out.print(" " + rowNumber + " ");

            for(int j = 0; j<5; j++){
                if(hints == null){
                    l = String.valueOf(puzzle[i][j]);
                    System.out.print(" " + l + " ");
                }else{
                    switch (hints[i][j]){
                        case WRONG_POSITION:
                            l = String.valueOf(puzzle[i][j]);
                            System.out.print("(" + l.toLowerCase() + ")");
                            break;
                        case NOT_IN_WORD:
                            l = String.valueOf(puzzle[i][j]);
                            System.out.print(" " + l.toLowerCase() + " ");
                            break;
                        default:
                            l = String.valueOf(puzzle[i][j]);
                            System.out.print(" " + l + " ");
                            break;
                    }
                }
            }
            rowNumber++;
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Compares the users puzzle and the answer to the puzzle and returns a
     * boolean value which reflects whether of not the waffle is completed.
     *
     * @param puzzle a two-dimensional array which holds the current state of the puzzle.
     * @param solution a two-dimensional array which holds the solution for the puzzle.
     * @return returns a boolean value true if the puzzle is completed, and false if it's not.
     */
    public static boolean waffleCompleted(char[][] puzzle, char[][] solution) {
        boolean win = true;

        for(int i = 0; i < puzzle.length; i++){
            for(int j = 0; j < puzzle[i].length; j++){
                if(puzzle[i][j] != solution[i][j]){
                    win = false;
                }
            }
        }
        return win;
    }
    
    /**
     * This looks through the puzzle and solution and initializes the hints. The hints indicate
     * whether each letter is in the correct location, wrong position in word or not in the word.
     * The blanks are also identified in hints.
     *
     * @param puzzle   The current state of the puzzle.
     * @param solution The solution to the puzzle.
     * @param hints    The hints are set based on the current state of the puzzle.
     */
    public static void identifyHints(char[][] puzzle, char[][] solution, Hint[][] hints) {

        //initialize hints from solution for blanks, and letters in the correct location. Also,
        //assume every other letter is not in the word, which will be modified for those
        //letters not in position below.
        for (int row = 0; row < puzzle.length; row++) {
            for (int col = 0; col < puzzle[row].length; col++) {
                if (solution[row][col] == ' ') {
                    hints[row][col] = Hint.BLANK;
                } else if (puzzle[row][col] == solution[row][col]) {
                    hints[row][col] = Hint.CORRECT;
                } else {
                    hints[row][col] = Hint.NOT_IN_WORD;
                }
            }
        }

        //for horizontal words that don't have correct letters, see if the letters should be
        // marked as wrong position rather than not in word.
        for (int row = 0; row < puzzle.length; row += 2) {

            ArrayList<Character> unmatchedLettersInSolution = new ArrayList<>();
            for (int col = 0; col < solution[row].length; col++) {
                if (hints[row][col] != Hint.CORRECT) {
                    unmatchedLettersInSolution.add(solution[row][col]);
                }
            }
            for (int col = 0; col < puzzle[row].length; col++) {
                if (hints[row][col] != Hint.CORRECT) {
                    char unmatchedLetter = puzzle[row][col];
                    int indexOfLetter = unmatchedLettersInSolution.indexOf(unmatchedLetter);
                    if (indexOfLetter >= 0) {
                        hints[row][col] = Hint.WRONG_POSITION;
                        unmatchedLettersInSolution.remove(indexOfLetter);
                    }
                }
            }
        }

        //for vertical words that don't have correct letters, see if the letters should be
        // marked as wrong position rather than not in word.
        for (int col = 0; col < puzzle[0].length; col += 2) {

            ArrayList<Character> unmatchedLettersInSolution = new ArrayList<>();
            for (int row = 0; row < solution.length; row++) {
                if (hints[row][col] != Hint.CORRECT) {
                    unmatchedLettersInSolution.add(solution[row][col]);
                }
            }
            for (int row = 0; row < puzzle.length; row++) {
                if (hints[row][col] != Hint.CORRECT) {
                    char unmatchedLetter = puzzle[row][col];
                    int indexOfLetter = unmatchedLettersInSolution.indexOf(unmatchedLetter);
                    if (indexOfLetter >= 0) {
                        hints[row][col] = Hint.WRONG_POSITION;
                        unmatchedLettersInSolution.remove(indexOfLetter);
                    }
                }
            }
        }
    }

    /**
     * Swaps the letters in the specified positions in the puzzle.
     *
     * @param puzzle The current state of the puzzle that will be updated with the swap.
     * @param row1   The row of the first letter to be swapped, starts with index 0.
     * @param col1   The column of the first letter to be swapped.
     * @param row2   The row of the second letter to be swapped.
     * @param col2   The column of the second letter to be swapped.
     * @return true when the swap is successful, false otherwise.
     */
    public static boolean swap(char[][] puzzle, int row1, int col1, int row2, int col2) {
        try {
            //swap the letters
            char temp = puzzle[row1][col1];
            puzzle[row1][col1] = puzzle[row2][col2];
            puzzle[row2][col2] = temp;
            return true;
        } catch (Exception e) {  //catches all the various exceptions
            return false;
        }
    }

    /**
     * This method contains the text interface for the waffle game.
     *
     * @param args unused
     */
    public static void main(String[] args) throws FileNotFoundException {
        String puzzleFilename = "waffles.txt";
        if (args.length > 0) {
            puzzleFilename = args[0];
        }

        Scanner input = new Scanner(System.in);
        final int WAFFLE_SIZE = 5;
        char[][] solution = new char[WAFFLE_SIZE][WAFFLE_SIZE];
        char[][] puzzle = new char[WAFFLE_SIZE][WAFFLE_SIZE];
        Hint[][] hints = new Hint[WAFFLE_SIZE][WAFFLE_SIZE];
        int puzzleNumber = 0;

        System.out.println("Welcome to Waffle!");
        System.out.print("Pick a puzzle number from 1 to 10:");
        if (input.hasNextInt()) {
            puzzleNumber = input.nextInt();
        } else {
            System.out.println("Invalid puzzle number: " + input.nextLine());
            return;
        }
        String loadResult = loadPuzzle(puzzleFilename, puzzleNumber, puzzle, solution);
        if (loadResult != null) {
            System.out.println(loadResult);
            return;
        }
        identifyHints(puzzle, solution, hints);

        int swapsRemaining = 15;
        boolean waffleCompleted = false;
        do {
            printPuzzle(puzzle, hints);
            System.out.println(swapsRemaining + " swaps remaining");
            System.out.print("Enter the row and column for each letter to swap.\n" +
                    "1 2 2 3 means swap row 1 column 2 with row 2 column 3:");
            boolean haveGoodInput = false;
            try {
                int row1 = input.nextInt();
                int col1 = input.nextInt();
                int row2 = input.nextInt();
                int col2 = input.nextInt();
                if (swap(puzzle, row1, col1, row2, col2)) {
                    haveGoodInput = true;
                    identifyHints(puzzle, solution, hints);
                    swapsRemaining--;
                    waffleCompleted = waffleCompleted(puzzle, solution);
                } else {
                    input.nextLine(); //clear the rest of the line.
                    System.out.println("Invalid input, please try again.");
                }
            } catch (InputMismatchException e) {
                input.nextLine(); //clear the rest of the line.
                System.out.println("Invalid input, please try again.");
            } catch (NoSuchElementException e) {
                input.nextLine(); //clear the rest of the line.
                System.out.println("Invalid input, please try again.");
            }
        } while (swapsRemaining > 0 && !waffleCompleted);

        if (waffleCompleted) {
            System.out.println("Congratulations! You solved the waffle with " + swapsRemaining
                    + " swaps remaining.");
            printPuzzle(solution, null);
        } else {
            System.out.println("Solution:");
            printPuzzle(solution, null);
        }
    }
}
