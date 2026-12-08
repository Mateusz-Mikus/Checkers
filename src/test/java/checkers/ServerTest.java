package checkers;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {

    @Test
    public void testServer() throws IOException {

        try (Socket white = new Socket("localhost", 5000);
             Socket black = new Socket("localhost", 5000)) {

            BufferedReader whiteInput = new BufferedReader(
                    new InputStreamReader(white.getInputStream(), StandardCharsets.UTF_8));

            BufferedReader blackInput = new BufferedReader(
                    new InputStreamReader(black.getInputStream(), StandardCharsets.UTF_8));

            PrintWriter whiteOutput = new PrintWriter(
                    white.getOutputStream(), true, StandardCharsets.UTF_8);

            PrintWriter blackOutput = new PrintWriter(
                    black.getOutputStream(), true, StandardCharsets.UTF_8);

            // Rozpoczecie gry
            assertEquals("Twoj kolor: WHITE. Czekaj na drugiego gracza.", whiteInput.readLine());
            assertEquals("Twoj kolor: BLACK.", blackInput.readLine());

            assertEquals("START", whiteInput.readLine());
            assertEquals("START", blackInput.readLine());

            Board board = new Board();

            // Poczatkowa plansza
            for (String line : board.toString().split("\n")) {
                assertEquals(line, whiteInput.readLine());
                assertEquals(line, blackInput.readLine());
            }

            assertEquals("", whiteInput.readLine());
            assertEquals("", blackInput.readLine());

            assertEquals("TURA: WHITE", whiteInput.readLine());
            assertEquals("TURA: WHITE", blackInput.readLine());

            // Niepoprawny ruch czarnych
            blackOutput.println("B6-A5");

            assertEquals("BLAD: To nie twoja tura.", blackInput.readLine());

            // Poprawny ruch bialych
            whiteOutput.println("A3-B4");

            board.setPiece(3, 1, board.getPiece(2, 0));
            board.setPiece(2, 0, null);

            assertEquals("RUCH WHITE: A3-B4", whiteInput.readLine());
            assertEquals("RUCH WHITE: A3-B4", blackInput.readLine());

            // Plansza po ruchu
            for (String line : board.toString().split("\n")) {
                assertEquals(line, whiteInput.readLine());
                assertEquals(line, blackInput.readLine());
            }

            assertEquals("", whiteInput.readLine());
            assertEquals("", blackInput.readLine());

            assertEquals("TURA: BLACK", whiteInput.readLine());
            assertEquals("TURA: BLACK", blackInput.readLine());

            // Zakonczenie gry
            white.shutdownOutput();

            assertEquals("KONIEC POLACZENIA", whiteInput.readLine());
            assertEquals("KONIEC POLACZENIA", blackInput.readLine());
        }
    }
}