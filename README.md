# SpringAI ChatBot

A simple chatbot built with Spring Boot and Spring AI using Ollama.

## Prerequisites

- Java 25
- Maven
- Ollama with llama3.2 model

## Setup

1. Install and start Ollama:
```bash
ollama pull llama3.2
ollama serve
```

2. Run the application:
```bash
mvn spring-boot:run
```

## Usage

- Web UI: http://localhost:8080
- API: POST /api/chat with message in request body

## Configuration

Edit `application.yml` to change:
- Ollama model
- Server port
- AI parameters