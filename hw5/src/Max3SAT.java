import java.util.*;

public class Max3SAT {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Read number of variables and clauses
    int n = scanner.nextInt();
    int m = scanner.nextInt();

    // Read the clauses
    int[][] clauses = new int[m][3];
    for (int i = 0; i < m; i++) {
      clauses[i][0] = scanner.nextInt();
      clauses[i][1] = scanner.nextInt();
      clauses[i][2] = scanner.nextInt();
    }

    // Generate a random assignment
    int[] assignment = new int[n + 1];
    Random random = new Random();
    for (int i = 1; i <= n; i++) {
      assignment[i] = random.nextBoolean() ? 1 : -1;
    }

    // Print the assignment
    for (int i = 1; i <= n; i++) {
      System.out.print(assignment[i] + " ");
    }
    System.out.println();

    // Calculate the number of satisfied clauses
    int satisfiedClauses = 0;
    for (int i = 0; i < m; i++) {
      int x = clauses[i][0];
      int y = clauses[i][1];
      int z = clauses[i][2];

      boolean isSatisfied = (x > 0 && assignment[Math.abs(x)] == 1) ||
          (x < 0 && assignment[Math.abs(x)] == -1) ||
          (y > 0 && assignment[Math.abs(y)] == 1) ||
          (y < 0 && assignment[Math.abs(y)] == -1) ||
          (z > 0 && assignment[Math.abs(z)] == 1) ||
          (z < 0 && assignment[Math.abs(z)] == -1);

      if (isSatisfied) {
        satisfiedClauses++;
      }
    }

    System.out.println("Number of satisfied clauses: " + satisfiedClauses);
    System.out.println("Expected minimum satisfied clauses: " + (7 * m / 8));
  }
}
