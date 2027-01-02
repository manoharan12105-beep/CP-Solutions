class Solution {
    public void nextPermutation(int[] nums) {
        int idx = -1, n = nums.length;

        for(int i = n - 2; i > -1; i--) {
            if(nums[i] < nums[i + 1]) {
                idx = i;
                break;
            }
        }

        if(idx == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        for(int i = n - 1; i >= idx; i--) {
            if(nums[i] > nums[idx]) {
                int temp = nums[i];
                nums[i] = nums[idx];
                nums[idx] = temp;
                break;
            }
        }

        reverse(nums, ++idx, n - 1);
    }

    private static void reverse(int[] nums, int i, int j) {
        while(i < j) {
            int temp = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temp;
        }
    }
}