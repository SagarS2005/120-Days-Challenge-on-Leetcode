class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source == destination) return true;
        List<List<Integer>> adjList = new ArrayList<>();

        for(int i = 0; i<n ; i++ ){
            adjList.add(new ArrayList<>());
        }

        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        // adjList = [
        //                 [1,2], [0], [0], [4,5], [3,5], [3,4]
        //            ]

        Queue<Integer> q = new LinkedList<>();
        int visited[] = new int[adjList.size()];

        q.add(source);
        visited[source] = 1;
        while(!q.isEmpty()){
            int node = q.poll();

            if(node == destination) return true;
            // if(visited[destination] == 1) return true;
            for(int neighour : adjList.get(node)){
                if(visited[neighour] != 1){
                    q.add(neighour);
                    visited[neighour] = 1;
                }
                // if(visited[destination]== 1) return true;  
            }
        }
        return false;
    }
}