import java.util.Scanner;

public class InversionCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Number of instances
        int k = scanner.nextInt();

        // Process each instance
        for (int instance = 0; instance < k; instance++) {
            int n = scanner.nextInt();
            int[] array = new int[n];
            for (int i = 0; i < n; i++) {
                array[i] = scanner.nextInt();
            }

            // Count inversions
            int[] tempArray = new int[n];
            long inversions = mergeSortAndCount(array, tempArray, 0, n - 1);
            System.out.println(inversions);
        }

        scanner.close();
    }

    // Merge sort and count inversions
    private static long mergeSortAndCount(int[] arr, int[] tempArray, int left, int right) {
        long invCount = 0;
        if (left < right) {
            int mid = (left + right) / 2;

            invCount += mergeSortAndCount(arr, tempArray, left, mid);
            invCount += mergeSortAndCount(arr, tempArray, mid + 1, right);
            invCount += mergeAndCount(arr, tempArray, left, mid, right);
        }
        return invCount;
    }

    // Merge two halves and count inversions
    private static long mergeAndCount(int[] arr, int[] tempArray, int left, int mid, int right) {
        int i = left;    // Starting index for left subarray
        int j = mid + 1; // Starting index for right subarray
        int k = left;    // Starting index to be sorted
        long invCount = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                tempArray[k++] = arr[i++];
            } else {
                tempArray[k++] = arr[j++];
                invCount += (mid + 1) - i;
            }
        }

        while (i <= mid) {
            tempArray[k++] = arr[i++];
        }

        while (j <= right) {
            tempArray[k++] = arr[j++];
        }

        for (i = left; i <= right; i++) {
            arr[i] = tempArray[i];
        }

        return invCount;
    }
}
