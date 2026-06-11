# Rule-Based Java Chatbot

A desktop chatbot application built with **Java 17+** and **Java Swing** that demonstrates Object-Oriented Programming principles through a modern, dark-themed graphical user interface.

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Maven](https://img.shields.io/badge/Maven-3.6%2B-blue)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-green)

---

## Features

| Category | Features |
|----------|----------|
| **Core** | Welcome message, rule-based responses, conversation history, timestamps |
| **Commands** | Greetings, farewells, help, self-description, unknown input handling |
| **Advanced** | Rule priority, regex matching, name recognition, sentiment detection, statistics |
| **UI** | Dark mode, chat bubbles, typing indicator, rounded buttons, status bar |
| **Persistence** | Save chat to file, load rules from config |

---

## Project Structure

```
Java Chatbot/
├── pom.xml
├── README.md
├── docs/
│   ├── class-diagram.puml
│   └── sequence-diagram.puml
├── conversations/              # Saved chats (created at runtime)
└── src/
    ├── main/
    │   ├── java/com/chatbot/
    │   │   ├── Main.java
    │   │   ├── ChatBot.java
    │   │   ├── AbstractBot.java
    │   │   ├── Responder.java
    │   │   ├── RuleEngine.java
    │   │   ├── Rule.java
    │   │   ├── Message.java
    │   │   ├── ChatHistory.java
    │   │   ├── User.java
    │   │   ├── FileManager.java
    │   │   ├── ResponseGenerator.java
    │   │   ├── exception/
    │   │   ├── model/
    │   │   ├── util/
    │   │   └── gui/
    │   └── resources/
    │       ├── rules.txt
    │       └── personality.properties
    └── test/java/com/chatbot/
        ├── ChatBotTest.java
        └── RuleEngineTest.java
```

---

## Installation Guide

### Prerequisites

1. **Java JDK 17 or higher**
   ```bash
   java -version
   javac -version
   ```

2. **Apache Maven 3.6+**
   ```bash
   mvn -version
   ```

### Setup Steps

1. Clone or download this project to your machine.
2. Open a terminal in the project root directory (`Java Chatbot/`).
3. Install dependencies and compile:
   ```bash
   mvn clean compile
   ```

---

## Execution Guide

### Run with Maven (recommended)

```bash
mvn exec:java
```

### Run tests

```bash
mvn test
```

### Build executable JAR

```bash
mvn clean package
java -jar target/rule-based-chatbot-1.0.0.jar
```

---

## Sample Conversation

```
[Nova] Hello Guest! I'm Nova, your rule-based assistant. Type 'help' to see what I can do.

Guest: hello
Nova: Hello Guest! Great to see you. How can I assist you today?

Guest: my name is Humaira
Nova: Nice to meet you, Humaira! I'll remember your name.

Guest: who are you
Nova: I am Nova, a rule-based Java chatbot built to demonstrate OOP principles...

Guest: I love this, thanks!
Nova: You're welcome, Humaira! Happy to help anytime. I'm glad you're feeling positive!

Guest: what time
Nova: The current time is 14:32:05.

Guest: bye
Nova: Goodbye Humaira! It was nice chatting with you. Come back anytime!
```

---

## Rules Configuration

Rules are loaded from `src/main/resources/rules.txt`:

```
priority|regex_pattern|response|category
```

| Field | Description |
|-------|-------------|
| `priority` | Higher values are checked first |
| `regex_pattern` | Java regex (case-insensitive) |
| `response` | Bot reply; supports `{name}`, `{botName}`, `{time}`, `{date}` |
| `category` | Optional label for organization |

**Example:**
```
90|(?i)^(hi|hello|hey)\b|Hello {name}! How can I help?|greeting
```

---

## Class Explanations

### `Main`
Application entry point. Configures look-and-feel, creates `ChatBot`, `FileManager`, and launches `ChatFrame`.

### `Responder` (Interface)
Defines the contract for response generation. Enables **polymorphism** — `ChatBot` can be used wherever a `Responder` is expected.

### `AbstractBot` (Abstract Class)
Provides shared bot behavior (history, stats, name handling). **Abstraction** — subclasses must implement `processInput()` and `getBotName()`.

### `ChatBot`
Concrete bot extending `AbstractBot` and implementing `Responder`. Orchestrates rule matching, sentiment analysis, and response personalization.

### `RuleEngine`
Loads rules from configuration and performs **priority-based regex matching**.

### `Rule`
Encapsulates a single pattern-response pair with priority ordering via `Comparable`.

### `Message`
Immutable message entity with content, type, timestamp, and sender — demonstrates **encapsulation**.

### `ChatHistory`
Manages a list of `Message` objects — demonstrates **composition** ("has-a" relationship).

### `User`
Encapsulates user state and **name recognition** via regex patterns.

### `FileManager`
Handles saving/loading conversation history with custom **exception handling**.

### `ResponseGenerator`
Applies personality templates, placeholders, and sentiment-aware suffixes.

### `ChatFrame`
Main Swing window with dark theme, chat bubbles, typing indicator, and action buttons.

### Supporting Classes
- `ThemeManager` — centralized dark theme colors/fonts
- `ChatBubblePanel` — rounded message bubbles
- `ModernButton` — styled rounded buttons
- `TypingIndicatorPanel` — animated dots
- `SentimentAnalyzer` — keyword-based sentiment detection
- `ConversationStats` — message and sentiment analytics

---

## OOP Concepts Demonstrated

| Concept | Implementation |
|---------|----------------|
| **Classes & Objects** | Each `.java` file defines a class; `new ChatBot(...)` creates objects |
| **Encapsulation** | Private fields with getters/setters in `User`, `Message`, `Rule`, `ConversationStats` |
| **Inheritance** | `ChatBot extends AbstractBot`; exceptions extend `ChatBotException` |
| **Polymorphism** | `ChatBot implements Responder`; method overriding in `processInput()` |
| **Abstraction** | `AbstractBot` abstract methods; `Responder` interface contract |
| **Composition** | `ChatBot` contains `RuleEngine`, `ChatHistory`, `User`; `ChatHistory` contains `Message` list |
| **Interfaces** | `Responder` defines behavior without implementation |
| **Exception Handling** | `RuleLoadException`, `FileOperationException` with try-catch in GUI and `Main` |

---

## SOLID Principles

- **S** — Single Responsibility: `RuleEngine` only matches rules; `FileManager` only handles files
- **O** — Open/Closed: New rules added via config without code changes
- **L** — Liskov Substitution: `ChatBot` usable wherever `AbstractBot`/`Responder` expected
- **I** — Interface Segregation: `Responder` has focused response methods
- **D** — Dependency Inversion: `ChatFrame` depends on `ChatBot` abstraction, not internals

---

## UI Mockup Description

The interface resembles modern chat apps (ChatGPT/Discord):

```
┌─────────────────────────────────────────────────────────┐
│  (N)  Nova                          User: Humaira     │
│       ● Online                                          │
├─────────────────────────────────────────────────────────┤
│                                                         │
│                    ┌──────────────────────┐             │
│                    │ Guest • 14:30:01     │             │
│                    │ hello                │  (blue)     │
│                    └──────────────────────┘             │
│  ┌──────────────────────┐                               │
│  │ Nova • 14:30:02      │                               │
│  │ Hello Guest! ...     │  (dark gray)                  │
│  └──────────────────────┘                               │
│  ● ● ●  (typing indicator)                              │
│                                                         │
├─────────────────────────────────────────────────────────┤
│  [ Type your message here...          ] [Clear][Save][Send] │
├─────────────────────────────────────────────────────────┤
│  Msgs: 4 | User: 2 | Bot: 2 | +1 ~0 -0    Press Enter  │
└─────────────────────────────────────────────────────────┘
```

- **Dark background** (`#1E1E24`)
- **Blue user bubbles** aligned right
- **Gray bot bubbles** aligned left
- **Rounded corners** on bubbles and buttons
- **Green "Online"** status indicator
- **Statistics bar** at the bottom

---

## UML Diagrams

PlantUML diagrams are in the `docs/` folder:

- **Class Diagram:** `docs/class-diagram.puml`
- **Sequence Diagram:** `docs/sequence-diagram.puml`

View at [plantuml.com](https://www.plantuml.com/plantuml/uml/) or use a PlantUML IDE plugin.

---

## License

Educational project for demonstrating Java OOP principles.
