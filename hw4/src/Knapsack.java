import java.util.Scanner;

public class Knapsack {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int instances = sc.nextInt();

    for (int i = 0; i < instances; i++) {
      int numItems = sc.nextInt();
      int capacity = sc.nextInt();
      int[] weights = new int[numItems];
      int[] values = new int[numItems];

      for (int j = 0; j < numItems; j++) {
        weights[j] = sc.nextInt();
        values[j] = sc.nextInt();
      }

      System.out.println(knapsack(numItems, capacity, weights, values));
    }
    sc.close();
  }

  public static int knapsack(int numItems, int capacity, int[] weights, int[] values) {
    int[][] dp = new int[numItems + 1][capacity + 1];

    // Fill the DP table
    for (int i = 1; i <= numItems; i++) {
      for (int w = 1; w <= capacity; w++) {
        if (weights[i - 1] <= w) {
          dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
        } else {
          dp[i][w] = dp[i - 1][w];
        }
      }
    }

    return dp[numItems][capacity];
  }
}
