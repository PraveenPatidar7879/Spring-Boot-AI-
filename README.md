# Spring Boot AI Chatbot

This project is a Spring Boot application (Java 17) that provides a REST API and a web interface for chatting with an AI (OpenAI GPT).

## Features
- Web chat interface at [http://localhost:8080/index.html](http://localhost:8080/index.html)
- REST endpoint for chat
- Integration with OpenAI API

## Requirements
- Java 17
- Maven
- OpenAI API key

## Setup
1. Add your OpenAI API key to `src/main/resources/application.properties`:
   ```properties
   openai.api-key=YOUR_OPENAI_API_KEY
   ```
2. Build and run the project:
   ```bash
   mvn spring-boot:run
   ```
3. Open the chat web page in your browser:
   - [http://localhost:8080/index.html](http://localhost:8080/index.html)
   - Or simply [http://localhost:8080/](http://localhost:8080/) (auto-redirects)
4. You can also use the `/api/chat` endpoint to send messages via POST requests.

---
