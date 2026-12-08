package checkers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    @Test
    public void testParseMove() {
        Move move = Move.parse("A3-B4");

        assertEquals(2, move.fromRow);
        assertEquals(0, move.fromCol);
        assertEquals(3, move.toRow);
        assertEquals(1, move.toCol);
    }

    @Test
    public void testInvalidMoveFormat() {
        assertThrows(IllegalArgumentException.class,
                () -> Move.parse("A9-B4"));

        assertThrows(IllegalArgumentException.class,
                () -> Move.parse("ABC"));
    }

    @Test
    public void testNormalMove() {
        Game game = new Game();
        Board board = game.getBoard();

        assertEquals(Color.WHITE, game.getTurn());

        game.makeMove(Color.WHITE, Move.parse("A3-B4"));

        assertNull(board.getPiece(2, 0));
        assertEquals(Color.WHITE, board.getPiece(3, 1).getColor());
        assertEquals(Color.BLACK, game.getTurn());

        game.makeMove(Color.BLACK, Move.parse("B6-A5"));

        assertNull(board.getPiece(5, 1));
        assertEquals(Color.BLACK, board.getPiece(4, 0).getColor());
        assertEquals(Color.WHITE, game.getTurn());
    }

    @Test
    public void testWrongTurn() {
        Game game = new Game();

        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.BLACK, Move.parse("B6-A5")));

        assertEquals(Color.WHITE, game.getTurn());
    }

    @Test
    public void testInvalidMove() {
        Game game = new Game();

        // Ruch pionkiem przeciwnika
        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.WHITE, Move.parse("B6-A5")));

        // Ruch na zajete pole
        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.WHITE, Move.parse("A1-B2")));

        // Ruch na jasne pole
        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.WHITE, Move.parse("A3-A4")));

        // Ruch poza plansze
        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.WHITE, new Move(2, 0, 3, -1)));

        assertEquals(Color.WHITE, game.getTurn());
    }

    @Test
    public void testBackwardMove() {
        Game game = new Game();

        game.makeMove(Color.WHITE, Move.parse("A3-B4"));
        game.makeMove(Color.BLACK, Move.parse("B6-A5"));

        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.WHITE, Move.parse("B4-A3")));

        assertEquals(Color.WHITE, game.getTurn());
    }

    @Test
    public void testCapture() {
        Game game = new Game();
        Board board = game.getBoard();

        game.makeMove(Color.WHITE, Move.parse("A3-B4"));
        game.makeMove(Color.BLACK, Move.parse("D6-C5"));
        game.makeMove(Color.WHITE, Move.parse("B4-D6"));

        assertNull(board.getPiece(3, 1));
        assertNull(board.getPiece(4, 2));
        assertEquals(Color.WHITE, board.getPiece(5, 3).getColor());
        assertEquals(Color.BLACK, game.getTurn());
    }

    @Test
    public void testBackwardCapture() {
        Game game = new Game();
        Board board = game.getBoard();

        game.makeMove(Color.WHITE, Move.parse("A3-B4"));
        game.makeMove(Color.BLACK, Move.parse("D6-C5"));
        game.makeMove(Color.WHITE, Move.parse("B4-D6"));
        game.makeMove(Color.BLACK, Move.parse("F6-E5"));
        game.makeMove(Color.WHITE, Move.parse("D6-F4"));

        assertNull(board.getPiece(5, 3));
        assertNull(board.getPiece(4, 4));
        assertEquals(Color.WHITE, board.getPiece(3, 5).getColor());
        assertEquals(Color.BLACK, game.getTurn());
    }

    @Test
    public void testInvalidCapture() {
        Game game = new Game();

        assertThrows(IllegalArgumentException.class,
                () -> game.makeMove(Color.WHITE, Move.parse("A3-C5")));

        assertEquals(Color.WHITE, game.getTurn());
    }
}