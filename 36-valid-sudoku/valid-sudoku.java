class Solution {
    public boolean isValidSudoku(char[][] board) {
        // int N = 9;
        // HashSet<Character>[] rows = new HashSet[N];
        // HashSet<Character>[] cols = new HashSet[N];
        // HashSet<Character>[] boxes = new HashSet[N];

        // for(int r=0; r<N; r++){
        //     rows[r] = new HashSet<Character>();
        //     cols[r] = new HashSet<Character>();
        //     boxes[r] = new HashSet<Character>();
        // }

        // for(int r=0; r<N; r++){
        //     for(int c=0; c<N; c++){
        //         char val = board[r][c];
        //         if(val == '.'){
        //             continue;
        //         }
        //         if(rows[r].contains(val)){
        //             return false;
        //         }
        //         rows[r].add(val);

        //         if(cols[c].contains(val)){
        //             return false;
        //         }
        //         cols[c].add(val);

        //         int idx = r/3 * 3 + c/3;
        //         if(boxes[idx].contains(val)){
        //             return false;
        //         }
        //         boxes[idx].add(val);
        //     }
        // }
        // return true;


        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char val = board[i][j];
                if (val != '.') {
                    int num = val - '0'; // Convert '1'-'9' to 1-9
                    int boxIdx = (i / 3) * 3 + (j / 3);

                    // Encode type (1=row, 2=col, 3=box), index (0-8), and digit (1-9)
                    if (!seen.add(100 + i * 10 + num) || 
                        !seen.add(200 + j * 10 + num) || 
                        !seen.add(300 + boxIdx * 10 + num)) {
                        return false;
                    }
                }
            }
        }
        return true;



        //  Set<String> seen = new HashSet<>();

        // for(int i=0; i<9; i++){
        //     for(int j=0; j<9; j++){
        //         char val = board[i][j];

        //         if(val != '.'){
        //             if(!seen.add(val + "at row" + i) || !seen.add(val + "at column" + j) || !seen.add(val + "at box" + i/3 + "and" + j/3)){
        //                 return false;
        //             }
        //         }
        //     }
        // }

        // return true;
    }
}