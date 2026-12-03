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
    public int max(int left, int right, int[] nums){
        int maxi = nums[left];
        int index = left;
        for(int i=left+1;i<=right;i++){
            if(nums[i] > maxi){
                maxi = nums[i];
                index = i;
            }
        }
        return index;
    }
    public TreeNode build(int start, int end, int[] nums){
        if(start > end) return null;
        int maxIndex = max(start, end, nums);
        TreeNode root = new TreeNode(nums[maxIndex]);
        root.left = build(start, maxIndex - 1, nums);
        root.right = build(maxIndex+1, end, nums);
        return root;
    }
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return build(0, nums.length-1, nums);
    }
}