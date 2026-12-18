class Solution {
    public int missingNumber(int[] nums) {


        // cal sum of no   
        int expectedSum = (nums.length * (nums.length + 1)) / 2;

        int sum = 0; // ini the arr
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        } 
        return expectedSum - sum; // find missing n0
    }
}