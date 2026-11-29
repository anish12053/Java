package BoardGame;

import java.util.Arrays;

public class Board {
    private static final char EMPTY = 'e';
    char[][] board = new char[3][3];

    Board(){
        for (char[] row : board) {
            Arrays.fill(row, EMPTY);
        }
    }

    public void placeSymbol(Character s, int r, int c){
        if(!isValidMove(board,r,c)) return;
        board[r][c] = s;
    }

    public boolean isValidMove(char[][] board, int r, int c){
        if(r<0 || r>=3 || c<0 || c>=3){
            System.out.println("Invalid Move: Out of Board");
            return false;
        }
        if(!isEmpty(r,c)){
            System.out.println("Invalid Move: Already Occupied by " + board[r][c]);
            return false;
        }
        return true;
    }

    public boolean isEmpty(int r,int c){
        return getSymbol(r,c) == EMPTY;
    }

    public boolean isFull(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(isEmpty(i,j)) return false;
            }
        }
        return true;
    }

    public Character getSymbol(int r, int c){
        return board[r][c];
    }
}
