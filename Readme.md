# AI Interview Copilot

An AI-powered system that simulates real technical interviews by providing **progressive hints**, **code evaluation**, and **performance tracking**.

---

# Problem Statement

Practicing DSA alone lacks:

* Real-time feedback
* Interview-style guidance
* Structured evaluation

This project solves that by introducing an **AI-driven interviewer system**.

---

# ⚙️ Tech Stack

* **Backend:** Java + Spring Boot
* **Database:** H2 (for rapid development)
* **AI Integration:** OpenAI API
* **Architecture:** Service-Controller pattern

---

# 🏗️ System Architecture

```
Client (Postman / Frontend)
        ↓
Controller Layer
        ↓
Service Layer
   ├── PromptService
   ├── AIService
        ↓
LLM API (OpenAI)
        ↓
Database (H2)
```

---

# 📅 Progress So Far

---

## ✅ Day 1: Backend Foundation

### Features Implemented

* REST APIs for problem retrieval and session creation
* Database schema design
* Data seeding using `CommandLineRunner`

### Key APIs

* `GET /problems` → Fetch all problems
* `GET /problems/{id}` → Fetch problem details
* `POST /session` → Create interview session

### Design Decisions

* Used **session-based architecture** to track user progress
* Started with H2 for faster iteration

---

## ✅ Day 2: AI Hint Engine

### Features Implemented

* Multi-level hint system (Level 1 → Level 3)
* Prompt engineering for controlled AI responses
* Integration with OpenAI API

### Key API

* `POST /ai/hint`

### Hint Strategy

| Level | Type          | Example               |
| ----- | ------------- | --------------------- |
| 1     | Conceptual    | "Think about hashing" |
| 2     | Directional   | "Store complements"   |
| 3     | Near solution | "Use hashmap"         |

### Design Decisions

* Introduced **PromptService** for prompt construction
* Introduced **AIService** for LLM communication
* Separated prompt logic from execution

---

## ✅ Day 3: Evaluation Engine

### Features Implemented

* Code submission tracking
* AI-based evaluation engine
* Structured feedback generation

### Key API

* `POST /ai/evaluate`

### Evaluation Criteria

* Correctness
* Time Complexity
* Space Complexity
* Edge Cases
* Code Quality

### Data Model Additions

* **Submission**
* **Feedback**

### Workflow

```
User Code → Submission Saved → AI Evaluation → Feedback Stored → Response Returned
```

---

# 🧩 Core Design Principles

* **Separation of Concerns**

    * Prompt generation vs AI execution
* **Extensibility**

    * Easily add new AI modes (LLD, system design)
* **Scalability**

    * Session-based tracking enables analytics

---

# 🔐 Security & Configuration

* Used Spring profiles to manage environment-specific configs
* API keys stored in `application-dev.properties`
* Sensitive configs excluded via `.gitignore`

---

# 🧠 Key Learning Highlights

* Prompt engineering for controlled AI outputs
* Designing AI systems beyond simple chat interfaces
* Structuring backend for extensibility and maintainability
* Handling real-world issues like dependency conflicts and config management

---

# 🚀 Upcoming Features

* Interview Mode (AI asks follow-up questions)
* Weak topic detection & analytics dashboard
* LLD/System Design evaluation
* Vector DB for personalized learning

---

# 💡 How to Run

```bash
mvn clean install
mvn spring-boot:run
```

---

# 📌 Future Improvements

* Replace H2 with PostgreSQL
* Add authentication
* Add test case execution engine
* Improve prompt consistency with schema validation

---
