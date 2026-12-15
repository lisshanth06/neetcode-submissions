class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        int[] count = new int[26];
        for(int i=0;i<strs.length;i++){
            Arrays.fill(count,0);
            String str = strs[i];
            for(int j=0;j<str.length();j++){
                count[str.charAt(j)-'a']++;
            }
            StringBuilder sb = new StringBuilder("");
            for(int k=0;k<26;k++){
                sb.append("-");
                sb.append(count[k]);
            }
            String ki = sb.toString();
            if(!map.containsKey(ki)){
                map.put(ki,new ArrayList<>());
            }
            map.get(ki).add(str);
        }
        return new ArrayList(map.values());
    }
}
