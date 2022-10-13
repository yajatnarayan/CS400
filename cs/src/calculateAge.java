import java.util.Scanner;

public class calculateAge {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.println("Please input your date of birth, including month and year (month, day, year form): ");
    int month = scan.nextInt();
    int day = scan.nextInt();
    int year = scan.nextInt();

    int age = 2022 - year;

    if (month > 10) {
        age--;
    }
    if (month == 10 && day > 13) {
        age--;
    }

    }
}