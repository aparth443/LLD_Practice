package dev.parthagrawal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Board {
    private List<Snake> snakes;
    private List<Ladder> ladders;
    private List<Player> players;
    private static int sz = 10;
    Scanner sc = new Scanner(System.in);

    public Board(){
        snakes = new ArrayList<>();
        ladders = new ArrayList<>();
        players = new ArrayList<>();
    }

    public Board(List<Snake> snakes, List<Ladder> ladders, List<Player> players) {
        this.snakes = snakes;
        this.ladders = ladders;
        this.players = players;
    }

    public List<Snake> getSnakes() {
        return snakes;
    }

    public void setSnakes(List<Snake> snakes) {
        this.snakes = snakes;
    }

    public List<Ladder> getLadders() {
        return ladders;
    }

    public void setLadders(List<Ladder> ladders) {
        this.ladders = ladders;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public void createBoard(){
        System.out.print("Enter the number of snakes: ");
        int numSnakes = sc.nextInt();
        System.out.println("Enter the positions of head and tail of snake separated via comma in new line: ex. 14,7\n");
        for(int i=0;i<numSnakes;i++){
            String[] positions = sc.next().split(",");
            int head = Integer.parseInt(positions[0]);
            int tail = Integer.parseInt(positions[1]);
            if(head <= tail || head >= sz*sz || tail < 1){
                System.out.println("Invalid positions for snake. Please enter again.");
                i--;
                continue;
            }
            snakes.add(new Snake(head, tail));
        }

        System.out.print("Enter the number of ladders: ");
        int numLadders = sc.nextInt();
        System.out.println("Enter the positions of head and tail of ladder separated via comma in new line: ex. 14,7\n");
        for(int i=0;i<numLadders;i++){
            String[] positions = sc.next().split(",");
            int head = Integer.parseInt(positions[0]);
            int tail = Integer.parseInt(positions[1]);
            if(head <= tail || head >= sz*sz || tail < 1){
                System.out.println("Invalid positions for ladder. Please enter again.");
                i--;
                continue;
            }
            ladders.add(new Ladder(head, tail));
        }

        System.out.print("Enter the number of players: ");
        int numPlayers = sc.nextInt();
        System.out.println("Enter the name of the players each in new line:");
        for(int i=0;i<numPlayers;i++){
            String name = sc.next();
            Player player = new Player(name);
            players.add(player);
        }

    }




}
