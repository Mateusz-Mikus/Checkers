package checkers;

public class Game {
    private final Board board;
    private Color turn = Color.WHITE;

    public Game() {
        this.board = new Board();
    }

    public Board getBoard() {
        return board;
    }

    public Color getTurn() {
        return turn;
    }

    public void makeMove(Color player, Move move) {

        // Sprawdzenie tury gracza
        if (player != turn) {
            throw new IllegalArgumentException("To nie twoja tura.");
        }

        int fromRow = move.fromRow;
        int fromCol = move.fromCol;
        int toRow = move.toRow;
        int toCol = move.toCol;

        // Sprawdzenie, czy pola znajduja sie na planszy
        if (!board.isInside(fromRow, fromCol)
                || !board.isInside(toRow, toCol)) {
            throw new IllegalArgumentException("Pole poza plansza.");
        }

        // Pobranie pionka
        Piece piece = board.getPiece(fromRow, fromCol);

        // Sprawdzenie, czy pionek nalezy do gracza
        if (piece == null || piece.getColor() != player) {
            throw new IllegalArgumentException("Wybierz swoj pionek.");
        }

        // Sprawdzenie pola docelowego
        if (!board.getField(toRow, toCol).isDark()
                || board.getPiece(toRow, toCol) != null) {
            throw new IllegalArgumentException("Pole musi byc ciemne i wolne.");
        }

        int rowDifference = toRow - fromRow;
        int colDifference = toCol - fromCol;

        // Kierunek poruszania sie pionka
        int forward;

        if (player == Color.WHITE) {
            forward = 1;
        } else {
            forward = -1;
        }

        // Zwykly ruch
        if (rowDifference == forward && Math.abs(colDifference) == 1) {
            // Ruch jest poprawny.

            // Bicie pionka
        } else if (Math.abs(rowDifference) == 2
                && Math.abs(colDifference) == 2) {

            int middleRow = (fromRow + toRow) / 2;
            int middleCol = (fromCol + toCol) / 2;

            Piece captured = board.getPiece(middleRow, middleCol);

            if (captured == null || captured.getColor() == player) {
                throw new IllegalArgumentException("Niepoprawne bicie.");
            }

            // Usuniecie zbitego pionka
            board.setPiece(middleRow, middleCol, null);

        } else {
            throw new IllegalArgumentException("Niedozwolony ruch.");
        }

        // Przeniesienie pionka
        board.setPiece(toRow, toCol, piece);
        board.setPiece(fromRow, fromCol, null);

        // Zmiana tury
        turn = turn.opposite();
    }
}



