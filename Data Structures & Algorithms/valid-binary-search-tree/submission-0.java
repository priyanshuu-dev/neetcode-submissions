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
  
    ArrayList<Integer> list = new ArrayList<>();
    public boolean isValidBST(TreeNode root) {
        fn(root,list);
        for(int i = 1; i< list.size(); i+=1){
            if(list.get(i)<=list.get(i-1)){
                return false;
            }
        }
        return true;
    }

    void fn(TreeNode root,ArrayList<Integer> ans){
        if(root == null){
            return ;
        }
        fn(root.left,ans);
        ans.add(root.val);
        fn(root.right,ans);
        
    }
}
