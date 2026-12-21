class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length() || s.length() == 0 || t.length() == 0)
            return "";
        int k = t.length();
        Map<Character, Integer> mapt = new HashMap<>();
        for (int i = 0; i < k; i++) {
            if (mapt.containsKey(t.charAt(i))) {
                mapt.put(t.charAt(i), mapt.get(t.charAt(i)) + 1);
            } else {
                mapt.put(t.charAt(i), 1);
            }
        }
        int req = mapt.size();
        int l = 0;
        int create = 0;
        int[] arr = {-1, 0, 0};
        int i;
        Map<Character, Integer> sub = new HashMap<>();
        for (i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (sub.containsKey(c)) {
                sub.put(c, sub.get(c) + 1);
            } else {
                sub.put(c, 1);
            }
            if (mapt.containsKey(c) && sub.get(c).intValue() == mapt.get(c).intValue()) {
                create++;
            }
            while (l <= i && req == create) {
                if (arr[0] == -1 || arr[0] > i - l + 1) {
                    arr[0] = i - l + 1;
                    arr[1] = l;
                    arr[2] = i;
                }
                sub.put(s.charAt(l), sub.get(s.charAt(l)) - 1);
                if (mapt.containsKey(s.charAt(l)) && sub.get(s.charAt(l)).intValue() < mapt.get(s.charAt(l)).intValue()) {
                    create--;
                }
                l++;
            }
        }
        if (arr[0] == -1) {
            return "";
        }
        return s.substring(arr[1], arr[2] + 1);
    }
}
