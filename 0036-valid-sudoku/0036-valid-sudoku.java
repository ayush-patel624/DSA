
class Solution {
    public boolean isValidSudoku(char[][] board) {

        for(int i=0;i<9;i++){
            HashSet<Character> set = new HashSet<>();

            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;

                if(set.contains(board[i][j])) return false;
                set.add(board[i][j]);
            }
        }

        for(int i=0;i<9;i++){
            HashSet<Character> set = new HashSet<>();

            for(int j=0;j<9;j++){
                if(board[j][i]=='.') continue;

                if(set.contains(board[j][i])) return false;
                set.add(board[j][i]);
            }
        }

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                HashSet<Character> set = new HashSet<>();

                int r=i*3;
                int c=j*3;

                for(int k=r;k<r+3;k++){
                    for(int l=c;l<c+3;l++){
                        if(board[k][l]=='.') continue;

                        if(set.contains(board[k][l])) return false;
                        set.add(board[k][l]);
                    }
                }
            }
        }

        return true;
    }
}
