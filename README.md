# SpringAI ChatBot

A simple chatbot built with Spring Boot and Spring AI using Ollama.

## Prerequisites

- Java 25/21/17 (Just that these are the stable versions, I have used 25, the newest that comes with LTS version)  
- Maven
- Ollama with llama3.2 model // You can use your own model too. 
I have restricted myself with Ollama as it wont cost me a peny, We can do the same using OpenAI API, other service providers too, but that requires you to have tokens.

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
- Basic UI has be added to resource folder which will be mostly removed and added in a separate frontend part coming forth

## Configuration

Edit `application.yml` to change:
- Ollama model
- Server port
- AI parameters
