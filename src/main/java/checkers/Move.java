package checkers;
import java.util.Locale;

public class Move {
    public final int fromRow;
    public final int fromCol;
    public final int toRow;
    public final int toCol;

    public Move(int fromRow, int fromCol, int toRow, int toCol) {
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
    }

    public static Move parse(String text) {
        text = text.trim().toUpperCase(Locale.ROOT);

        if (!text.matches("[A-H][1-8]-[A-H][1-8]")) {
            throw new IllegalArgumentException("Invalid move format.");
        }

        int fromRow = text.charAt(1) - '1';
        int fromCol = text.charAt(0) - 'A';

        int toRow = text.charAt(4) - '1';
        int toCol = text.charAt(3) - 'A';

        return new Move(fromRow, fromCol, toRow, toCol);
    }
}
