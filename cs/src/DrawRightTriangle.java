import java.util.Scanner;

public class DrawRightTriangle {
    public static void main(String[] args) {
        String c = "";
        int k = 0;

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a character: ");
        if (scan.hasNext()){
            c = scan.next();
        }

        System.out.print("Enter triangle height (1-10): ");
        boolean works = true;

        while (scan.hasNextInt() && works){
            k = scan.nextInt();
            if(k > 10 || k < 1) {
                System.out.println("Please enter height between 1 and 10.");
            }else{
                works = false;
            }
        }

        int w = k;
        System.out.println();

        for (int i = 0; i< k; i++){
            for (int j = w; j> 0; j--){
                System.out.print(c + " ");
            }
            w--;
            System.out.println();
        }
    }
}