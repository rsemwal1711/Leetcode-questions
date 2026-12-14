/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        if(root == null) return new ArrayList<>();
        if(k == 0){
            return new ArrayList<>(Arrays.asList(target.val));
        }
        Map<TreeNode, TreeNode> map = new HashMap<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                TreeNode node = q.poll();
                if(node.left != null){
                    map.put(node.left, node);
                    q.add(node.left);
                }
                if(node.right != null){
                    map.put(node.right, node);
                    q.add(node.right);
                }
            }
        }
        q = new LinkedList<>();
        q.add(target);
        int distance = 0;
        Set<TreeNode> set = new HashSet<>();
        set.add(target);
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0;i<size;i++){
                TreeNode node = q.poll();
                if(!set.contains(map.get(node)) && map.get(node) != null){
                    if(distance == k-1){
                        ans.add(map.get(node).val);
                    }
                    set.add(map.get(node));
                    q.add(map.get(node));
                }
                if(!set.contains(node.left) && node.left != null){
                    if(distance == k-1){
                        ans.add(node.left.val);
                    }
                    set.add(node.left);
                    q.add(node.left);
                }
                if(!set.contains(node.right) && node.right != null){
                    if(distance == k-1){
                        ans.add(node.right.val);
                    }
                    set.add(node.right);
                    q.add(node.right);
                }
            }
            distance++;
        }
        return ans;
    }
}