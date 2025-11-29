package com.websocket;

import static java.lang.System.out;

import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

public class Main {

  private static final String SERVER_URL = "ws://localhost:8080/ws-chat";

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Крок 1: Запитуємо ім'я користувача
    out.print("Введіть ваше ім'я: ");
    String username = scanner.nextLine();

    // Крок 2: Створюємо WebSocket клієнт
    StandardWebSocketClient webSocketClient = new StandardWebSocketClient();
    WebSocketStompClient stompClient = new WebSocketStompClient(webSocketClient);
    stompClient.setMessageConverter(new MappingJackson2MessageConverter());

    // Крок 3: Підключаємося до сервера
    ChatSessionHandler sessionHandler = new ChatSessionHandler(username);
    CompletableFuture<StompSession> sessionFuture =
        stompClient.connectAsync(SERVER_URL, sessionHandler);

    try {
      // Чекаємо на встановлення з'єднання
      StompSession session = sessionFuture.get();

      // Крок 4: Основний цикл читання повідомлень
      String input;
      while (true) {
        input = scanner.nextLine();

        if ("exit".equalsIgnoreCase(input)) {
          out.println("👋 Вихід...");
          session.disconnect();
          break;
        }

        if (!input.trim().isEmpty()) {
          sessionHandler.sendMessage(input);
        }
      }

    } catch (Exception e) {
      System.err.println("❌ Помилка підключення: " + e.getMessage());
      e.printStackTrace();
    } finally {
      scanner.close();
    }
  }
}
