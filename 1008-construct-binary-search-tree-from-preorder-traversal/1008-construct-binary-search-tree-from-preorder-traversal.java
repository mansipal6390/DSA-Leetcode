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
    public TreeNode bstFromPreorder(int[] preorder) {
        // left->root->right
        int[] idx = {0};
        return solve(preorder, idx,  Long.MAX_VALUE );
        
    }
    public TreeNode solve(int[]preorder,  int []idx,  long max ){
        if(idx[0]==preorder.length || preorder[idx[0]]>=max){
            return null;
        }
        TreeNode root = new TreeNode(preorder[idx[0]++]);
        
        root.left = solve(preorder , idx ,  root.val );
        root.right = solve(preorder , idx , max );
     return root;
    }
}