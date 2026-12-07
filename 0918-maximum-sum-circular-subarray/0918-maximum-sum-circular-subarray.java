class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = nums[0];

        int maxCurr = nums[0];   
        int maxSum = nums[0];

        int minCurr = nums[0];   
        int minSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            total += x;

            maxCurr = Math.max(x, maxCurr + x);
            maxSum = Math.max(maxSum, maxCurr);
            minCurr = Math.min(x, minCurr + x);
            minSum = Math.min(minSum, minCurr);
        }

        if (maxSum < 0) return maxSum;
        return Math.max(maxSum, total - minSum);
    }
}