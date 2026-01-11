import Model.PiecesType;

public class Board {
    private int size;
    private PiecesType[][] board;

    public Board(int size) {
        this.size = size;
        this.board = new PiecesType[size][size];
    }

    public boolean putPiece(int row,int col, PiecesType piecesType){
        if(board[row][col] == null){
            board[row][col] = piecesType;
            return true;
        }
        return false;
    }

    public boolean gameWon(int row,int col){
        boolean hori = true, ver = true, dia1 = true, dia2 = true;
        for(int i=0;i<size;i++){
            if(board[row][i] == null || board[row][i] != board[row][col]){
                hori = false;
            }
        }
        for(int i=0;i<size;i++){
            if(board[i][col] == null || board[i][col] != board[row][col]){
                ver = false;
            }
        }
        for(int i=0;i<size;i++){
            if(board[i][i] == null || board[i][i] != board[row][col]){
                dia1 = false;
            }
        }
        for(int i=0;i<size;i++){
            if(board[i][size-i-1] == null || board[i][size-i-1] != board[row][col]){
                dia2 = false;
            }
        }

        return hori || ver || dia1 || dia2;
    }

    public void printBoard(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j] == null){
                    System.out.print(" ");
                }else{
                    System.out.print(board[i][j]);
                }
                if(j != size - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
        }
    }
}
