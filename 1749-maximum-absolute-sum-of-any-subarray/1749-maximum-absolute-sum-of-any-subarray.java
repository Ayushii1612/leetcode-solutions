class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currentMaximumSubarraySum = 0;   
        int maximumSubarraySum = 0;          

        int currentMinimumSubarraySum = 0;   
        int minimumSubarraySum = 0;          

        for (int x : nums) {

            currentMaximumSubarraySum = Math.max(0, currentMaximumSubarraySum + x);
            maximumSubarraySum = Math.max(maximumSubarraySum, currentMaximumSubarraySum);

            currentMinimumSubarraySum = Math.min(0, currentMinimumSubarraySum + x);
            minimumSubarraySum = Math.min(minimumSubarraySum, currentMinimumSubarraySum);
        }

        return Math.max(maximumSubarraySum, Math.abs(minimumSubarraySum));
    }
}