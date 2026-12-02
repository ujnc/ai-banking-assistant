# AI Banking Assistant

An independent portfolio project showing how a Java/Spring Boot application can connect to a generative AI model through Spring AI. It provides a REST endpoint for general banking questions.

> **Demo and safety notice:** This application is not a bank and is not connected to real financial accounts. Use mock/non-sensitive questions only. Responses are general information, not financial, investment, tax, or legal advice. Never submit passwords, PINs, card numbers, or personal financial information.

## Technology
- Java 17
- Spring Boot 3.4
- Spring AI 1.0
- OpenAI chat model (gpt-4o-mini by default)
- Spring Web and Bean Validation
- JUnit 5, Mockito, MockMvc
- Maven and GitHub Actions

## Architecture
Client (Postman / curl) -> ChatController -> BankingAssistantService -> Spring AI ChatClient -> OpenAI chat model -> ChatResponse.

## API
**POST** /api/chat

Request:
{
  "question": "What is the difference between a checking and savings account?"
}

The response contains an AI-generated answer and a demo disclaimer. Exact wording varies.

## Run locally
Prerequisites: JDK 17, Maven 3.9+, and an OpenAI API key.

Set the key as an environment variable. Never put a real key in source code or commit it.

macOS / Linux:
    export OPENAI_API_KEY="your-key"

Windows PowerShell:
    $env:OPENAI_API_KEY="your-key"

Start:
    mvn spring-boot:run

The API runs at http://localhost:8080/api/chat. Health check: http://localhost:8080/actuator/health.

Try with curl:
    curl -X POST http://localhost:8080/api/chat -H "Content-Type: application/json" -d '{"question":"What is compound interest?"}'

Run tests:
    mvn clean verify

Controller tests mock the assistant service, so they do not call the external AI provider.

## What this project demonstrates
1. Building REST APIs with Spring Boot.
2. Validating JSON requests with Jakarta Bean Validation.
3. Using dependency injection and a service layer.
4. Integrating a chat model through Spring AI ChatClient.
5. Keeping API credentials outside source control.
6. Testing web endpoints with MockMvc and Mockito.
7. Automating builds with GitHub Actions.

## Planned enhancements
- Add an Angular chat interface.
- Add retrieval-augmented generation (RAG) over curated public banking FAQs.
- Add conversation history with explicit session handling.
- Add rate limiting, authentication, and structured observability before exposing the demo publicly.

## Disclaimer
This repository is an educational portfolio demo. It does not implement real banking operations, account access, payments, or regulated financial advice.
