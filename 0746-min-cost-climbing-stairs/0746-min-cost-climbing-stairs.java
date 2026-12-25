import java.util.Arrays;

class Solution {
    private int[] memo;
    private int[] cost;
    private int n;

    public int minCostClimbingStairs(int[] cost) {
        this.cost = cost;
        this.n = cost.length;
        this.memo = new int[n];
        Arrays.fill(memo, -1);

        return Math.min(solve(0), solve(1));
    }

    private int solve(int i) {
        if (i >= n) return 0;
        if (memo[i] != -1) return memo[i];

        memo[i] = cost[i] + Math.min(solve(i + 1), solve(i + 2));
        return memo[i];
    }
}