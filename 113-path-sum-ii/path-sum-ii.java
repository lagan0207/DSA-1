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

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> path = new ArrayList<>();

        findPaths(root, targetSum, path, result);

        return result;
    }

    public void findPaths(TreeNode root, int targetSum,
                          List<Integer> path,
                          List<List<Integer>> result) {

        // If node is empty
        if (root == null) {
            return;
        }

        // Add current node value
        path.add(root.val);

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {

            if (targetSum == root.val) {
                result.add(new ArrayList<>(path));
            }
        }

        // Explore left subtree
        findPaths(root.left, targetSum - root.val, path, result);

        // Explore right subtree
        findPaths(root.right, targetSum - root.val, path, result);

        // Backtracking: Remove current node
        path.remove(path.size() - 1);
    }
}
