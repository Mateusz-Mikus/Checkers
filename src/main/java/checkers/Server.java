package checkers;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Server {
    private final Game game = new Game();
    private final Socket[] sockets = new Socket[2];
    private final PrintWriter[] outputs = new PrintWriter[2];
    private boolean running = true;

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = args.length > 0 ? Integer.parseInt(args[0]) : 5000;
        new Server().start(port);
    }

    public void start(int port) throws IOException, InterruptedException {
        try (ServerSocket listener = new ServerSocket(port)) {
            System.out.println("Serwer nasluchuje na porcie " + listener.getLocalPort());

            sockets[0] = listener.accept();
            outputs[0] = new PrintWriter(sockets[0].getOutputStream(), true, StandardCharsets.UTF_8);
            outputs[0].println("Twoj kolor: WHITE. Czekaj na drugiego gracza.");

            sockets[1] = listener.accept();
            outputs[1] = new PrintWriter(sockets[1].getOutputStream(), true, StandardCharsets.UTF_8);
            outputs[1].println("Twoj kolor: BLACK.");

            for (PrintWriter output : outputs) {
                output.println("START");
                output.println(game.getBoard());
                output.println("TURA: " + game.getTurn());
            }

            Thread white = new Thread(() -> listen(0, Color.WHITE));
            Thread black = new Thread(() -> listen(1, Color.BLACK));

            white.start();
            black.start();

            white.join();
            black.join();

        } finally {
            stopGame();
        }
    }

    private void listen(int index, Color color) {
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(
                    sockets[index].getInputStream(), StandardCharsets.UTF_8));
            String text;
            while ((text = input.readLine()) != null) {
                synchronized (this) {
                    if (!running) return;
                    try {
                        Move move = Move.parse(text);
                        game.makeMove(color, move);

                        for (PrintWriter output : outputs) {
                            output.println("RUCH " + color + ": " + text.trim());
                            output.println(game.getBoard());
                            output.println("TURA: " + game.getTurn());
                        }
                    } catch (IllegalArgumentException e) {
                        outputs[index].println("BLAD: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            // Polaczenie zostalo przerwane.
        } finally {
            stopGame();
        }
    }

    private synchronized void stopGame() {
        if (!running) return;
        running = false;
        for (int i = 0; i < sockets.length; i++) {
            if (outputs[i] != null) {
                outputs[i].println("KONIEC POLACZENIA");
            }
            if (sockets[i] != null) {
                try {
                    sockets[i].close();
                } catch (IOException e) {
                    // Nie udalo sie zamknac gniazda.
                }
            }
        }
    }
}