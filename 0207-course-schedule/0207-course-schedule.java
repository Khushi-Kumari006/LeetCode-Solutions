class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int n = numCourses;
        List<Integer>[] graph = new ArrayList[n];
        int[] vis = new int[n];
        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] course : prerequisites){
            int u = course[1];
            int v = course[0];
            graph[u].add(v);
        }
        for(int i = 0; i < n; i++){
            if(vis[i] == 0){
                if(!helper(graph, i, vis)){
                    return false;
                }
            }
        }
        return true;
    }
    private boolean helper(List<Integer>[] graph, int node, int[] vis){
        vis[node] = 1;
        for(int neigh : graph[node]){
            if(vis[neigh] == 1){
                return false;
            }
            else if(vis[neigh] == 0){
                if(!helper(graph, neigh, vis)){
                    return false;
                }
            }
        }
        vis[node] = 2;
        return true;
    }
}