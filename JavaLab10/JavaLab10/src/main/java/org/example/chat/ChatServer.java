package org.example.chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChatServer {

    private static final Logger logger =
            LoggerFactory.getLogger(ChatServer.class);

    private static final int PORT = 5000;

    private final ExecutorService threadPool =
            Executors.newCachedThreadPool();

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            logger.info("Chat server started on port {}", PORT);
            System.out.println("Сервер запущен на порту " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();

                logger.info("New client connected: {}",
                        clientSocket.getRemoteSocketAddress());

                threadPool.execute(
                        new ClientHandler(clientSocket)
                );
            }

        } catch (IOException e) {
            logger.error("Server error", e);
        } finally {
            threadPool.shutdown();
        }
    }

    public static void main(String[] args) {
        ChatServer server = new ChatServer();
        server.start();
    }
}