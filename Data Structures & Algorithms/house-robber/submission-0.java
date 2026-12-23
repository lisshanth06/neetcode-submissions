class Solution {
    public int rob(int[] nums) {
        if(nums.length < 2) return nums[0];
        int[] dq = new int[nums.length];
        dq[0] = nums[0];
        dq[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < nums.length; i++) {
            dq[i] = Math.max(dq[i - 2] + nums[i], dq[i - 1]);
        }
        return dq[nums.length - 1];
    }
}
