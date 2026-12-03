
import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combine(int n, int k) {

        backtrack(1, n, k, new ArrayList<>());

        return result;
    }

    public void backtrack(int start, int n, int k,
                          List<Integer> current) {

        // If combination contains k numbers
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try numbers from start to n
        for (int i = start; i <= n; i++) {

            // Choose the current number
            current.add(i);

            // Recursively choose the next number
            backtrack(i + 1, n, k, current);

            // Remove the last number (backtracking)
            current.remove(current.size() - 1);
        }
    }
}
