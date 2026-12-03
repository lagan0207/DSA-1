
import java.util.*;

class Solution {

    public List<List<String>> partition(String s) {

        List<List<String>> result = new ArrayList<>();

        List<String> path = new ArrayList<>();

        findPartitions(0, s, path, result);

        return result;
    }

    public void findPartitions(int start, String s,
                               List<String> path,
                               List<List<String>> result) {

        // If we reach the end of string
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }

        // Try every possible substring
        for (int end = start; end < s.length(); end++) {

            String sub = s.substring(start, end + 1);

            // Check if substring is palindrome
            if (isPalindrome(sub)) {

                path.add(sub);

                // Recursion for remaining string
                findPartitions(end + 1, s, path, result);

                // Backtracking
                path.remove(path.size() - 1);
            }
        }
    }

    public boolean isPalindrome(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
