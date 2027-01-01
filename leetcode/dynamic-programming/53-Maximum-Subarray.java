class Solution {
    public int maxSubArray(int[] nums) {
        int res = nums[0], sum = res;

        for(int i = 1; i < nums.length; i++) {
            if(sum < 0) {
                sum = 0;
            }
            sum += nums[i];
            res = Math.max(res, sum);
        }

        return res;
    }
}