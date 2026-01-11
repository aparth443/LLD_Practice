package dev.parthagrawal;

public class Main {
    public static void main(String[] args) {
        Board b = new Board();
        b.createBoard();
        Game game = new Game(b);
        game.startGame();

    }
}