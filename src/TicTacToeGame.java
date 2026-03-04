import model.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TicTacToeGame {

    Queue<Player> players;
    Board gameBoard;

    public void initialize(){
        players = new LinkedList<>();
        PlayingPiece crossPiece = new PlayingPieceX();
        Player player1 = new Player("Player1",crossPiece);

        PlayingPiece circlePiece = new PlayingPieceO();
        Player player2 = new Player("Player2",circlePiece);

        players.add(player1);
        players.add(player2);

        gameBoard = new Board(3);
    }

    public String startGame(){
        boolean noWinner = true;
        while(noWinner){

            Player currPlayer = players.poll();

            ArrayList<int[]> freeCell = gameBoard.getFreeCell();
            if(freeCell.isEmpty()){
                noWinner = false;
                continue;
            }


            System.out.println(currPlayer.name + "Please enter row,col: ");
            Scanner inputScanner = new Scanner(System.in);
            String s= inputScanner.nextLine();
            String []value = s.split(",");
            int inputRow = Integer.parseInt(value[0]);
            int inputCol = Integer.parseInt(value[1]);

            boolean validMove = gameBoard.addPiece(inputRow,inputCol,currPlayer.playingPiece);

            if(!validMove){
                System.out.println("Incorrect position, TryAgain");
                Player nxtPlayer = players.poll();
                players.add(currPlayer);
                players.add(nxtPlayer);
            }
            gameBoard.printBoard();
            players.add(currPlayer);
            boolean isWinner = checkForWinner(inputRow,inputCol, currPlayer.playingPiece.pieceType);
            if(isWinner){
                return currPlayer.getName();
            }
        }
        return "Tie";
    }

    private boolean checkForWinner(int row,int col, PieceType pieceType){

        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        //Row
        for(int i=0;i< gameBoard.size;i++){
            if(gameBoard.board[row][i] == null ||gameBoard.board[row][i].pieceType !=pieceType ){
                rowMatch = false;
                break;
            }
        }

        //col
        for(int i=0;i< gameBoard.size;i++){
            if(gameBoard.board[i][col] == null ||gameBoard.board[i][col].pieceType !=pieceType ){
                colMatch = false;
                break;
            }
        }

        //diagonal
        for(int i=0,j=0;i< gameBoard.size;i++,j++){
            if(gameBoard.board[i][j]==null || gameBoard.board[i][j].pieceType !=pieceType){
                diagonalMatch = false;
                break;
            }
        }

        //antiDiagonal
        for(int i=0,j= gameBoard.size-1;i< gameBoard.size;i++,j--){
            if(gameBoard.board[i][j]==null || gameBoard.board[i][j].pieceType !=pieceType){
                antiDiagonalMatch = false;
                break;
            }
        }

        return rowMatch || colMatch || diagonalMatch || antiDiagonalMatch ;
    }
}
