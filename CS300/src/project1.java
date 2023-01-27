import java.util.Arrays;

public class project1 {
    public static void mystery(int index, int[] values, int size) {
        if (size >= values.length) return;

        // what does this loop do?
        int i = size;
        while (i > index) {
            values[i] = values[i-1];
            i--;
        }
    }
    public static void main(String[] args){
        int[] input = new int[] {1, 2, 3, 4, 5, 0, 0, 0};

        mystery(2, input, 5);

        System.out.println(Arrays.toString(input));
    }

}
