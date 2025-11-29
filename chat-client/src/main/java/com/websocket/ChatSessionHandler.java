package com.websocket;

import static java.lang.System.out;

import java.lang.reflect.Type;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;

public class ChatSessionHandler implements StompSessionHandler {

  private final String username;
  private StompSession stompSession;

  public ChatSessionHandler(String username) {
    this.username = username;
  }

  @Override
  public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
    this.stompSession = session;
    out.println("✅ Підключено до чату! Можете писати повідомлення.");
    out.println("Для виходу введіть 'exit'\n");
    session.subscribe("/topic/messages", this);
  }

  @Override
  public void handleException(
      StompSession session, StompCommand command, StompHeaders headers,
      byte[] payload, Throwable exception
  ) {
    out.println("❌ Помилка STOMP: " + exception.getMessage());
  }

  @Override
  public void handleTransportError(StompSession session, Throwable exception) {
    out.println("❌ Помилка з'єднання: " + exception.getMessage());
  }

  @Override
  public Type getPayloadType(StompHeaders headers) {
    return ChatMessage.class;
  }

  @Override
  public void handleFrame(StompHeaders headers, Object payload) {
    ChatMessage message = (ChatMessage) payload;
    out.printf("[%s]: %s%n", message.username(), message.content());
  }

  public void sendMessage(String content) {
    if (stompSession != null && stompSession.isConnected()) {
      ChatMessage message = new ChatMessage(username, content);
      stompSession.send("/app/send", message);
    } else {
      out.println("❌ З'єднання втрачене. Неможливо надіслати повідомлення.");
    }
  }

  public StompSession getSession() {
    return stompSession;
  }
}