///////////////////////// TOP OF FILE COMMENT BLOCK ////////////////////////////
//
//Title:           Sudoku
// Course:          CS 200 , Fall , 2022
// Author:          Yajat Narayan
// Email:           yjnarayan@wisc.edu
// Lecturer's Name: Jim Williams
//
///////////////////////////////// CITATIONS ////////////////////////////////////

//Received help from: No help given or received

/////////////////////////////// 80 COLUMNS WIDE ////////////////////////////////

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 
 */
public class Sudoku {

	/**
	 * Build a String containing character c of length len. For example, 
	 * constructLine(3, '@') should return "@@@\n". 
	 * constructLine(4, '+') should return "++++\n". 
	 * 
	 * @param len The number of characters in the String
	 * @param c The character that makes up the String
	 * @return A string consisting of character c with length len, followed by a newline
	 */
	public static String constructLine(int len, char c) {
		String ans = "";
		for(int i = 0; i<len; i++) {
			ans+=c;
		}

		ans+= "\n";

		return ans;

	}
	
	/**
	 * Convert the Sudoku board into a String following the pattern below.
	 * You can assume board is always a 9*9 2d array.
	   -------------------------
	   | 9 1 _ | _ _ _ | 4 2 7 |
	   | _ _ _ | _ _ 3 | 9 1 5 |
	   | 2 5 4 | 7 _ _ | 6 8 _ |
	   -------------------------
	   | 4 7 _ | _ 8 6 | _ 3 2 |
	   | _ 6 _ | 4 _ _ | _ _ 8 |
	   | 5 _ _ | _ 1 2 | _ 6 _ |
	   -------------------------
	   | 3 4 _ | 6 2 _ | _ _ 1 |
	   | _ _ _ | 3 _ _ | _ _ _ |
	   | _ 2 6 | _ _ 8 | _ _ 9 |
	   -------------------------
	   
	 * Some key observations from the pattern:
	 *     1. In each row, there's a '|' after every 3 numbers
	 *     2. There is a line of '-' after every 3 lines (use constructLine to do this)
	 *     3. The length of each row is 25 (not including '\n')
	   
	 * In the 2d array:
	 * for a number from 1 to 9, meaning it's a valid number, you should put the number itself;
	 * if a number equals to Config.EMPTY, meaning this position is currently empty, you should 
	 * put a '_' instead.
	 * 
	 * Note: Don't duplicate code. Be sure to use constructLine method.
	 * Note: Don't simply copy the example given above. You need to generate your output
	 *       according to the content in the input board.
	 * 
	 * @param board A 2d array representing the Sudoku board
	 * @return A String containing the display of the Sudoku board,
	 *         or empty string if board is null
	 */
	public static String constructBoardString(int[][] board) {

		if (board == null) {
			return "";
		}

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < 9; i++) {
			if (i % 3 == 0) {
				sb.append("-------------------------\n");
			}

			for (int j = 0; j < 9; j++) {
				if (j % 3 == 0) {
					sb.append("| ");
				}

				sb.append(board[i][j] == Config.EMPTY ? "_ " : board[i][j] + " ");
			}
			sb.append("|\n");
		}
		sb.append("-------------------------\n");

