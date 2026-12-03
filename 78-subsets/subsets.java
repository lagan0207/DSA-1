
import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {

        backtrack(0, nums, new ArrayList<>());

        return result;
    }

    public void backtrack(int start, int[] nums,
                          List<Integer> current) {

        // Add the current subset to the result
        result.add(new ArrayList<>(current));

        // Try all remaining elements
        for (int i = start; i < nums.length; i++) {

            // Choose the current element
            current.add(nums[i]);

            // Explore the next elements
            backtrack(i + 1, nums, current);

            // Remove the last element
            current.remove(current.size() - 1);
        }
    }
}
