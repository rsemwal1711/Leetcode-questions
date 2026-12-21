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
    public int func(TreeNode root, StringBuilder sb){
        if(root == null) return 0;
        int sum = 0;
        sb.append(root.val);
        if(root.left == null && root.right == null){
            sum += Integer.parseInt(sb.toString(), 2);
        }
        sum += func(root.left, sb);
        sum += func(root.right, sb);
        sb.deleteCharAt(sb.length() - 1);
        return sum;
    }
    public int sumRootToLeaf(TreeNode root) {
        return func(root, new StringBuilder());
    }
}