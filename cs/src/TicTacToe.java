import java.util.Scanner;

/**
 * (add a summary comment)
 * @author Samuel Church
 * @author (Add your name when you contribute)
 */
public class TicTacToe {

    /**
     * Prints to the console the contents of the given tic-tac-toe grid
     * @param grid 2D char array representing current state of tic-tac-toe game
     */
    public static void printGrid(char[][] grid) {
        for(int i =0; i< grid.length; i++){
            System.out.println();
            for (int j = 0; j< grid[i].length; j++){
                System.out.print(grid[i][j]);
            }
        }
    }

    /**
     * Updates the tic-tac-toe grid given a move by a player (specified by row, column and mark).
     * @param grid current tic-tac-toe grid that will be updated
     * @param row The row the player would like to play in (in the range [0, 2])
     * @param column The column the player would like to play in (in the range [0, 2])
     * @param mark The mark the player would like to place ('X', 'O')
     */
    public static void placeMark(char[][] grid, int row, int column, char mark) {
        if((row> grid.length)&&!(column> grid[0].length)){
            System.out.println("Improper input values");
        }else if(grid[row][column] != ' '){
            System.out.println("Player has already played there");
        }else{
            grid[row][column] = mark;
        }
        printGrid(grid);
    }

    /**
     * Reads user input and stores it in a 3x3 char array. This represents
     * the current state of the tic-tac-toe grid. Expect user input to be
     * three lines with three characters on each line.
     * @param input Scanner instance used to read user input
     * @return tic-tac-toe grid as a 2D char array
     */
    public static char[][] readInGrid(Scanner input){
        char[][] array = new char[3][3];
        for(int i = 0; i< 3; i++){
            char[] arr = input.nextLine().toCharArray();
            for(int k =0; i< arr.length; i++){
                array[i][k] = arr[k];
            }

        }
        return array;
    }

    /**
     * Create and show a tic-tac-toe board using the methods you'll write.
     * Read user input to determine updates to the board.
     * @param args unused
     */
    public static void main(String[] args) {
        // DO NOT EDIT MAIN
        
        Scanner input = new Scanner(System.in);

        // Reads in the current state of the tic-tac-toe grid from the user
        char[][] gameGrid = readInGrid(input);
        
        // Reads in the next player's move
        int row = input.nextInt();
        int column = input.nextInt();
        char mark = input.next().charAt(0);

        // Update the tic-tac-toe grid given the next player's move
        placeMark(gameGrid, row, column, mark);

        // Print the updated tic-tac-toe grid
        printGrid(gameGrid);
    }
}
