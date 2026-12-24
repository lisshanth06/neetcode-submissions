class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> sta = new Stack<>();
        int n = tokens.length;
        for (int i = 0; i < n; i++) {
            if (isOp(tokens[i])) {
                int b = sta.pop();
                int a = sta.pop();
                int result = perform(a, b, tokens[i]);
                sta.push(result);
            }
            else{
                sta.push(Integer.parseInt(tokens[i]));
            }
        }
        return sta.pop();
    }
    public boolean isOp(String s) {
        if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
            return true;
        }
        return false;
    }
    public int perform(int a , int b, String c){
        if(c.equals("+")){
            return a+b;
        }
        else if(c.equals("-")){
            return a-b;
        }
        else if(c.equals("*")){
            return a*b;
        }
        else if(c.equals("/")){
            return a/b;
        }
        throw new IllegalArgumentException("Invalid operator");
    }
}
