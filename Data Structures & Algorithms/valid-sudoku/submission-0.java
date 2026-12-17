class Solution {
    public boolean isValidSudoku(char[][] board) {
        int N = 9;
        HashSet<Character>[] row = new HashSet[N];
        HashSet<Character>[] col = new HashSet[N];
        HashSet<Character>[] box = new HashSet[N];
        for(int i = 0; i < N; i++){
            row[i] = new HashSet<Character>();
            col[i] = new HashSet<Character>();
            box[i] = new HashSet<Character>();
        }
        for(int r = 0; r < N; r++){
            for(int c = 0; c < N; c++){
                char s = board[r][c];
                if(s == '.'){
                    continue;
                }
                if(row[r].contains(s)){
                    return false;
                }
                row[r].add(s);
                if(col[c].contains(s)){
                    return false;
                }
                col[c].add(s);
                int i = (r/3) * 3 + c/3;
                if(box[i].contains(s)){
                    return false;
                }
                box[i].add(s);
            }
        }
        return true;
    }
}
