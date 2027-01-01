class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int res = Integer.MIN_VALUE;
        int maxCount = 0;

        for(int num : map.keySet()){
            int c = map.get(num);
            if(c > maxCount){
                maxCount = c;
                res = num;
            }
        }
        return res;
    }
}
