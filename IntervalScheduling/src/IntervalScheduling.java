import java.util.*;

class Interval {
  int start;
  int end;

  public Interval(int start, int end) {
    this.start = start;
    this.end = end;
  }
}

public class IntervalScheduling {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Read the number of instances
    int numInstances = scanner.nextInt();

    // Process each instance
    for (int instance = 0; instance < numInstances; instance++) {
      // Read the number of jobs
      int numJobs = scanner.nextInt();

      // Create a list to store the intervals
      List<Interval> intervals = new ArrayList<>();

      // Read each job's start and end times
      for (int job = 0; job < numJobs; job++) {
        int start = scanner.nextInt();
        int end = scanner.nextInt();
        intervals.add(new Interval(start, end));
      }

      // Sort intervals by end time
      intervals.sort((a, b) -> Integer.compare(a.end, b.end));

      // Select intervals using the greedy approach
      int count = 0;
      int lastEndTime = -1;

      for (Interval interval : intervals) {
        if (interval.start >= lastEndTime) {
          count++;
          lastEndTime = interval.end;
        }
      }

      // Output the number of non-overlapping intervals
      System.out.println(count);
    }

    scanner.close();
  }
}
