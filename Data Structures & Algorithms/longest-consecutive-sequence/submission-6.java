class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0)
            return 0;
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int max = 0;
        int current = 0;
        for (int i = 0; i < nums.length; i++) {
            if (!set.contains(nums[i] - 1)) {
                int cnt = 1;
                current = nums[i];
                while (set.contains(current + 1)) {
                    cnt++;
                    current++;
                }
                max = Math.max(cnt, max);
            }
        }
        return max;
    }
}
