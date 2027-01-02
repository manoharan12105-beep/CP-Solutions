class Solution {
    public int minMergedInteger(int[] nums) {
        int num = 1000_1000;  // As per constrints, this be the max result
        
        for(int i = 0; i < nums.length; i += 2) {
            int num1 = nums[i], num2 = nums[i + 1]; // Get the Two numbers
            num = Math.min(num, num1 * (int)(Math.pow(10, (num2 + "").length())) + num2); // Combine Two numbers and find min
        }

        return num;
    }
}