# AI Interview Copilot

An AI-powered system that simulates real technical interviews by providing **progressive hints**, **code evaluation**, and a **stateful interview experience**.

---

# Problem Statement

Practicing DSA alone lacks:

* Real-time feedback
* Interview-style interaction
* Structured evaluation

This project addresses this by building an **AI-driven interviewer system** that combines **guided learning + evaluation + conversational flow**.

---

# Tech Stack

* **Backend:** Java + Spring Boot
* **Database:** H2 (development)
* **AI Integration:** OpenAI API
* **Architecture:** Layered (Controller → Use-case Service → Core Services → Repository)

---

# System Architecture

```
Client (Postman / Frontend)
        ↓
Controller Layer (Thin)
        ↓
Use-Case / Orchestration Layer
   ├── AIOrchestratorService   (Hints + Evaluation)
   ├── InterviewService        (Stateful Interview Flow)
        ↓
Core Services
   ├── PromptService           (Prompt construction)
   ├── AIService               (LLM client)
   ├── ProblemService          (Domain logic)
        ↓
Repository Layer
   ├── SubmissionRepository
   ├── FeedbackRepository
   ├── ConversationRepository
        ↓
Database (H2)
```

---

# What’s Achieved

### Clean Layered Architecture

* Thin controllers (no business logic)
* Use-case/orchestrator layer introduced
* Clear separation of concerns

---

### AI Hint System (Stateless)

* Multi-level hint generation
* Prompt-driven responses

---

### AI Evaluation Engine

* Code submission tracking
* AI-based structured feedback
* End-to-end evaluation pipeline

---

### Stateful Interview Mode

* Session-based conversation tracking
* Dynamic interview stages
* Real interviewer simulation

---

### Separation of Responsibilities

* AIService → LLM client
* PromptService → prompt construction
* AIOrchestratorService → evaluation + hints
* InterviewService → interview flow

---

### Persistent Tracking

* Submission, Feedback, Conversation models
* Enables analytics and replay

---

# 🧩 Core Design Principles

* **Separation of Concerns**
    * Prompt vs AI call vs business logic clearly divided

* **Single Responsibility Principle**
    * Each service handles one domain

* **Scalability-Oriented Design**
    * Stateless (evaluation) vs stateful (interview) separation

* **Extensibility**
    * Easy to add:
        * LLD interviews
        * System design mode
        * Custom evaluation criteria

---


# Future Improvements

* PostgreSQL migration
* Authentication
* Async AI calls
* Test case execution engine
* Vector DB integration
* Frontend dashboard

---

