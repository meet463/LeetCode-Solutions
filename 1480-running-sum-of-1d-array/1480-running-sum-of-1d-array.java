class Solution {
    public int[] runningSum(int[] nums) {

        // to store new arr
        int[] ans = new int[nums.length];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            // to add curr ele to prev ones
            sum += nums[i];

            // store runn sum at curr index
            ans[i] = sum;
        }
        return ans;
    }
}