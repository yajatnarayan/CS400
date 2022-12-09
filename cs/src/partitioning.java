import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Scanner;

public class partitioning {

    public static String loadPuzzle(String F, int N, char[][] Z, char[][] T) throws FileNotFoundException {
        File file = new File(F);

        try {
            Scanner scan = new Scanner(file);
            boolean numFound = true;
            if(F == null || N <= 0 || Z == null || T == null){
                return "Invalid parameter in loadPuzzle";
            }else {
                while(scan.hasNext() && numFound){
                    if(scan.hasNextInt()){
                        if(scan.nextInt() == N){
                            numFound = false;
                            scan.nextLine();
                            for(int i = 0; i< 5;i++){
                                String a = scan.nextLine();
                                for(int j = 0; j< 5; j++){
                                    try{
                                        Z[i][j] = a.toCharArray()[j];
                                    }catch (ArrayIndexOutOfBoundsException e){
                                        return "Invalid puzzle: " + N;
                                    }
                                }
                            }
                            for(int i = 0; i< 5;i++){
                                String a = scan.nextLine();
                                for(int j = 0; j< 5; j++){
                                    T[i][j] = a.toCharArray()[j];
                                }
                            }
                        }
                    }else{
                        scan.nextLine();
                    }
                }
                if(numFound){
                    return "Puzzle not found: " + N;
                }
                for(int i = 0; i< 5;i++){
                    for(int j = 0; j< 5; j++){
                        if(Z[i][j] == 0 || T[i][j] == 0){
                            return "Invalid puzzle: " + N;
                        }
                    }
                }
            }
        }catch(FileNotFoundException e){
            return "Unable to open file: " + F;
        }

        return null;

    }

    public static void main(String[] args) throws FileNotFoundException {
        char[][] initial = new char[5][5];
        char[][] ans = new char[5][5];

        System.out.println(loadPuzzle("waffles.txt", 1, initial, ans));

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(initial[i][j]);
            }
            System.out.println();
        }
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(ans[i][j]);
            }
            System.out.println();
        }
/*
        File f = new File("src/test.txt");
        try {
            f.createNewFile();
            System.out.println(f.getPath());
            System.out.println(f.getAbsolutePath());
            System.out.println(f.getCanonicalPath());
        } catch (Exception e) {
            e.printStackTrace();
        }

*/

    }
}
