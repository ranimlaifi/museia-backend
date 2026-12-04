# Museia Backend

Backend application for **Museia**, an interactive chatbot designed to provide users with an engaging conversational experience.

## Overview

Museia Backend is a REST API developed with Java and Spring Boot. It manages chat sessions, processes user answers, and provides responses through predefined conversational logic.

## Tech Stack

- **Java 21**
- **Spring Boot**
- **Maven**
- **Spring Web MVC**
- **Spring Validation**
- **REST API**

## Project Structure

```text
museia-backend/
├── src/
│   ├── main/
│   │   ├── java/com/museia/museia_backend/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── exception/
│   │   │   ├── model/
│   │   │   ├── service/
│   │   │   └── MuseiaBackendApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .mvn/
├── pom.xml
├── mvnw
└── README.md
```

## Getting Started

### Prerequisites

- Java 21 or later
- Maven (optional, since Maven Wrapper is included)

### Run the application

Clone the repository:

```bash
git clone https://github.com/ranimlaifi/museia-backend.git
cd museia-backend
```

Run with Maven Wrapper:

**Windows:**
```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8081
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/chat/test` | Check whether the API is running |
| POST | `/api/chat/start` | Start a new chat session |
| POST | `/api/chat/{sessionId}/answer` | Submit an answer |
| DELETE | `/api/chat/exit/{sessionId}` | Exit a chat session |

## Testing

Run the tests using:

```bash
./mvnw test
```

On Windows:

```bash
mvnw.cmd test
```

## Future Improvements

- Integration with an external AI API
- More advanced conversational responses
- Improved session management
- Additional chatbot features

## Author

**Ranim Laifi**

---

*Museia Backend – Powering intelligent conversations.*