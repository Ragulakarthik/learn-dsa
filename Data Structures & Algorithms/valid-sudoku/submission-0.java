class Solution {
    public boolean isValidSudoku(char[][] board) {
        int rows=board.length;
        int cols=board[0].length;

        for(int i=0;i<rows;i++){
            if(!validRow(i,cols,board)){
                return false;
            }
        }
        for(int j=0;j<cols;j++){
            if(!validCol(j,rows,board)){
                return false;
            }
        }
        Set<Character> set1=new HashSet<>();
        Set<Character> set2=new HashSet<>();
        Set<Character> set3=new HashSet<>();
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(set1.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set1.add(board[i][j]);
                }
            }
            for(int j=3;j<6;j++){
                if(set2.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set2.add(board[i][j]);
                }
            }
            for(int j=6;j<9;j++){
                if(set3.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set3.add(board[i][j]);
                }
            }
        }
        Set<Character> set4=new HashSet<>();
        Set<Character> set5=new HashSet<>();
        Set<Character> set6=new HashSet<>();
        for(int i=3;i<6;i++){
            for(int j=0;j<3;j++){
                if(set4.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set4.add(board[i][j]);
                }
            }
            for(int j=3;j<6;j++){
                if(set5.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set5.add(board[i][j]);
                }
            }
            for(int j=6;j<9;j++){
                if(set6.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set6.add(board[i][j]);
                }
            }
        }
        Set<Character> set7=new HashSet<>();
        Set<Character> set8=new HashSet<>();
        Set<Character> set9=new HashSet<>();
        for(int i=6;i<9;i++){
            for(int j=0;j<3;j++){
                if(set7.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set7.add(board[i][j]);
                }
            }
            for(int j=3;j<6;j++){
                if(set8.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set8.add(board[i][j]);
                }
            }
            for(int j=6;j<9;j++){
                if(set9.contains(board[i][j])){
                    return false;
                }
                if(board[i][j]!='.'){
                    set9.add(board[i][j]);
                }
            }
        }
        return true;
    }
    public boolean validRow(int i,int cols,char[][] board){
        Set<Character> set=new HashSet<>();
        for(int j=0;j<cols;j++){
            if(set.contains(board[i][j])){
                return false;
            }
            if(board[i][j]!='.'){
                set.add(board[i][j]);
            }
        }
        return true;
    }
    public boolean validCol(int j,int rows,char[][] board){
        Set<Character> set=new HashSet<>();
        for(int i=0;i<rows;i++){
            if(set.contains(board[i][j])){
                return false;
            }
            if(board[i][j]!='.'){
                set.add(board[i][j]);
            }
        }
        return true;
    }
}
