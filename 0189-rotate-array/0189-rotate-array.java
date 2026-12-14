class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        int counter = 0;

        for(int i = 0; counter < n; i++){
            int index = i;
            int current = nums[index];

            do{
                int next_number = nums[(index + k) % n];
                nums[(index + k) % n] = current;
                current = next_number;
                index = (index + k) % n;
                counter = counter + 1;
            } while(index != i);
        }
    }
}