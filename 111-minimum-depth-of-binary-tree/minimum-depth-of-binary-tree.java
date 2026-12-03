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

    public int minDepth(TreeNode root) {

        // If tree is empty
        if (root == null) {
            return 0;
        }

        // If node is a leaf
        if (root.left == null && root.right == null) {
            return 1;
        }

        // Find left subtree depth
        int leftDepth = minDepth(root.left);

        // Find right subtree depth
        int rightDepth = minDepth(root.right);

        // If left child is missing
        if (root.left == null) {
            return 1 + rightDepth;
        }

        // If right child is missing
        if (root.right == null) {
            return 1 + leftDepth;
        }

        // Return minimum depth
        return 1 + Math.min(leftDepth, rightDepth);
    }
}
