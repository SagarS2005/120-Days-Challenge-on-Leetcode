class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q = new LinkedList<>();
        boolean visited[] = new boolean[rooms.size()];

        q.add(0);
        

        while(!q.isEmpty()){
            int room = q.poll();
            visited[room] = true;
            for(int key : rooms.get(room)){
                if(!visited[key]){
                    q.add(key);
                }
            }
        }

        for(boolean visitedRoom : visited){
            if(! visitedRoom) return false;
        }
        return true;
    }
}