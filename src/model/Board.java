package model;

import java.util.ArrayList;

public class Board {
    public int size;
    public PlayingPiece[][] board;

    public Board(int size){
        this.size = size;
        board = new PlayingPiece[size][size];
    }

    public boolean addPiece(int row, int column, PlayingPiece playingPiece){
        if(board[row][column] != null){
            return false;
        }
        board[row][column] = playingPiece;
        return true;
    }

    public ArrayList<int[]> getFreeCell(){
        ArrayList<int[]> freeCell = new ArrayList<>();
        for(int i=0;i<size;i++){
            for (int j=0;j<size;j++){
                if(board[i][j]==null){
                    freeCell.add(new int[]{i,j});
                }
            }
        }
        return freeCell;
    }

    public void printBoard(){
        for(int i=0;i< board.length;i++){
            for(int j=0;j< board.length;j++){
                char c;
                if(board[i][j]==null)c='-';
                else if(board[i][j].pieceType == PieceType.X) {
                    c = 'X';
                }
                 else{
                        c = 'O';
                 }
                System.out.print(c + " ");

            }
            System.out.println();
        }
    }
}
