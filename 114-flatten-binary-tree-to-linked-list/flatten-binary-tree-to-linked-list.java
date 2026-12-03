
class Solution {

    public void flatten(TreeNode root) {

        if (root == null) {
            return;
        }

        // Flatten left and right subtrees
        flatten(root.left);
        flatten(root.right);

        // Store the right subtree
        TreeNode temp = root.right;

        // Move left subtree to the right
        root.right = root.left;
        root.left = null;

        // Find the last node of the new right subtree
        TreeNode current = root;

        while (current.right != null) {
            current = current.right;
        }

        // Attach the original right subtree
        current.right = temp;
    }
}
