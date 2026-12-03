
import java.util.*;

class Solution {
    public String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();

        // Split path using slash
        String[] parts = path.split("/");

        for (String part : parts) {

            // Ignore empty strings and current directory
            if (part.equals("") || part.equals(".")) {
                continue;
            }

            // Move to parent directory
            else if (part.equals("..")) {

                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // Add valid directory name
            else {
                stack.push(part);
            }
        }

        // Build simplified path
        StringBuilder result = new StringBuilder();

        for (String folder : stack) {
            result.append("/");
            result.append(folder);
        }

        // If stack is empty, return root
        if (result.length() == 0) {
            return "/";
        }

        return result.toString();
    }
}


