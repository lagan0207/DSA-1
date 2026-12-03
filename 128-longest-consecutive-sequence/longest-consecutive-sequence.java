
import java.util.*;

class Solution {

    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        // Store all numbers in HashSet
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // Start counting only from the beginning
            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                // Check consecutive numbers
                while (set.contains(current + 1)) {

                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
