class Solution {
    public int trap(int[] height) {
        int[] pre = new int[height.length];
        int[] suf = new int[height.length];
        int n = height.length;
        pre[0] = 0;
        for (int i = 1; i < n; i++) {
            pre[i] = Math.max(pre[i - 1], height[i - 1]);
        }
        suf[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--) {
            suf[i] = Math.max(suf[i + 1], height[i + 1]);
        }
        int w = 0;
        for (int i = 0; i < n; i++) {
            w = Math.max(0, Math.min(pre[i], suf[i]) - height[i]) + w;
        }
        return w;
    }
}
