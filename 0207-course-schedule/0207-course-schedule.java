class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        int indegree[] = new int[numCourses];
        for(int edge[] : prerequisites){
            int course = edge[0]; // child : dependent on edge[1] (prerequisite)
            int prerequisite = edge[1]; // parent : must have to complete  before edge[0]
            
            adj.get(prerequisite).add(course);

            indegree[course]++;
        }

        Queue <Integer> q = new LinkedList<>();
        for(int node = 0; node< numCourses ; node++){ // add all the node which is independent
            if( indegree[node] == 0){
                q.add(node);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            count++;

            for(int child : adj.get(course)){
                indegree[child]--; // dependency  on parent
                
                if(indegree[child] == 0){   // no more dependent on parentNode
                    q.add(child);
                }
            }
        }

        if (count == numCourses){
            return true;
        }
        return false;
    }
}