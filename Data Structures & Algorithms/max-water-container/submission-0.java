class Solution {
    public int maxArea(int[] n) {
        int l = 0;
        int max = 0;
        int e = n.length-1;
        while(l<e){
            int w = e-l;
            int h = Math.min(n[l],n[e]);
            int f = w*h;
            max = Math.max(max,f);
            if(n[l]>n[e]){
                e--;
            }
            else{
                l++;
            }
        }
        return max;
    }
}
