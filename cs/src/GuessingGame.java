import java.util.Scanner;
import java.util.Random;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        Random rand = new Random();
        int number;
        number = rand.nextInt(6);

        boolean win = false;
        int guess = 0;
        int curr = 0;
        boolean guesses = true;

        while (!win) {
            if (guess < 2) {
                if (guess == 0) {
                    System.out.println("Guess a number between 1 and 5");
                }
                curr = scnr.nextInt();
                guess++;
                if (curr > number && guesses) {
                    System.out.println("That's too high\n" + "Guess again!");
                    guesses = false;
                } else if (curr < number && guesses) {
                    System.out.println("That's too low\n" + "Guess again!");
                    guesses = false;
                } else if (curr == number){
                    System.out.println("You win!");
                }
            } else {
                System.out.println("You lose! It was " + number);
                win = true;
            }
        }
    }
}
