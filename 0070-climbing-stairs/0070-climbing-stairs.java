class Solution {
    public int climbStairs(int n) {
        return solve(n, new int[n + 1]);
    }

    private int solve(int n, int[] memo) {
        if (n < 0) return 0;
        if (n == 0) return 1;

        if (memo[n] != 0) return memo[n];

        memo[n] = solve(n - 1, memo) + solve(n - 2, memo);
        return memo[n];
    }
}