class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
      List<List<Integer>> ans = new ArrayList<>();

      List<Integer> initialPath = new ArrayList<>();
      initialPath.add(0);   // first node

      Queue <List<Integer>> q = new LinkedList<>();
      q.add(initialPath);       // [ [0] ]

      int destination = graph.length -1;
      
      while(!q.isEmpty()){
        List<Integer> path = q.poll();

        int node = path.get(path.size() - 1 ); 

        if(node == destination){    // if path contains destination
            ans.add(path);
            continue;
        }

        
        for(int neighour : graph[node]){
            List<Integer> newPath = new ArrayList<>(path);  // copy of old path
            newPath.add(neighour);
            q.add(newPath);
        }

      }
      return ans;
    }
}