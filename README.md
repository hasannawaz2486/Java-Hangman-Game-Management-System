# 🎮 Hangman Pro – JavaFX Desktop Game with JDBC & Animation

A modern, fully interactive version of the classic **Hangman Game**, built using **JavaFX** for GUI, **JDBC + MySQL** for data persistence, and a clean layered architecture.

This project started as a **simple console-based word guessing game** and evolved into a **feature-rich desktop application** with animations, UI components, and database integration.

---

## 🚀 Evolution of the Project

### 🟢 Phase 1 – Basic Console Game

* Simple Java program
* Word guessing using arrays/lists
* Input through console
* Basic logic (correct/wrong guesses)

---

### 🔵 Phase 2 – GUI Conversion (JavaFX)

* Converted to **JavaFX desktop application**
* Introduced:

  * Buttons
  * Labels
  * Text fields
* Separated logic into **Service layer**
* Introduced MVC-style structure

---

### 🟣 Phase 3 – Advanced UI + Animation

* Replaced text display with **word tiles (boxes)**
* Added:

  * 🎯 Interactive keyboard (A–Z buttons)
  * 🎨 Modern UI with CSS styling
  * 🎭 Animated hangman drawing
  * 🪢 Rope tightening / loosening effects
* Responsive and visually engaging interface

---

### 🔴 Phase 4 – Database Integration (JDBC + MySQL)

* Added persistent storage using **MySQL**
* Saved:

  * Player name
  * Secret word
  * Tries used
  * Result (WIN / LOSS)
  * Timestamp
* Implemented **DAO layer (GameRecordDAO)**

---

### 🟡 Phase 5 – Gameplay Enhancements

* Difficulty levels:

  * EASY
  * MEDIUM
  * HARD
* Category hints:

  * Tech
  * Food
  * Programming
* Improved restart handling
* Better game state management

---

## ✨ Features

* 🎮 Fully interactive Hangman game (JavaFX GUI)
* 🔤 Word tiles (like modern puzzle games)
* ⌨️ On-screen keyboard (A–Z buttons)
* 🪢 Animated hangman with rope logic
* 🎯 Difficulty levels (Easy / Medium / Hard)
* 🧠 Category hints (Tech, Food, etc.)
* 👤 Player name input
* 🔁 Restart functionality
* 💾 Game results stored in MySQL database
* 🎨 Styled UI using CSS
* 🧱 Clean architecture (Controller, Service, DAO, Model)

---

## 🛠️ Tech Stack

* **Java 21**
* **JavaFX**
* **Maven**
* **MySQL**
* **JDBC**
* **CSS (JavaFX Styling)**

---

## 📁 Project Structure

```id="projstruct"
src/main/java/com/example/hangman
│
├── MainApp.java          # JavaFX entry point
├── Launcher.java         # Application launcher
│
├── controller            # UI logic
│   └── GameController.java
│
├── service               # Game logic
│   └── HangmanService.java
│
├── model                 # Data objects
│   └── GameRecord.java
│
├── db                    # Database layer
│   ├── DBConnection.java
│   └── GameRecordDAO.java
│
├── animation             # Hangman drawing & effects
│   └── HangmanDrawer.java
│
├── util                  # Constants / messages
│   └── AppMessages.java
```

```id="resstruct"
src/main/resources/com/example/hangman
│
├── view
│   └── game-view.fxml    # UI layout
│
├── css
│   └── style.css         # Styling
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash id="clonecmd"
git clone https://github.com/your-username/hangman-pro.git
cd hangman-pro
```

---

### 2️⃣ Setup MySQL Database

```sql id="dbsetup"
CREATE DATABASE hangman_db;
USE hangman_db;

CREATE TABLE game_records (
    id INT PRIMARY KEY AUTO_INCREMENT,
    player_name VARCHAR(100),
    secret_word VARCHAR(100),
    tries_used INT,
    result VARCHAR(20),
    played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

### 3️⃣ Configure Database Connection

Update in `DBConnection.java`:

```java id="dbconfig"
private static final String URL = "jdbc:mysql://localhost:3306/hangman_db";
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";
```
<img width="720" height="595" alt="image" src="https://github.com/user-attachments/assets/0a0be4be-59be-4a2c-af3c-92156af12dac" />

---

### 4️⃣ Run the Project

Using Maven:

```bash id="runproject"
mvn clean javafx:run
```

Or run `Launcher.java` from IntelliJ.

---

## 🎮 How to Play

1. Enter your name
2. Select difficulty level
3. Click **Start Game**
4. Use on-screen keyboard to guess letters
5. Correct guesses reveal letters
6. Wrong guesses tighten the rope and draw hangman
7. Game ends when:

   * ✅ All letters guessed → WIN
   * ❌ Tries exhausted → LOSS

---

## 📸 Screenshots

<img width="883" height="616" alt="image" src="https://github.com/user-attachments/assets/18a244cd-37f6-4a10-be3d-185acd455041" />

---

## 🧠 Learning Outcomes

This project demonstrates:

* JavaFX GUI development
* Event-driven programming
* MVC / layered architecture
* JDBC database integration
* UI/UX design principles
* Animation handling in JavaFX
* Clean code practices

---

## 🔮 Future Improvements

* 🏆 Leaderboard / Score history screen
* 🔊 Sound effects (win/lose/guess)
* 🌙 Dark/Light theme toggle
* ⏱ Timer-based gameplay
* 📂 Words fetched dynamically from database
* 🎯 Multiplayer mode

---

## 🤝 Contributing

Contributions are welcome! Fork this repo and improve features 🚀

---

## 👨‍💻 Author

**Jasan Nawaz**
Java Developer | Learning AI-Integrated Systems | Project Enthusiast

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!

---
