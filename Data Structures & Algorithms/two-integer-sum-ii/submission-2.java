class Solution {
    public int[] twoSum(int[] n, int target) {
        int l = 0;
        int e = n.length - 1;
        while (l < e) {
            int s = n[l] + n[e];
            if (s == target) {
                return new int[] {l+1, e+1};
            } else if (s > target) {
                e--;
            } else {
                l++;
            }
        }
        return new int[0];
    }
}
