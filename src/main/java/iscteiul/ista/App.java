package iscteiul.ista;

import com.sun.net.httpserver.HttpServer;
import iscteiul.ista.battleship.Tasks;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {
    public static void main(String[] args) {
        System.out.printf("\n***  Battleship Game ***\n");

        if (System.console() != null) {
            Tasks.taskB();
            return;
        }

        try {
            int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "3000"));
            startHealthServer(port);
            System.out.println("Running in cloud/non-interactive mode. HTTP server listening on port " + port);
            Thread.currentThread().join();
        } catch (Exception e) {
            System.err.println("Error starting cloud mode: " + e.getMessage());
        }
    }

    private static void startHealthServer(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", port), 0);
        server.createContext("/", exchange -> {
            byte[] body = "Battleship service is running (CLI game; use docker run -it for interactive play).".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "text/plain; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });
        server.setExecutor(null);
        server.start();
    }
}
