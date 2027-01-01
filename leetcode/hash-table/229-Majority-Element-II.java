class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        List<Integer> res = new ArrayList<>();

        for(int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int third = nums.length / 3;

        for(int num : freq.keySet()) {
            int c = freq.get(num);
            if(c > third) {
                res.add(num);
            }
        }

        return res;
    }
}