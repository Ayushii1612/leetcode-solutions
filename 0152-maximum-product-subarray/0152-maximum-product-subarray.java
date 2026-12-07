class Solution {
    public int maxProduct(int[] nums) {
    
        int maxCurr = nums[0];   
        int minCurr = nums[0];   
        int maxProd = nums[0];   

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];

            if (x < 0) {         
                int temp = maxCurr;
                maxCurr = minCurr;
                minCurr = temp;
            }

            maxCurr = Math.max(x, maxCurr * x);
            minCurr = Math.min(x, minCurr * x);

            maxProd = Math.max(maxProd, maxCurr);
        }
        
        return maxProd;
    }
}