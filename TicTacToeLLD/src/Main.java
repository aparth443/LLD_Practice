//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TicTacToe ticTacToe = new TicTacToe(3);
        String winner = ticTacToe.startGame();
        System.out.println(winner.equals("tie") ? "Game is tie!": "Game won by player: " + winner);
    }
}