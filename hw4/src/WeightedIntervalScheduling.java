import java.util.*;

public class WeightedIntervalScheduling {

  static class Interval {
    int start, end;
    long weight;

    Interval(int start, int end, long weight) {
      this.start = start;
      this.end = end;
      this.weight = weight;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int instances = sc.nextInt();

    for (int inst = 0; inst < instances; inst++) {
      int n = sc.nextInt();
      Interval[] intervals = new Interval[n];

      for (int i = 0; i < n; i++) {
        int start = sc.nextInt();
        int end = sc.nextInt();
        long weight = sc.nextLong();
        intervals[i] = new Interval(start, end, weight);
      }

      System.out.println(maxWeight(intervals));
    }

    sc.close();
  }

  private static long maxWeight(Interval[] intervals) {
    Arrays.sort(intervals, Comparator.comparingInt(a -> a.end));

    long[] dp = new long[intervals.length];
    dp[0] = intervals[0].weight;

    for (int i = 1; i < intervals.length; i++) {
      long includeWeight = intervals[i].weight;
      int l = binarySearch(intervals, i);

      if (l != -1) {
        includeWeight += dp[l];
      }

      dp[i] = Math.max(includeWeight, dp[i - 1]);
    }

    return dp[intervals.length - 1];
  }

  private static int binarySearch(Interval[] intervals, int index) {
    int low = 0, high = index - 1;
    while (low <= high) {
      int mid = (low + high) / 2;
      if (intervals[mid].end <= intervals[index].start) {
        if (mid + 1 <= high && intervals[mid + 1].end <= intervals[index].start) {
          low = mid + 1;
        } else {
          return mid;
        }
      } else {
        high = mid - 1;
      }
    }
    return -1;
  }
}
