//replace with a file header comment following the Style Guide
import java.lang.Math;
import java.util.Scanner;

//replace with a class header comment following the Style Guide
public class Rectangles {
   
    public static boolean firstRectangleSmallest(int r1UpperLeftX,int r1UpperLeftY,int r1BottomRightX,int
                                                r1BottomRightY,int r2UpperLeftX,int r2UpperLeftY,int r2BottomRightX,int r2BottomRightY){
        int areaR1;
        int areaR2;

        int heightR1 =  Math.abs(r1UpperLeftY) - Math.abs(r1BottomRightY);
        int widthR1 = Math.abs(r1UpperLeftX) + Math.abs(r1BottomRightX);

        int heightR2 =  Math.abs(r2UpperLeftY) - Math.abs(r2BottomRightY);
        int widthR2 = Math.abs(r2UpperLeftX) + Math.abs(r2BottomRightX);

        areaR1 = heightR1 * widthR1;
        areaR2 = heightR2 * widthR2;

        if (areaR1 > areaR2) {
            return true;
        }else return false;
    }

   
    /** Reads in the coordinates of two rectangles and prints out
     * whether the first is smaller than the second.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int r1UpperLeftX;
        int r1UpperLeftY;
        int r1BottomRightX;
        int r1BottomRightY;
        int r2UpperLeftX;
        int r2UpperLeftY;
        int r2BottomRightX;
        int r2BottomRightY;

        r1UpperLeftX = input.nextInt();
        r1UpperLeftY = input.nextInt();
        r1BottomRightX = input.nextInt();
        r1BottomRightY = input.nextInt();
        r2UpperLeftX = input.nextInt();
        r2UpperLeftY = input.nextInt();
        r2BottomRightX = input.nextInt();
        r2BottomRightY = input.nextInt();

        System.out.println(firstRectangleSmallest(r1UpperLeftX, r1UpperLeftY, r1BottomRightX,
                r1BottomRightY, r2UpperLeftX, r2UpperLeftY, r2BottomRightX, r2BottomRightY));
    }
}