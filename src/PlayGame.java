
public class PlayGame {

    public static void main(String[] args){
        TicTacToeGame game = new TicTacToeGame();
        game.initialize();
        String res = game.startGame();
        System.out.println(res);

    }
}