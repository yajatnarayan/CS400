import java.util.*;

public class FurthestInTheFuture {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int numInstances = scanner.nextInt();
    for (int i = 0; i < numInstances; i++) {
      int cacheSize = scanner.nextInt();
      int numRequests = scanner.nextInt();
      int[] requests = new int[numRequests];
      for (int j = 0; j < numRequests; j++) {
        requests[j] = scanner.nextInt();
      }
      System.out.println(furthestInFuture(cacheSize, requests));
    }

    scanner.close();
  }

  private static int furthestInFuture(int cacheSize, int[] requests) {
    Set<Integer> cache = new HashSet<>();
    int pageFaults = 0;

    // Precompute the next use of each page
    int[] nextUse = new int[requests.length];
    Map<Integer, Queue<Integer>> futureOccurrences = new HashMap<>();

    for (int i = 0; i < requests.length; i++) {
      futureOccurrences.computeIfAbsent(requests[i], k -> new LinkedList<>()).add(i);
    }

    for (int i = 0; i < requests.length; i++) {
      if (!cache.contains(requests[i])) {
        pageFaults++;
        if (cache.size() == cacheSize) {
          int furthestPage = findFurthestPage(cache, futureOccurrences);
          cache.remove(furthestPage);
        }
        cache.add(requests[i]);
      }
      futureOccurrences.get(requests[i]).poll();
    }

    return pageFaults;
  }

  private static int findFurthestPage(Set<Integer> cache, Map<Integer, Queue<Integer>> futureOccurrences) {
    int furthestPage = -1;
    int furthestIndex = -1;

    for (int page : cache) {
      Queue<Integer> occurrences = futureOccurrences.get(page);
      int nextUseIndex = occurrences.isEmpty() ? Integer.MAX_VALUE : occurrences.peek();
      if (nextUseIndex > furthestIndex) {
        furthestPage = page;
        furthestIndex = nextUseIndex;
      }
    }

    return furthestPage;
  }
}
