package checkers;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        if (args.length > 0) {
            host = args[0];
        }
        if (args.length > 1) {
            port = Integer.parseInt(args[1]);
        }

        try (Socket socket = new Socket(host, port)) {
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true, StandardCharsets.UTF_8);

            System.out.println("Polaczono z serwerem.");
            System.out.println("Wpisz ruch np. A3-B4 lub /quit, aby wyjsc.");

            Thread sender = new Thread(() ->{
                Scanner scanner = new Scanner(System.in);

                while (scanner.hasNextLine()) {
                    String move = scanner.nextLine();

                    if (move.equals("/quit")) {
                        break;
                    }

                    output.println(move);
                }

                try {
                    socket.shutdownOutput();
                } catch (IOException e) {
                    // Polaczenie zostalo przerwane.
                }
            });

            sender.setDaemon(true);
            sender.start();

            String message;
            while ((message = input.readLine()) != null) {
                System.out.println(message);
            }

            System.out.println("Rozlaczono z serwerem.");

        } catch (IOException e) {
            System.out.println("Blad polaczenia: " + e.getMessage());
        }
    }
}