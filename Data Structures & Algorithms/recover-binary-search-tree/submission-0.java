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
    public void recoverTree(TreeNode root) {
        
        ArrayList<TreeNode> list = new ArrayList<>();
        fn(root,list);

        int s11 = -1;
        int s12 = -1;
        int s21 = -1;
        int s22 = -1;

        int times =0;

        for(int i = 0; i<list.size() -1; i++){
            if(list.get(i).val > list.get(i+1).val){
                if(times == 0){
                    s11 = i;
                    s12 = i+1;
                    times++;
                }
                else{
                    s21 = i;
                    s22 = i+1;
                }
            }
        }

        if(s21 != -1){
            int temp = list.get(s11).val;
            list.get(s11).val = list.get(s22).val;
            list.get(s22).val = temp;
        }
        else{
            int temp = list.get(s11).val;
            list.get(s11).val = list.get(s12).val;
            list.get(s12).val = temp;
        }

    }
    void fn(TreeNode root,ArrayList<TreeNode> list){
        if(root == null){
            return ;
        }
        fn(root.left,list);
        list.add(root);
        fn(root.right,list);
    }
}