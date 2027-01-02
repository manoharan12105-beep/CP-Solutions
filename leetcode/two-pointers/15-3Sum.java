class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);
        for(int i = 0; i < n - 2; i++) {
            int j = i + 1, k = n - 1;

            if(i > 0 && nums[i] == nums[i - 1]) { // Skip the duplicates of first num
                continue;
            }

            while(j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if(sum == 0) {
                    // List<Integer> triplet = new ArrayList<>(nums[i], nums[j], nums[k]);
                    // triplet.add(nums[i]);
                    // triplet.add(nums[j]);
                    // triplet.add(nums[k]);
                    res.add(List.of(nums[i], nums[j], nums[k]));
                    j++;
                    k--;

                    while(j < k && nums[j] == nums[j - 1]) { // Skip the duplicates of second num
                        j++;
                    } 

                    while(k > j && nums[k] == nums[k + 1]) { // Skip the duplicates of third num
                        k--;
                    }
                } else if(sum < 0) {
                    j++;
                } else {
                    k--;
                }
            }
        }

        return res;
    }
}