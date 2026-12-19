class Solution {
    public boolean isValidSudoku(char[][] board) {
        
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] grids = new int[9];

        for(int i=0;i<9;i++) {
            for (int j=0;j<9;j++) {
                if(board[i][j] == '.')
                    continue;
                int value = board[i][j] - '1';
                if((rows[i] & 1<<value) > 0 || (cols[j] & 1<<value ) > 0 || (grids[(i / 3) * 3 + (j / 3)] & (1 << value)) >0)
                    return false;

                rows[i] |= (1 << value);
                cols[j] |= (1 << value);
                grids[(i / 3) * 3 + (j / 3)] |= (1 << value);

            }
        }
        return true;
    }
}