		return sb.toString();
	}
	
	/**
	 * Given an original Sudoku board, find the positions for pre-existing numbers
	 * For each element in the returned array:
	 * mark a true if the corresponding position in the board has a valid number (1~9);
	 * mark a false if the corresponding position in the board is empty (Config.EMPTY).
	 * 
	 * A simplified example:
	 * 	Given {{Config.EMPTY, 1},
	 * 	       {3, Config.EMPTY}}
	 * 	Return {{false, true},
	 * 	        {true, false}}
	 * 
	 * @param board The original board at the beginning of the game
	 * @return A 2d boolean array parallel to board, representing whether there's
	 *         a pre-existing number for each position; or null if board is null
	 */
	public static boolean[][] findOriginalPosition(int[][] board) {
		if (board == null) {
			return null;
		}
		boolean[][] ans = new boolean[board.length][board[0].length];
		for(int i = 0; i < board.length; i++){
			for(int j = 0; j < board[0].length; j++){
				if(board[i][j] == Config.EMPTY){
					ans[i][j] = false;
				}else{
					ans[i][j] = true;
				}
			}
		}
		return ans;
	}
	
	/**
	 * Check whether the Sudoku board is fully filled with valid numbers.
	 * 
	 * Note: In this method, you only need to check whether the board is filled
	 * without empty positions (Config.EMPTY). You don't need to worry about if there's any
	 * conflict in the board.
	 * 
	 * @param board The current board that needs to be checked
	 * @return true if fully filled; false otherwise, and when board is null.
	 */
	public static boolean checkFullForBoard(int[][] board) {
		if (board == null) {
			return false;
		}
		for(int i = 0; i < board.length; i++){
			for(int j = 0; j < board[0].length; j++){
				if(board[i][j] == Config.EMPTY){
					return false;
				}
			}
		}
		return true;
	}
	
	/**
	 * Check if some number (1~9) appears more than once in the array.
	 * 
	 * A possible algorithm:
	 *     1. Create a boolean array of nine elements, each element corresponding to one number.
	 *     2. Loop through the input array arr, if it is an empty position (Config.EMPTY), 
	 *     	  do not do anything. If it is a valid number(1-9), find the corresponding position 
	 *        of the number in the boolean array.
	 *     3. If the position of the number is false, mark it as true.
	 *        For example, let appearance be our boolean array. 
	 *        If the number is 1, check appearance[0]. If appearance[0] is false, mark it as true.
	 *        If the number is 5, check appearance[4]. If appearance[4] is false, mark it as true.
	 *        If the number is 9, check appearance[8]. If appearance[8] is false, mark it as true.
	 *     4. If the position of a number is already true, return false (duplicate number found).
	 *     5. If no duplicate was found after looping through the input array arr, return true. 
	 * 
	 * @param arr A 1d array that needs to be checked
	 * @return true if no conflict; false otherwise, and when arr is null.
	 */
	public static boolean checkConflictForArray(int[] arr) {
		if (arr == null) {
			return false;
		}
		boolean[] appearance = new boolean[9];
		for (int num : arr) {
			if (num != Config.EMPTY) {
				int index = num - 1;
				if (appearance[index]) {
					return false;
				} else {
					appearance[index] = true;
				}
			}
		}

		return true;
	}
	
	/**
	 * Check whether there's no conflict in the board (in each row, column and square)
	 * 
	 * Note: Don't duplicate code. Be sure to use checkConflictForArray method.
	 *     For each row, column and square, first create a tempArr of size 9.
	 *     Then call checkConflictForArray method, using tempArr as the argument. 
	 *     
	 * Checking square is a little tricky, below is a possible algorithm:
	 *     for (each square s from all the 9 squares in the board) {
	 *         create a tempArr of size 9
	 *         for (each position [r, c] from all the 9 positions in square s) {
	 *             copy s[r][c] into a corresponding position in tempArr
	 *             // you need to figure out a 1-to-1 map between the index in tempArr
	 *             // and the index in square s
	 *         }
	 *         call checkConflictForArray with tempArr
	 *     }
	 * 
	 * @param board The current board that needs to be checked
	 * @return true if no conflict; false otherwise, and when board is null
	 */
	public static boolean checkConflictForBoard(int[][] board) {
		if (board == null) {
			return false;
		}
		for (int i = 0; i < 9; i++) {
			if (!checkConflictForArray(board[i])) {
				return false;
			}
		}

		for (int j = 0; j < 9; j++) {
			int[] column = new int[9];
			for (int i = 0; i < 9; i++) {
				column[i] = board[i][j];
			}

			if (!checkConflictForArray(column)) {
				return false;
			}
		}

		for (int r = 0; r < 9; r += 3) {
			for (int c = 0; c < 9; c += 3) {
				int[] square = new int[9];
				for (int i = 0; i < 3; i++) {
					for (int j = 0; j < 3; j++) {
						square[i * 3 + j] = board[r + i][c + j];
					}
				}

				if (!checkConflictForArray(square)) {
					return false;
				}
			}
		}

		return true;
	}
	
	/**
	 * First check whether it's a valid move to put the given number at the given position,
	 * and then put the given number into the board if and only if it's a valid move.
	 * 
	 * @param row The row you want to fill number
	 * @param col The column you want to fill number
	 * @param val The number you want to fill in
	 * @param board The current Sudoku board
	 * @param original The boolean array parallel to board, representing whether
	 *        there's a pre-existing number for each position
	 * @return 0 if either board or original is null
	 *         -1 if the row is out of valid range (0~8)
	 *         -2 if the column is out of valid range (0~8)
	 *         -3 if val is out of valid range (1~9 and Config.EMPTY)
	 *         -4 if the number at the current position (row, col) is pre-existing
	 *         -5 if there's a conflict in the board after filling in val at (row, col)
	 *            Note: remember to call checkConflictForBoard for this
	 *            Note: remember to recover the original value at (row, col) if there's a 
	 *            		conflict after filling. 
	 *         1 if there's a success filling in the number. If and only if in
	 *         this case, should you actually place the number into the board.
	 *         
	 *         Note: You need to check the conditions exactly in the above order.
	 */
	public static int fillNumber(int row, int col, int val, int[][] board, boolean[][] original) {
		if (board == null || original == null) {
			return 0;
		}

		int[][] temp = new int [9][9];
		for(int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[0].length; j++) {
				temp[i][j] = board[i][j];
			}
		}
		// Check row and column bounds
		if (row < 0 || row > 8){
			return -1;
		}

		if (col < 0 || col > 8){
			return -2;
		}

		// Check value bounds and whether it is already filled
		if(!(val == Config.EMPTY || (val >= 1 && val <=9))){
			return -3;
		}

		if(original[row][col] == true){
			return -4;
		}
		// Place the number on the board
		board[row][col] = val;

		// Check for conflicts
		if (!checkConflictForBoard(board)) {
			// There is a conflict, so restore the original value and return -5
			for(int i = 0; i < board.length; i++){
				for(int j = 0; j< board[0].length; j++){
					board[i][j] = temp[i][j];
				}
			}
			return -5;
		}else{
			return 1;
		}

	}
	
	/**
	 * Read the original Sudoku board from a file.
	 * Refer to Chapter 11 in zyBook about how to read files.
	 * 
	 * You can assume the file content is always in the following format:
	 * 	1. There are 9 lines in the file.
	 * 	2. Each line has 9 numbers separated by a space.
	 * 
	 * @param fileName The file containing a Sudoku board
	 * @return A 2d array representing the Sudoku board read from the file
	 * @throws FileNotFoundException
	 */
	public static int[][] readBoardFromFile(String fileName) throws FileNotFoundException {
		Scanner scanner = new Scanner(new File(fileName));

		// Create a 2D array for the Sudoku board
		int[][] board = new int[9][9];

		// Read each line from the file
		for (int i = 0; i < 9; i++) {
			String[] line = scanner.nextLine().split(" ");

			// Parse the numbers on the line and place them in the board
			for (int j = 0; j < 9; j++) {
				board[i][j] = Integer.parseInt(line[j]);
			}
		}

		// Close the scanner and return the Sudoku board
		scanner.close();
		return board;
	}
	
	/**
	 * Write the current Sudoku board to a file with the following format:
	 * 	1. Write each row of the board into a separate line
	 * 	2. Numbers in each line are separated by a space
	 * 
	 * Refer to Chapter 11 in zyBook about how to write files.
	 * 
	 * Note: You can assume board won't be null for this method
	 * 
	 * @param board The current Sudoku board
	 * @param fileName The file that needs to be written
	 * @throws FileNotFoundException
	 */
	public static void saveBoardToFile(int[][] board, String fileName) throws FileNotFoundException {
		PrintWriter writer = new PrintWriter(fileName);

		// Write each row of the board to a separate line
		for (int i = 0; i < 9; i++) {
			// Write each number on the line, separated by a space
			for (int j = 0; j < 9; j++) {
				writer.print(board[i][j] + " ");
			}

			// Move to the next line after writing the row
			writer.println();
		}

		// Close the writer
		writer.close();
	}
	
	/**
	 * This is the main program loops, prompts for user input and prints to the
	 * console.
	 * 
	 * Algorithm
	 * 1. Initialize and welcome, print "Welcome to Sudoku!\n"
	 * 2. Prompt for input of a filename from where to load the original board:
	 *    "Please enter a file name to load Sudoku board (default is sudoku_board.txt): "
	 *    	- If user enters nothing, use the default file: sudoku_board.txt
	 * 2. Load the original Sudoku board from file
	 *    	- If file doesn't exist, quit with message "Cannot read from file <filename>\n"
	 *    	  with <filename> replaced by the filename
	 * 3. Create a 2d boolean array, parallel to the board, to mark the original
	 *    positions with pre-existing numbers
	 *    Note: Don't duplicate code. Be sure to use findOriginalPosition method.
	 * 4. Game loop
	 * 		a) Construct a string representation of the board and print it out. 
	 * 		   Note: Don't duplicate code. Be sure to use constructBoardString method.
	 * 		b) Prompt for input in the format of (row column value):
	 *           "Choose a position and fill a number (row column value): "
	 *         Note: For this step, you can assume the user will type in three numbers 
	 *               and won't give you unexpected input
	 * 		c) If row is invalid, print "Row out of range (0~8)!\n"
	 * 		d) If column is invalid, print "Column out of range (0~8)!\n"
	 * 		e) If value is invalid, print "Value out of range (0~9)!\n"
	 * 		f) If it's a position with pre-existing number, print "The number at
	 * 		   this position is given to you. You cannot change!\n"
	 * 		g) If there's some conflict, print "The input caused a conflict in
	 * 		   row, column, or square! Try again!\n"
	 * 		h) If the input number is filled into the board successfully, check
	 * 		   whether the board is fully filled and finish the game if it is.
	 * 		Note: Don't duplicate code. Be sure to use fillNumber method.
	 * 5. If the game is finished with a success,
	 * 		a) print "Congratulations! You have won!\n"
	 * 		b) prompt for input ("Do you want to save your solution? (y/n): ")
	 * 		c) if y, save the finished board to file (solution.txt); if n, do nothing;
	 * 		   if neither, print "Unknown command. Defaulting to y...\n" and save to file
	 *      d) if file doesn't exist, quit with message "Cannot write to file <filename>\n"
	 *         with <filename> replaced by the filename
	 * 6. Print ending information ("Thanks for playing Sudoku!\n")
	 * 
	 * Note: use System.out.print for all the printing operations. Notice that some messages 
	 * have "\n" at the end, some do not. 
	 * 
	 * @param args unused
	 */
	public static void main(String[] args) {
		
	}
}
