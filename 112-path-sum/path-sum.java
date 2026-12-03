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

    public boolean hasPathSum(TreeNode root, int targetSum) {

        // If tree is empty
        if (root == null) {
            return false;
        }

        // Subtract current node value
        targetSum = targetSum - root.val;

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        // Check left and right subtrees
        return hasPathSum(root.left, targetSum)
                || hasPathSum(root.right, targetSum);
    }
}
