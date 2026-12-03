
class Solution {
    public int removeDuplicates(int[] nums) {

        int k = 0;

        for (int i = 0; i < nums.length; i++) {

            // Allow an element if fewer than 2 elements
            // have been placed, or it differs from nums[k-2]
            if (k < 2 || nums[i] != nums[k - 2]) {

                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}
