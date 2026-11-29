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
}
