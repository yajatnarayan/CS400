import java.util.ArrayList;
import java.util.List;

public class Permutations {

  // Method to generate all permutations
  public static List<List<Integer>> permute(List<Integer> sequence) {
    // List to store all permutations
    List<List<Integer>> permutations = new ArrayList<>();

    // Base case: If the sequence is empty or has one element, return the sequence as the only permutation
    if (sequence.size() <= 1) {
      permutations.add(new ArrayList<>(sequence));
      return permutations;
    }

    // Loop through the sequence to fix each element as the first element
    for (int i = 0; i < sequence.size(); i++) {
      // Extract the element at index i
      Integer firstElement = sequence.get(i);
      // Remaining sequence after removing the fixed element
      List<Integer> remainingSequence = new ArrayList<>(sequence);
      remainingSequence.remove(i);

      // Recursively generate all permutations of the remaining sequence
      List<List<Integer>> subPermutations = permute(remainingSequence);

      // Combine the fixed element with each sub-permutation
      for (List<Integer> subPermutation : subPermutations) {
        List<Integer> newPermutation = new ArrayList<>();
        newPermutation.add(firstElement);
        newPermutation.addAll(subPermutation);
        permutations.add(newPermutation);
      }
    }

    return permutations;
  }

  // Main method to test the algorithm
  public static void main(String[] args) {
    int n = 3;
    List<Integer> sequence = new ArrayList<>();
    for (int i = 1; i <= n; i++) {
      sequence.add(i);
    }

    List<List<Integer>> permutations = permute(sequence);
    System.out.println(permutations);
  }
}

