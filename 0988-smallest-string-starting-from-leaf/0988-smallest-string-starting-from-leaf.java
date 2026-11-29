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
    String ans = null;
    public void func(TreeNode root, StringBuilder s){
        if(root == null) return;
        s.append((char) (root.val + 'a'));
        if(root.left == null && root.right == null){
            StringBuilder temp = new StringBuilder(s);
            String str = temp.reverse().toString();
            if(ans == null || str.compareTo(ans) < 0){
                ans = str;
            }
        }
        func(root.left, s);
        func(root.right, s);
        s.deleteCharAt(s.length()-1);
    }
    public String smallestFromLeaf(TreeNode root) {
        func(root, new StringBuilder());
        return ans;
    }
}