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
    HashMap<Integer, Integer> map = new HashMap<>();
    int preIndex = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        preIndex = 0;
        return func(preorder, 0, inorder.length - 1);
    }

    public TreeNode func(int[] preorder, int left, int right) {

        if (left > right) {
            return null;
        }

        // Create root for the adding in the tree
        int rootValue = preorder[preIndex];
        TreeNode root = new TreeNode(rootValue);

        preIndex++;

        // Find root position in inorder for the first ele
        int mid = map.get(rootValue);

        // Build left subtree (cheak remain tree )
        root.left = func(preorder, left, mid - 1);

        // Build right subtree ( for the right subtree)
        root.right = func(preorder, mid + 1, right);

        return root;
    }
}
