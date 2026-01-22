# Spring AI RAG QNA

This project demonstrates a **basic Retrieval-Augmented Generation (RAG)** implementation using **Spring Boot** and **Spring AI**.  

---


## Components

### 1. DocumentInitializer
- Runs on application startup
- Loads sample documents into the vector store
- Uses `@PostConstruct`

### 2. InMemoryVectorStore
- Stores documents and their embeddings
- Supports:
    - Adding documents
    - Similarity search using cosine similarity
- Uses `EmbeddingModel` from Spring AI

### 3. RagService
- Performs retrieval and generation
- Steps:
    1. Embed the user query
    2. Retrieve top-k similar documents
    3. Build a grounded prompt
    4. Query the LLM via `ChatClient`

### 4. AskController
- REST controller exposing `/ask`
- Accepts a question and returns an answer

### 5. Models
- `AskRequest` – input payload
- `AskResponse` – output payload

---

## How to Run the Application

### Prerequisites
- Java 17+
- Maven 3.8+
- An LLM provider API key (e.g. OpenAI)

---

### Step 1: Clone the Repository

```bash
git clone https://github.com/<your-username>/spring-ai-rag-qa.git
cd spring-ai-rag-qa
```
### Step 2: Configure API Key

This application requires an API key for the LLM and embedding model.

spring.ai.openai.api-key=your-api-key-here

### Step 3: Run the Application

Using Maven:

```bash
mvn spring-boot:run
```
Or from your IDE:
Import as a Spring Boot project
Run the main application class
The application will start on:
http://localhost:8080

### Step 4: Call the API
Using curl:
```bash

curl -X POST http://localhost:8080/ask \
  -H "Content-Type: application/json" \
  -d '{ "question": "What is Spring AI?" }'
```

## Technologies Used
- Java 17+
- Spring Boot
- Spring AI
- ChatClient
- EmbeddingModel
- REST (Spring Web)
