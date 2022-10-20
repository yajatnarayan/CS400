import java.util.Scanner;

public class DrawPyramid {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        int pyramidWidth = 0;

        int i = 0;
        int j = 0;


        boolean works = true;

        while(works) {
            System.out.print("Enter the pyramid width: ");
            pyramidWidth = scnr.nextInt();
            if(pyramidWidth%2 == 1 && pyramidWidth > 0){
                works = false;
            }
        }
        System.out.println("\n");
        for (i = 1; i<=pyramidWidth; i+=2){
            String space = "";
            String astrix = "";
            for(j = 0; j < (pyramidWidth -i)/2; j++){
                space+=" ";
            }
            for(j = 0; j< i; j++){
                astrix += "*";
            }
            System.out.println(space + astrix + space);
        }


        return;
    }
}