class Solution {
    public int countHillValley(int[] nums) {

        int k = 1;

        // Remove consecutive duplicates
        for(int i = 1; i < nums.length; i++) {

            if(nums[i] != nums[k-1]) {
                nums[k] = nums[i];
                k++;
            }
        }

        int count = 0;

        // Count hills and valleys
        for(int i = 1; i < k-1; i++) {

            if(nums[i] > nums[i-1] && nums[i] > nums[i+1]) {
                count++;
            }
            else if(nums[i] < nums[i-1] && nums[i] < nums[i+1]) {
                count++;
            }
        }

        return count;
    }
}