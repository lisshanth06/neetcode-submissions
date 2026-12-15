class Solution {
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder("");
        for (String s : strs) {
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
        }
        String ss = sb.toString();
        return ss;
    }
    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        for(int i=0;i<str.length();i++){
            int j = i;
            while(str.charAt(j)!='#'){
                j++;
            }
            String ss = str.substring(i,j);
            int len = Integer.parseInt(ss);
            list.add(str.substring(j+1,j+len+1));
            i = j+len;
        }
        return list;
    }
}
