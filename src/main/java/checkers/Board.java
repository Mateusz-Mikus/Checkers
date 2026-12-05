package checkers;

public class Board {
    public static final int SIZE = 8;
    private final Field[][] fields = new Field[SIZE][SIZE];

    public Board() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                boolean dark = (row + col) % 2 == 0;
                fields[row][col] = new Field(dark);

                if (dark) {
                    if (row < 3) {
                        fields[row][col].setPiece(new Piece(Color.WHITE));
                    } else if (row >= 5) {
                        fields[row][col].setPiece(new Piece(Color.BLACK));
                    }
                }
            }
        }
    }

    public boolean isInside(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public Field getField(int row, int col) {
        return fields[row][col];
    }

    public Piece getPiece(int row, int col) {
        return getField(row, col).getPiece();
    }

    void setPiece(int row, int col, Piece piece) {
        getField(row, col).setPiece(piece);
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder();
        text.append("  A B C D E F G H\n");

        for (int row = SIZE - 1; row >= 0; row--) {
            text.append(row + 1).append(' ');

            for (int col = 0; col < SIZE; col++) {
                Field field = getField(row, col);
                Piece piece = field.getPiece();
                char symbol;

                if (piece != null) {
                    symbol = piece.getColor() == Color.WHITE ? 'W' : 'B';
                } else {
                    symbol = field.isDark() ? '.' : '-';
                }

                text.append(symbol).append(' ');
            }

            text.append('\n');
        }

        return text.toString();
    }
}