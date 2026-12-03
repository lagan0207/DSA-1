
import java.util.*;

class Solution {

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        // Sort the array to bring duplicates together
        Arrays.sort(nums);

        backtrack(nums, 0, new ArrayList<>(), result);

        return result;
    }

    public void backtrack(int[] nums, int start,
                          List<Integer> current,
                          List<List<Integer>> result) {

        // Add current subset to result
        result.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {

            // Skip duplicate elements at the same level
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            // Choose current element
            current.add(nums[i]);

            // Generate next subsets
            backtrack(nums, i + 1, current, result);

            // Remove element to try another possibility
            current.remove(current.size() - 1);
        }
    }
}
