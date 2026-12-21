class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }  
        char[] c1 = s1.toCharArray();    
        Arrays.sort(c1); 
        char[] c2 = s2.toCharArray();
        int k = s1.length();
        StringBuilder s = new StringBuilder("");
        for (int i = 0; i < k; i++) {
            s.append(c2[i]);
        }
        char[] arr = s.toString().toCharArray();
        Arrays.sort(arr);
        if(Arrays.equals(arr,c1)){
            return true;
        }
        for (int i = k; i < c2.length; i++) {
            s.append(c2[i]);
            s = s.deleteCharAt(0);
            arr = s.toString().toCharArray();
            Arrays.sort(arr);
            if(Arrays.equals(arr,c1)){
                return true;
            }
        }
        return false;
    }
}
