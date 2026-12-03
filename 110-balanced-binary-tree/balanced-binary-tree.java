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

class Solution {

    public boolean isBalanced(TreeNode root) {

        return height(root) != -1;
    }

    public int height(TreeNode root) {

        // If node is empty
        if (root == null) {
            return 0;
        }

        // Find left subtree height
        int leftHeight = height(root.left);

        // If left subtree is unbalanced
        if (leftHeight == -1) {
            return -1;
        }

        // Find right subtree height
        int rightHeight = height(root.right);

        // If right subtree is unbalanced
        if (rightHeight == -1) {
            return -1;
        }

        // Check height difference
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        // Return current tree height
        return 1 + Math.max(leftHeight, rightHeight);
    }
}
