class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
       ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

       for(int i = 0; i< numCourses ; i++){
            adj.add(new ArrayList<>());
       } 

    
        int [] indegree = new int[numCourses];
        for(int edge[] : prerequisites){
            int course = edge[0];
            int prerequisiteCourse = edge[1];

            adj.get(prerequisiteCourse).add(course);
            indegree[course]++;
        }

        Queue <Integer> q = new LinkedList<>();
        for(int i = 0; i< numCourses; i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }


        ArrayList<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()){
            int course = q.poll();
            ans.add(course);    

            for(int child : adj.get(course)){
                indegree[child] --;
                
                if(indegree[child] == 0){
                    q.add(child);
                }
            }
        }
        if(ans.size() != numCourses) return new int[] {};

        return ans.stream().mapToInt(Integer::intValue).toArray();

    }
}