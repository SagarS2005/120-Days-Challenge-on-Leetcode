class Solution {
    public int orangesRotting(int[][] grid) {
        
        int rowSize = grid.length;
        int colSize = grid[0].length;
       Queue <int []> q = new LinkedList<>();
        
        for(int i = 0; i< rowSize; i++){
            for(int j= 0; j < colSize; j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
            }
        } 
        
        int time = 0;

        int directions[][] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while(!q.isEmpty()){
            time++;
            int size = q.size();
            for(int i = 0; i< size ; i++){
                int [] cell = q.poll();

                int row = cell[0];
                int col = cell[1];

                for(int direction[] : directions){
                    int newRow = row + direction[0];
                    int newCol = col + direction[1];

                    if(newRow < rowSize && newRow >= 0 && newCol < colSize && newCol >= 0 && grid[newRow][newCol] ==1){
                        // isRotten[newRow][newCol] = true;
                        grid[newRow][newCol] = 2;
                        q.add(new int[]{newRow, newCol});
                    }
                }
            }
        }
        for(int array[]: grid){
            for (int cell : array) {
                if (cell == 1) {
                    return -1;
                }
            }
        }
        if (time == 0){
            return 0;
        }
        return time -1;
    }
}