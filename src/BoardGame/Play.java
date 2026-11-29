package BoardGame;

public class Play {
    public static void main(String[] args) {
        Game game = new Game(new Player("Alice", 'X'), new Player("Bob", 'O'));

        int[][] moves = {{1, 1}, {0, 0}, {1, 0}, {0, 2}, {2, 1}, {0, 1}, {2, 1}};
        for (int[] move : moves) {
            Player player = game.getCurrentPlayer();
            String cell = "(" + move[0] + ", " + move[1] + ")";
            if (game.makeMove(move[0], move[1])) {
                System.out.println(player.getName() + " plays " + cell);
            } else {
                System.out.println(player.getName() + "'s move " + cell + " is rejected");
            }
            if(game.isGameOver()){
                System.out.println(game.getResult());
                return;
            }
        }

        System.out.println(game.getResult());
    }
}