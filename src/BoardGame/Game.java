package BoardGame;

public class Game {
    private final Board board = new Board();
    private final Player[] players;
    private int current = 0;
    private boolean gameOver = false;
    private Player winner = null;

    public Game(Player firstPlayer, Player secondPlayer) {
        this.players = new Player[] {firstPlayer,secondPlayer};
    }

    public Player getCurrentPlayer(){
        return players[current];
    }

    public boolean makeMove(int r, int c){
        if(!board.isValidMove(board.board,r,c)){
            return false;
        }
        Player player = players[current];
        board.placeSymbol(player.symbol,r,c);
        if (checkWin(player.getSymbol())) {
            winner = player;
            gameOver = true;
        } else if (board.isFull()) {
            gameOver = true;
        } else {
            switchTurn();
        }
        return true;
    }

    public String getResult() {
        if (winner != null) {
            return winner.getName() + " (" + winner.getSymbol() + ") wins";
        }
        return gameOver ? "Draw" : "In progress";
    }

    private boolean checkWin(char s) {
        for (int i = 0; i < 3; i++) {
            if (line(s, i, 0, i, 1, i, 2)) {
                return true;
            }
            if (line(s, 0, i, 1, i, 2, i)) {
                return true;
            }
        }
        return line(s, 0, 0, 1, 1, 2, 2)
                || line(s, 0, 2, 1, 1, 2, 0);
    }

    private boolean line(char s, int r1, int c1, int r2, int c2, int r3, int c3) {
        return board.getSymbol(r1, c1) == s
                && board.getSymbol(r2, c2) == s
                && board.getSymbol(r3, c3) == s;
    }

    private void switchTurn() {
        current = 1 - current;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
