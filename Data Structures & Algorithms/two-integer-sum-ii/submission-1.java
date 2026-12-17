class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < n; i++) {
            int val = target - nums[i];
            if (map.containsKey(val) && i < map.get(val)) {
                return new int[] {i+1,map.get(val)+1};
            }
        }
        return new int[0];
    }
}