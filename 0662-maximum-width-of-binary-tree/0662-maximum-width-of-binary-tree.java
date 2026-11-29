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

class Pair{
    TreeNode node;
    long pos;
    Pair(TreeNode node, long pos){
        this.node = node;
        this.pos = pos;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        long ans = 0;

        while(!q.isEmpty()){
            int size = q.size();
            long base = q.peek().pos;
            long last = 0;
            for(int i=0;i<size;i++){
                Pair p = q.poll();
                TreeNode node = p.node;
                long pos = p.pos;
                if(i == size - 1){
                    last = pos - base + 1;
                }
                if(node.left != null){
                    q.add(new Pair(node.left, 2*pos+1));
                }
                if(node.right != null){
                    q.add(new Pair(node.right, 2*pos+2));
                }
            }
            ans = Math.max(ans, last);
        }
        return (int) ans;
    }
}