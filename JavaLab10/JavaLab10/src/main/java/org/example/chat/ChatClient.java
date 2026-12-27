package org.example.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Введите ваш никнейм: ");
            String nickname = scanner.nextLine().trim();

            if (nickname.isBlank()) {
                System.out.println("Никнейм не может быть пустым!");
                return;
            }

            try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
                 BufferedReader in = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(
                         socket.getOutputStream(), true)) {

                String response = in.readLine();

                if (!"ENTER_NICKNAME".equals(response)) {
                    System.out.println("Ошибка подключения к серверу.");
                    return;
                }

                out.println(nickname);

                response = in.readLine();

                if (!"CONNECTED".equals(response)) {
                    System.out.println(response);
                    return;
                }

                System.out.println("Вы подключились к чату!");
                System.out.println("Ваш никнейм: " + nickname);

                Thread listener = new Thread(() -> {
                    try {
                        String message;

                        while ((message = in.readLine()) != null) {
                            if (message.startsWith("USERS|")) {
                                System.out.println(
                                        "Подключённые пользователи: "
                                                + message.substring(6)
                                );
                            } else {
                                System.out.println(message);
                            }
                        }

                    } catch (IOException e) {
                        System.out.println("Соединение с сервером закрыто.");
                    }
                });

                listener.start();

                while (true) {
                    System.out.println();
                    System.out.println("===== МЕНЮ ЧАТА =====");
                    System.out.println("1. Личное сообщение");
                    System.out.println("2. Широковещательное сообщение");
                    System.out.println("3. Показать список пользователей");
                    System.out.println("0. Выйти из чата");
                    System.out.print("Ваш выбор: ");

                    String choice = scanner.nextLine();

                    switch (choice) {

                        case "1":
                            out.println("LIST");

                            System.out.println("Запрошен список пользователей.");
                            System.out.println("Посмотрите список в сообщениях чата.");

                            System.out.print("Введите никнейм получателя: ");
                            String recipient = scanner.nextLine().trim();

                            if (recipient.isBlank()) {
                                System.out.println("Никнейм не может быть пустым!");
                                break;
                            }

                            System.out.print("Введите сообщение: ");
                            String privateText = scanner.nextLine();

                            out.println("PRIVATE|" + recipient
                                    + "|" + privateText);
                            break;

                        case "2":
                            System.out.print("Введите сообщение: ");
                            String text = scanner.nextLine();

                            out.println("ALL|" + text);
                            break;

                        case "3":
                            out.println("LIST");
                            break;

                        case "0":
                            out.println("DISCONNECT");
                            System.out.println("Вы отключились от чата.");
                            return;

                        default:
                            System.out.println("Неверный пункт меню!");}
                }

            } catch (IOException e) {
                System.out.println("Не удалось подключиться к серверу: "
                        + e.getMessage());
            }

        }
    }
}