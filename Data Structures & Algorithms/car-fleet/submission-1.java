class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Map<Integer, Integer> map = new HashMap<>();
        Integer[] pos = new Integer[position.length];
        for (int i = 0; i < position.length; i++) {
            map.put(position[i],speed[i]);
            pos[i] = position[i];
        }
        Arrays.sort(pos, Collections.reverseOrder());
        double[] time = new double[position.length];
        for(int i =0;i<position.length;i++){
            int cs = map.get(pos[i]);
            time[i] = (double)(target - pos[i])/cs;
        }
        Stack<Double> s = new Stack<>();
        int cnt = 0;
        for(int i =0;i<position.length;i++){
            if(s.isEmpty() || time[i] > s.peek()){
                s.push(time[i]);
                cnt++;
            }
            
        }
        return cnt;
    }
}
