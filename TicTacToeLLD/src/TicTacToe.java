import Model.PiecesType;
import Model.Player;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class TicTacToe {
    private Board board;
    private Deque<Player> players;
    private int size;

    TicTacToe(int size){
        this.size = size;
        initializeGame(size);
    }

    public void initializeGame(int boardSize){
        players = new LinkedList<>();
        Player player1 = new Player("ABC", PiecesType.X);
        Player player2 = new Player("XYZ",PiecesType.O);
        players.add(player1);
        players.add(player2);
        board = new Board(boardSize);
    }

    public String startGame(){
        boolean noWinner = true;
        int cnt = 0;
        while(noWinner){
            board.printBoard();
            Player playerTurn = players.removeFirst();
            PiecesType playerPieceType = playerTurn.getPiecesType();
            System.out.println("Player: " + playerTurn.getName() + " enter the cell: n,m:");
            Scanner sc = new Scanner(System.in);
            String cell = sc.nextLine();
            String[] cells = cell.split(",");
            int enteredRow = Integer.parseInt(cells[0]);
            int enteredCol = Integer.parseInt(cells[1]);
            boolean putPiece = board.putPiece(enteredRow, enteredCol, playerPieceType);
            if(!putPiece){
                System.out.println("Entered cell is already occupied. try again:");
                players.addFirst(playerTurn);
                continue;
            }else{
                cnt++;
            }
            if(board.gameWon(enteredRow,enteredCol)){
                noWinner = false;
                return playerTurn.getName();
            }else{
                if(cnt >= size*size){
                    break;
                }
                players.add(playerTurn);
            }
        }
        return "tie";
    }



}
