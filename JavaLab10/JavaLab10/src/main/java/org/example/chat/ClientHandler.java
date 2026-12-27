package org.example.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ClientHandler implements Runnable {

    private static final Logger logger =
            LoggerFactory.getLogger(ClientHandler.class);

    private static final Map<String, ClientHandler> clients =
            new ConcurrentHashMap<>();

    private final Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String nickname;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            out = new PrintWriter(socket.getOutputStream(), true);

            out.println("ENTER_NICKNAME");

            nickname = in.readLine();

            if (nickname == null || nickname.isBlank()) {
                return;
            }

            nickname = nickname.trim();

            if (clients.putIfAbsent(nickname, this) != null) {
                out.println("ERROR: Nickname already taken");
                return;
            }

            logger.info("User connected: {}", nickname);
            out.println("CONNECTED");

            broadcastSystemMessage(nickname + " подключился к чату");

            String line;

            while ((line = in.readLine()) != null) {
                handleMessage(line);
            }

        } catch (IOException e) {
            logger.warn("Connection error for user {}", nickname, e);

        } finally {
            if (nickname != null) {
                clients.remove(nickname, this);
                broadcastSystemMessage(nickname + " покинул чат");
                logger.info("User disconnected: {}", nickname);
            }

            try {
                socket.close();
            } catch (IOException e) {
                logger.error("Error closing client socket", e);
            }
        }
    }

    private void handleMessage(String line) {
        if (line.equals("LIST")) {
            sendUserList();
            return;
        }

        if (line.equals("DISCONNECT")) {
            try {
                socket.close();
            } catch (IOException e) {
                logger.error("Error disconnecting user {}", nickname, e);
            }
            return;
        }

        if (line.startsWith("PRIVATE|")) {
            String[] parts = line.split("\\|", 3);

            if (parts.length == 3) {
                sendPrivateMessage(parts[1], parts[2]);
            } else {
                out.println("ERROR: Invalid private message");
            }

            return;
        }

        if (line.startsWith("ALL|")) {
            String text = line.substring(4);
            broadcastMessage(text);
            return;
        }

        out.println("ERROR: Unknown command");
    }

    private void sendUserList() {
        String users = String.join(", ", clients.keySet());
        out.println("USERS|" + users);
    }

    private void sendPrivateMessage(String recipient, String text) {
        ClientHandler target = clients.get(recipient);

        if (target == null) {
            out.println("ERROR: User not found");
            return;
        }

        Message message = new Message(nickname, recipient, text);

        logger.info("Incoming message: sender={}, recipient={}, text={}",
                nickname, recipient, text);

        target.out.println(message);
        out.println("SENT: " + message);
    }

    private void broadcastMessage(String text) {
        Message message = new Message(nickname, "ALL", text);

        logger.info("Incoming message: sender={}, recipient=ALL, text={}",
                nickname, text);

        for (ClientHandler client : clients.values()) {
            client.out.println(message);
        }
    }

    private void broadcastSystemMessage(String text) {
        for (ClientHandler client : clients.values()) {
            client.out.println("[SERVER]: " + text);
        }
    }
}
