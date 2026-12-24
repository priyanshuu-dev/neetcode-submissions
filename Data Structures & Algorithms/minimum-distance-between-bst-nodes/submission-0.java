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
    public int minDiffInBST(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        fn(root,list);

        int ans =Integer.MAX_VALUE;
        for(int i =1;i<list.size();i+=1){
            int diff = list.get(i)-list.get(i-1);
            ans = Math.min(ans,diff);

        }
        return ans;

    }
    void fn(TreeNode root,ArrayList<Integer> list){
        if(root == null){
            return ;
        }
        fn(root.left,list);
        list.add(root.val);
        fn(root.right,list);
    }
}
