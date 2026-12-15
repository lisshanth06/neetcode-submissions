class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums.length == k){
            return nums;
        }
        Map<Integer,Integer> map = new HashMap<>();
        for (int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> Integer.compare(map.get(b),map.get(a)));
        pq.addAll(map.keySet());
        int[] res = new int[k];
        for(int i=0;i<k;i++){
            res[i] = pq.poll();
        }  
        return res;
    }
}
