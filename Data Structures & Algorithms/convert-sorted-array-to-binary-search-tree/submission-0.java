class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return fn(nums, 0, nums.length - 1);
    }

    TreeNode fn(int[] nums, int l, int r) {
        if (l > r) return null;
        int mid = l + (r - l) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = fn(nums, l, mid - 1);
        root.right = fn(nums, mid + 1, r);
        return root;
    }
}