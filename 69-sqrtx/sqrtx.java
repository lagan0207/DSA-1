
class Solution {
    public int mySqrt(int x) {

        // Handle 0 and 1
        if (x < 2) {
            return x;
        }

        int left = 1;
        int right = x / 2;
        int ans = 0;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            // Check if mid * mid is less than or equal to x
            if (mid <= x / mid) {
                ans = mid;
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }

        return ans;
    }
}
