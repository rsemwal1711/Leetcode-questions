class Solution {
    public void dfs(int node, boolean[] vis, List<Integer> temp, List<List<Integer>> ans, int[][] graph){
        temp.add(node);
        vis[node] = true;
        if(node == graph.length-1){
            ans.add(new ArrayList<>(temp));
        }
        for(int adjNode : graph[node]){
            if(!vis[adjNode]){
                dfs(adjNode, vis, temp, ans, graph);
            }
        }
        vis[node] = false;
        temp.remove(temp.size()-1);
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] vis = new boolean[graph.length];
        dfs(0, vis, new ArrayList<>(), ans, graph);
        return ans;
    }
}