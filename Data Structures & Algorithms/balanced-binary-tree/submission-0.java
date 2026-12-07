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
        fn(root);
        return ans;
        
    }
    boolean ans = true;
    public int fn(TreeNode root){
        if(root == null){
            return 0;
        }
        int l = fn(root.left);
        int r = fn(root.right);

        if(Math.abs(l-r)>1){
            ans = false;
        }
        return 1 + Math.max(l,r);
    }
    
}
