class Solution {
    public int climbStairs(int n) {
        if(n <=2) return n;
        int prev = 2;
        int prev1 = 1;
        
        for(int i = 3; i <= n; i++){
            int temp = prev1 + prev ;

            prev1 = prev;
            prev = temp;     
        }
        return prev;
    }
}