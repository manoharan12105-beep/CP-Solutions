class Solution {
    public int maxProduct(int[] nums) {
        // int best = nums[0];

        // for(int start = 0; start < nums.length; start++) {
        //     int product = 1;

        //     for(int end = start; end < nums.length; end++) {
        //         product *= nums[end];
        //         best = Math.max(best, product);
        //     }
        // }

        // return best;


        int n = nums.length, left = 1, right = 1, prod = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) {
            left *= nums[i];
            right *= nums[n - i - 1];

            prod = Math.max(Math.max(left, right), prod);

            left = (left ==  0) ? 1 : left;
            right = (right == 0) ? 1 : right;
        }

        return prod;
    }
}