class Solution {
    public int fib(int n) {
        // if(n == 1) return 1;
        // if(n== 0) return 0;

        // return fib(n-1) + fib(n-2);

        if( n <= 1) return n;

        int prev = 0;
        int prev1 = 1;
        int result = 0;
        while(n > 1){
            result = prev1 + prev;
            prev = prev1;
            prev1 = result;
            n--;
        }
        return result;
    }
}