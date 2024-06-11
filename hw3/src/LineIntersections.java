import java.util.*;

public class LineIntersections {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Number of instances
        int k = scanner.nextInt();

        // Process each instance
        for (int instance = 0; instance < k; instance++) {
            int n = scanner.nextInt();
            int[] p = new int[n];
            int[] q = new int[n];

            // Read the points on y = 0
            for (int i = 0; i < n; i++) {
                p[i] = scanner.nextInt();
            }

            // Read the points on y = 1
            for (int i = 0; i < n; i++) {
                q[i] = scanner.nextInt();
            }

            // Find the intersections
            long intersections = countIntersections(p, q);
            System.out.println(intersections);
        }

        scanner.close();
    }

    private static long countIntersections(int[] p, int[] q) {
        int n = p.length;

        // Create an array of pairs
        Pair[] pairs = new Pair[n];
        for (int i = 0; i < n; i++) {
            pairs[i] = new Pair(p[i], q[i]);
        }

        // Sort pairs based on the x-coordinate of p
        Arrays.sort(pairs, Comparator.comparingInt(pair -> pair.p));

        // Extract the q coordinates in the sorted order of p
        int[] sortedQ = new int[n];
        for (int i = 0; i < n; i++) {
            sortedQ[i] = pairs[i].q;
        }

        // Count inversions in sortedQ
        int[] tempArray = new int[n];
        return mergeSortAndCount(sortedQ, tempArray, 0, n - 1);
    }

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

    static class Pair {
        int p, q;
        Pair(int p, int q) {
            this.p = p;
            this.q = q;
        }
    }
}
