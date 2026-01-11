package Model;

public class Player {
    private String name;
    private PiecesType piecesType;

    public Player(String name, PiecesType piecesType) {
        this.name = name;
        this.piecesType = piecesType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PiecesType getPiecesType() {
        return piecesType;
    }

    public void setPiecesType(PiecesType piecesType) {
        this.piecesType = piecesType;
    }
}
