class Solution {
    public int characterReplacement(String s, int k) {
        int[] occ = new int[26];
        int max = 0;
        int left = 0;
        int ans = 0;
        for (int r = 0; r < s.length(); r++) {
            max = Math.max(max, ++occ[s.charAt(r)-'A']);
            if (r - left + 1 - max > k) {
                --occ[s.charAt(left)-'A'];
                left++;
            }
            ans = Math.max(ans, r - left + 1);
        }
        return ans;
    }
}
