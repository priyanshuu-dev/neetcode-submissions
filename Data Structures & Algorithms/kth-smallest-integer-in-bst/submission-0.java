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
    public int kthSmallest(TreeNode root, int k) {
        fn(root,list);
        int ans=0;
        for(int i=0;i<k;i+=1){
            ans=list.get(i);

        }
        return ans;
    }
    void fn(TreeNode root,ArrayList<Integer> list){
        if(root==null){
            return;
        }
        fn(root.left,list);
        list.add(root.val);
        fn(root.right,list);

    }
}
