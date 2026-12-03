
import java.util.*;

class Solution {

    public List<String> restoreIpAddresses(String s) {

        List<String> result = new ArrayList<>();

        backtrack(s, 0, 0, new ArrayList<>(), result);

        return result;
    }

    public void backtrack(String s, int index, int parts,
                          List<String> current,
                          List<String> result) {

        // If four parts are created
        if (parts == 4) {

            // Check whether all digits are used
            if (index == s.length()) {
                result.add(String.join(".", current));
            }

            return;
        }

        // Try 1, 2, or 3 digits
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String part = s.substring(index, index + len);

            // Leading zero is not allowed
            if (part.length() > 1 && part.charAt(0) == '0') {
                continue;
            }

            int num = Integer.parseInt(part);

            // IP part must be between 0 and 255
            if (num > 255) {
                continue;
            }

            // Add current part
            current.add(part);

            // Move to the next part
            backtrack(s, index + len, parts + 1, current, result);

            // Backtrack
            current.remove(current.size() - 1);
        }
    }
}
