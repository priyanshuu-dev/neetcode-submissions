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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){
            return null;
        }
        TreeNode prev = null;
        TreeNode curr = root;

        while(curr != null){
            if(key > curr.val){
                prev = curr;
                curr = curr.right;
            }
            else if(key < curr.val){
                prev = curr;
                curr = curr.left;
            }
            else{
                if(curr.left == null && curr.right == null){
                    if(prev == null){
                        return null;
                    }
                    if(prev.left == curr){
                        prev.left = null;
                    }
                    else{
                        prev.right = null;
                    }
                   
                }
                else if(curr.left != null && curr.right != null){
                    TreeNode predParent = curr;
                    TreeNode pred = curr.left;

                    while(pred.right != null){
                        predParent = pred;
                        pred = pred.right;
                    }

                    curr.val = pred.val;

                    if(predParent == curr){
                        predParent.left = pred.left;
                    }else{
                        predParent.right = pred.left;
                    }
                  
                }
                
                else{
                    TreeNode child;
                    if(curr.left != null){
                        child = curr.left;
                    }else{
                        child = curr.right;
                    }

                    if(prev == null){
                        return child;
                    }
                    if(prev.left == curr){
                        prev.left = child;
                    }else{
                        prev.right = child;
                    }
                }
                break;
            }
        }
        return root;
    }
}