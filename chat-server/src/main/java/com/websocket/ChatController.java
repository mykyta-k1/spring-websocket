package com.websocket;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

  @SendTo("/topic/messages")
  @MessageMapping("/send")
  public ChatMessage sendMessage(ChatMessage message) {
    return message;
  }

}
