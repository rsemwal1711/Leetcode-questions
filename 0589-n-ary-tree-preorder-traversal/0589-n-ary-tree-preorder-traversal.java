/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public void func(Node root, List<Integer> list){
        if(root == null) return;
        list.add(root.val);
        List<Node> temp = root.children;
        for(int i=0;i<temp.size();i++){
            func(temp.get(i), list);
        }
    }
    public List<Integer> preorder(Node root) {
        List<Integer> list = new ArrayList<>();
        func(root, list);
        return list;
    }
}