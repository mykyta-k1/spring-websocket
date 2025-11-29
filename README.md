# WebSocket Chat Application

This project demonstrates a real-time chat application built using Spring Boot and WebSocket with STOMP protocol. The application consists of two separate components: a server that manages WebSocket connections and message routing, and a terminal-based client that allows users to participate in chat conversations.

## Project Overview

The application showcases the fundamentals of WebSocket communication in Java, including connection establishment, message subscription patterns, and real-time bidirectional communication between multiple clients through a central server. The implementation uses STOMP (Simple Text Oriented Messaging Protocol) over WebSocket to provide a structured messaging framework with publish-subscribe capabilities.

## Architecture

The system follows a client-server architecture where the server acts as a message broker, receiving messages from clients and broadcasting them to all connected participants. Clients establish WebSocket connections to the server, subscribe to message topics, and can both send and receive messages in real-time.

### Communication Flow

When a client sends a message, it is transmitted to the server at the application destination `/app/send`. The server processes this message through a controller method and publishes it to the broker topic `/topic/messages`. All clients subscribed to this topic receive the message immediately, enabling real-time group communication.

## Projects

### chat-server

The server component is a Spring Boot application that provides WebSocket endpoints and manages message routing between connected clients.

**Key Components:**

The `WebSocketConfig` class establishes the WebSocket infrastructure by registering the `/ws-chat` endpoint for client connections and configuring the message broker with application destination prefix `/app` and broker destination prefix `/topic`. This configuration enables the separation between client-to-server messages and server-to-client broadcasts.

The `ChatController` class handles incoming messages from clients through the `@MessageMapping("/send")` annotation and forwards them to all subscribers via the `@SendTo("/topic/messages")` annotation. This simple controller demonstrates the ease of implementing publish-subscribe messaging patterns with Spring WebSocket.

The `ChatMessage` record serves as the data transfer object, containing the username and message content that clients exchange.

**Technology Stack:**
- Spring Boot 3.2.12
- Spring WebSocket with STOMP support
- Embedded Tomcat server
- Jackson for JSON serialization

### chat-client

The client component is a terminal-based Java application that connects to the chat server and provides a command-line interface for users to participate in conversations.

**Key Components:**

The `ChatClientMain` class serves as the entry point, prompting users for their username and establishing the WebSocket connection to the server. It maintains the main loop that reads user input from the console and sends messages to the server until the user types "exit" to disconnect.

The `ChatSessionHandler` implements the `StompSessionHandler` interface to manage the WebSocket session lifecycle. When the connection is established, it automatically subscribes to the `/topic/messages` destination to receive broadcast messages. The handler processes incoming messages and displays them in the terminal with the format `[username]: message content`. It also provides the `sendMessage` method that constructs `ChatMessage` objects and transmits them to the server's application destination.

The client uses the same `ChatMessage` record structure as the server to ensure proper JSON serialization and deserialization of messages.

**Technology Stack:**
- Spring WebSocket Client
- Spring Messaging
- Jackson for JSON processing
- Standard Java I/O for console interaction

## Prerequisites

To build and run this application, you need Java Development Kit version 17 or higher and Apache Maven version 3.6 or higher installed on your system.

## Building the Projects

Navigate to each project directory separately and execute the Maven package command to compile the source code and create executable JAR files.

For the server project, run `mvn clean package` in the chat-server directory. This will generate `chat-server.jar` in the target folder.

For the client project, run `mvn clean package` in the chat-client directory. This will generate `chat-client.jar` in the target folder.

The Maven build process compiles all source files, resolves dependencies, and packages everything into self-contained JAR files that include all required libraries.

## Running the Application

Start the server first by executing `java -jar target/chat-server.jar` from the chat-server directory. The server will start on port 8080 and begin listening for WebSocket connections at `ws://localhost:8080/ws-chat`. You should see console output indicating that the Tomcat server has started successfully.

Once the server is running, you can launch multiple client instances by executing `java -jar target/chat-client.jar` from the chat-client directory in separate terminal windows. Each client will prompt you to enter a username. After entering your username, the client establishes a connection to the server and subscribes to the message topic. You can then type messages and press Enter to send them to all connected users.

To exit a client session, type "exit" and press Enter. This will gracefully disconnect the WebSocket session and terminate the client application.

## Usage Example

After starting the server and connecting with a client using the username "Alice", you can immediately begin sending messages. Any text you type will be broadcast to all connected clients, including yourself. If another user named "Bob" connects from a different terminal, both Alice and Bob will see each other's messages in real-time.

The console output for received messages follows the format `[username]: message content`, making it easy to identify who sent each message. This simple format provides clear communication without unnecessary complexity.

## Configuration

The server runs on port 8080 by default. To change this port, create an `application.properties` file in the server's resources directory and add the property `server.port=your_desired_port`. Remember to update the client's server URL accordingly if you change the port.

The client connects to `ws://localhost:8080/ws-chat` by default. If your server is running on a different host or port, you can modify the `SERVER_URL` constant in the `ChatClientMain` class before building the client JAR.

## Technical Details

The application uses the STOMP protocol over WebSocket to provide a structured messaging framework. STOMP defines a set of commands such as CONNECT, SUBSCRIBE, SEND, and MESSAGE that standardize the communication between clients and server. This abstraction layer simplifies the implementation compared to using raw WebSocket connections.

The server employs an in-memory message broker provided by Spring's simple broker implementation. This broker maintains subscriptions and routes messages to appropriate destinations without requiring external message queue systems. For production applications with higher scalability requirements, you could replace the simple broker with external message brokers such as RabbitMQ or Apache Kafka.

Message serialization and deserialization are handled automatically by Jackson, which converts ChatMessage objects to JSON for transmission and parses incoming JSON back into ChatMessage objects. This ensures type-safe communication between clients and server.

## Learning Objectives

This project demonstrates several important concepts in modern web application development. It shows how WebSocket technology enables real-time bidirectional communication, which is essential for interactive applications such as chat systems, live notifications, collaborative editing tools, and real-time dashboards.

The implementation illustrates the publish-subscribe messaging pattern, where clients subscribe to topics and receive all messages published to those topics. This pattern decouples message producers from consumers and enables efficient one-to-many communication.

The project also showcases Spring Boot's powerful abstractions for WebSocket communication, demonstrating how annotations such as `@MessageMapping` and `@SendTo` simplify the development of message-driven applications. The configuration approach using `WebSocketMessageBrokerConfigurer` provides a clear separation between infrastructure setup and business logic.

## Future Enhancements

This basic implementation can be extended in numerous ways to add functionality and improve user experience. Possible enhancements include adding message persistence to a database, implementing private messaging between specific users, creating multiple chat rooms with separate topics, adding user authentication and authorization, implementing typing indicators to show when other users are composing messages, adding message timestamps and formatting, and creating a graphical user interface for the client instead of the terminal-based interface.

## License

This project is provided as an educational example for learning WebSocket and STOMP protocols with Spring Boot.
