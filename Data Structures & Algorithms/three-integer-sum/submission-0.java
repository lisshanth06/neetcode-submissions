class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        Set<List<Integer>> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                List<Integer> list = new ArrayList<>();
                int val = -(nums[i] + nums[j]);
                if (map.containsKey(val) && map.get(val) > j) {
                    list.add(val);
                    list.add(nums[i]);
                    list.add(nums[j]);
                    Collections.sort(list);
                    set.add(list);
                }
            }
        }
        return new ArrayList<>(set);
    }
}
