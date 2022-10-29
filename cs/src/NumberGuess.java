import java.util.Scanner;
import java.util.Random;

public class NumberGuess{
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scan = new Scanner(System.in);

        boolean win = false;
        int trial = 0;
        int guess = 3;

        int ans = (rand.nextInt(50) + 1) * 2;
        while (guess % 2 != 0) {
            System.out.print("Please guess an even number between 1 and 100: ");
            guess = scan.nextInt();
            trial++;
        }

        if (guess == ans) {
            win = true;
        }

        boolean a = true;
        int min = 1;
        int max = 100;


        while (!win) {

            if (guess > ans) {
                a = true;
                max = guess;
                System.out.print("Please guess an even number between " + min + " and " + max + ": ");
                while (a) {
                    guess = scan.nextInt();
                    trial++;
                    if (guess % 2 != 0) {
                        a = false;
                    }
                }

            } else {
                a = true;
                System.out.print("Please guess an even number between " + min + " and " + max + ": ");
                while (a) {
                    guess = scan.nextInt();
                    trial++;
                    if (guess % 2 != 0) {
                        a = false;
                    }
                }
                if (guess == ans) {
                    win = true;
                }
            }


        }
    }
}