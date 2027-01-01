class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<Integer, Integer> map = new HashMap<>();
        // for(int i : nums){
        //     map.put(i, map.getOrDefault(i, 0) + 1);
        // }

        // int res = Integer.MIN_VALUE;
        // int maxCount = 0;

        // for(int num : map.keySet()){
        //     int c = map.get(num);
        //     if(c > maxCount){
        //         maxCount = c;
        //         res = num;
        //     }
        // }
        // return res;

        int n = nums.length, count = 1, cand = nums[0];

        for(int i = 1; i < n; i++) {
            int num = nums[i];
            if(cand != num) {
                count--;
                if(count == 0) {
                    cand = num;
                    count = 1;
                }
            } else {
                count++;
            }
            
        }

        return cand;
    }
}
