class Solution {
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            N = -N;
        }
        double ans = calPow(x, N, 1.0);
        return n < 0 ? 1.0 / ans : ans;
    }

    private double calPow(double x, long n, double ans) {
        if (n == 0) return ans;
        if (n % 2 != 0) {
            ans *= x;
        }
        return calPow(x * x, n / 2, ans);
    }
}