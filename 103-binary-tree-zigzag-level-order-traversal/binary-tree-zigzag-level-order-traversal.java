/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

import java.util.*;

class Solution {

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();

        // If tree is empty
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();

        queue.add(root);

        boolean leftToRight = true;

        while (!queue.isEmpty()) {

            int size = queue.size();

            List<Integer> level = new ArrayList<>();

            // Process current level
            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                level.add(node.val);

                // Add left child
                if (node.left != null) {
                    queue.add(node.left);
                }

                // Add right child
                if (node.right != null) {
                    queue.add(node.right);
                }
            }

            // Reverse alternate levels
            if (!leftToRight) {
                Collections.reverse(level);
            }

            result.add(level);

            // Change direction
            leftToRight = !leftToRight;
        }

        return result;
    }
}
