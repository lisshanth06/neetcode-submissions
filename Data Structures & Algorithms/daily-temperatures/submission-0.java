class Solution {
    public int[] dailyTemperatures(int[] t) {
        int n = t.length;
        int[] result = new int[n];
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < n; i++) {
            while(!s.isEmpty() && t[i] > t[s.peek()]){
                int index = s.pop();
                result[index] = i - index;
            }
            s.push(i);
        }
        return result;
    }
}
