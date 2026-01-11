package dev.parthagrawal;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Game {
    private Board board;
    Scanner sc = new Scanner(System.in);
    public Game(Board board){
        this.board = board;
    }

    public boolean wonGame(Player pl){
        if(pl.getPosition() == 100){
            System.out.println("Player " + pl.getName() + " won the game.");
            return true;
        }
        return false;
    }

    public void startGame(){
        List<Player> players = board.getPlayers();
        List<Snake> snakes = board.getSnakes();
        List<Ladder> ladders = board.getLadders();
        while(true){
            boolean gameWon = false;
            for(int i=0;i<players.size();i++){
                Player player = players.get(i);
                String name = player.getName();
                int position = player.getPosition();
                System.out.println("Player " + name + "'s turn: Enter 1 to roll the dice!");
                sc.next();
                int randomNum = ThreadLocalRandom.current().nextInt(1, 7);
                System.out.println("Dice rolled:" + randomNum);
                int newPosition = position + randomNum;
                System.out.println("new position: " + newPosition);
                if(newPosition<=100){
                    player.setPosition(newPosition);
                }
                for (Snake snake : snakes) {
                    if (snake.getHead() == newPosition) {
                        System.out.println("Snake bite lol. new position: " + snake.getTail());
                        player.setPosition(snake.getTail());
                        break;
                    }
                }
                for (Ladder ladder : ladders) {
                    if (ladder.getTail() == newPosition) {
                        System.out.println("Ladder Climbed. new position: " + ladder.getHead());
                        player.setPosition(ladder.getHead());
                        break;
                    }
                }
                if(wonGame(players.get(i))){
                    gameWon = true;
                    break;
                }
            }
            if(gameWon){
                System.out.println("Game over!!!!!");
                break;
            }
        }
    }
}
