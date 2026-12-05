package checkers;

public class Field {
    private final boolean dark;
    private Piece piece;

    public Field(boolean dark) {
        this.dark = dark;
    }

    public boolean isDark() {
        return dark;
    }

    public Piece getPiece() {
        return piece;
    }

    void setPiece(Piece piece) {
        this.piece = piece;
    }
}
