# groqchat

> Small Spring Boot example that uses Spring AI (OpenAI/Groq) to provide a chat endpoint.

## Summary

`groqchat` is a minimal Spring Boot application demonstrating how to call a model via Spring AI. It exposes a single HTTP endpoint that accepts a short JSON payload and returns the model's text response.

## API

- POST /ai/chat
  - Content-Type: `application/json`
  - Request body: `{ "userInput": "Hello" }`
  - Response: plain text body with the model reply (HTTP 200)

Example using `curl`:

```bash
curl -X POST http://localhost:4000/ai/chat \
  -H "Content-Type: application/json" \
  -d '{"userInput":"Hello, how are you?"}'
```

## Configuration

See `src/main/resources/application.example.yaml` for an example configuration.

Important properties (example):

```yaml
spring:
  ai:
    openai:
      api-key: your-groq-api-key-here
      base-url: https://api.groq.com/openai

server:
  port: 4000
```

You can provide the API key either by editing `application.yaml` or via environment variables. Spring Boot property `spring.ai.openai.api-key` maps to the environment variable `SPRING_AI_OPENAI_API_KEY`.

## Build and run

Build with Maven (wrapper):

```bash
./mvnw clean package
```

Run directly:

```bash
./mvnw spring-boot:run
# or
java -jar target/groqchat-0.0.1-SNAPSHOT.jar
```

## Notes

- The request payload is a simple record with a single field: `userInput`.
- The controller used is `com.example.groqchat.controller.AiController` which forwards the prompt to the configured `ChatClient`.
- The project targets Java 21 (see `pom.xml`).

### DTO

- The request DTO is `ChatRequest`, defined as a Java record in `src/main/java/com/example/groqchat/dto/ChatRequest.java`.
- The record is simple and looks like:

```java
public record ChatRequest(String userInput) {

}
```

- `AiController` accepts a `@RequestBody ChatRequest` for the `/ai/chat` endpoint and reads `userInput` to build the prompt.

### Spring AI integration

- This project uses Spring AI's `ChatClient` (provided by `spring-ai-starter-model-openai`) to send prompts to the model.
- `AiController` receives the JSON payload and uses a `ChatClient.Builder` to build a `ChatClient` instance.
- Key properties live under `spring.ai.openai.*` (see `application.example.yaml`). The API key can be provided via `spring.ai.openai.api-key` or the environment variable `SPRING_AI_OPENAI_API_KEY`.
- The `ChatClient` builder and model options (model id, temperature, base-url) are configured via Spring properties shown in `application.example.yaml`.

## Tests

Run tests with:

```bash
./mvnw test
```

## License

This repository contains example/demo code — add a license if you plan to reuse it.
