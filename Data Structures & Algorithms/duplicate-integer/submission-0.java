class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> numb = new HashSet<>();
        for(int num : nums){
            if(numb.contains(num)){
                return true;
            }
            else{
                numb.add(num);
            }
        }
        return false;
    }
}