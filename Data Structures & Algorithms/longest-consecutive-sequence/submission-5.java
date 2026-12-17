class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0 ) return 0;
        Arrays.sort(nums);
        int cnt = 1;
        int max = cnt;
        for (int i = 0; i < nums.length - 1; i++){
            if(nums[i] == nums[i+1]){
                continue;
            }
            if(nums[i] == nums[i+1]-1){
                cnt++;
            }
            else{
                cnt = 1;
            }
            max = Math.max(cnt,max);
        }
        return max;
    }
}
