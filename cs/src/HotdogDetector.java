import java.util.Scanner;

public class HotdogDetector {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a food: ");
        String food = scan.nextLine();

        if(food.trim().equals("hotdog")){
            System.out.println("hotdog");
        }else{
            System.out.println("not hotdog");
        }
    }
}
