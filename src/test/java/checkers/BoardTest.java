package checkers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    public void testInitialBoard() {
        Board board = new Board();

        int white = 0;
        int black = 0;
        int dark = 0;

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                Field field = board.getField(row, col);
                Piece piece = field.getPiece();

                assertEquals((row + col) % 2 == 0, field.isDark());

                if (field.isDark()) {
                    dark++;
                }

                if (piece != null) {
                    assertTrue(field.isDark());

                    if (piece.getColor() == Color.WHITE) {
                        white++;
                        assertTrue(row < 3);
                    } else {
                        black++;
                        assertTrue(row >= 5);
                    }
                }
            }
        }

        assertEquals(12, white);
        assertEquals(12, black);
        assertEquals(32, dark);
    }

    @Test
    public void testIsInside() {
        Board board = new Board();

        assertTrue(board.isInside(0, 0));
        assertTrue(board.isInside(7, 7));

        assertFalse(board.isInside(-1, 0));
        assertFalse(board.isInside(0, -1));
        assertFalse(board.isInside(8, 0));
        assertFalse(board.isInside(0, 8));
    }

    @Test
    public void testSetPiece() {
        Board board = new Board();

        Piece piece = board.getPiece(2, 0);

        board.setPiece(3, 1, piece);
        board.setPiece(2, 0, null);

        assertSame(piece, board.getPiece(3, 1));
        assertNull(board.getPiece(2, 0));
    }

    @Test
    public void testOppositeColor() {
        assertEquals(Color.BLACK, Color.WHITE.opposite());
        assertEquals(Color.WHITE, Color.BLACK.opposite());
    }
}