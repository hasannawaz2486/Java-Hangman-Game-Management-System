//package com.example.hangman.controller;
//
//import com.example.hangman.animation.HangmanDrawer;
//import com.example.hangman.db.GameRecordDAO;
//import com.example.hangman.model.GameRecord;
//import com.example.hangman.service.HangmanService;
//import com.example.hangman.utill.AppMessages;
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.control.TextField;
//import javafx.scene.layout.HBox;
//import javafx.scene.layout.Pane;
//
//public class GameController {
//
//    @FXML
//    private TextField playerNameField;
//
//    @FXML
//    private TextField guessField;
//
//    @FXML
//    private Label triesLabel;
//
//    @FXML
//    private Label guessedLettersLabel;
//
//    @FXML
//    private Label messageLabel;
//
//    @FXML
//    private Label statusLabel;
//
//    @FXML
//    private HBox wordContainer;
//
//    @FXML
//    private Pane hangmanPane;
//
//    private HangmanService hangmanService;
//    private HangmanDrawer hangmanDrawer;
//    private final GameRecordDAO gameRecordDAO = new GameRecordDAO();
//
//    private boolean resultSaved;
//
//    @FXML
//    public void initialize() {
//        hangmanService = new HangmanService();
//        hangmanDrawer = new HangmanDrawer(hangmanPane);
//        resultSaved = false;
//        updateUI();
//        messageLabel.setText(AppMessages.WELCOME_MESSAGE);
//    }
//
//    @FXML
//    private void handleGuess() {
//        if (hangmanService.isGameWon() || hangmanService.isGameLost()) {
//            messageLabel.setText("Game finished. Press Restart to play again.");
//            return;
//        }
//
//        String input = guessField.getText();
//
//        if (input == null || input.trim().isEmpty()) {
//            messageLabel.setText(AppMessages.EMPTY_INPUT);
//            return;
//        }
//
//        input = input.trim().toLowerCase();
//
//        if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
//            messageLabel.setText(AppMessages.INVALID_INPUT);
//            guessField.clear();
//            return;
//        }
//
//        char guessedChar = input.charAt(0);
//
//        if (hangmanService.hasAlreadyGuessed(guessedChar)) {
//            messageLabel.setText("You already tried '" + guessedChar + "'");
//            guessField.clear();
//            return;
//        }
//
//        boolean correct = hangmanService.guessLetter(guessedChar);
//
//        if (correct) {
//            messageLabel.setText("Correct guess!");
//            hangmanDrawer.playCorrectEffect();
//        } else {
//            messageLabel.setText("Wrong guess!");
//            hangmanDrawer.updateState(hangmanService.getWrongAttempts());
//        }
//
//        updateUI();
//        guessField.clear();
//
//        if (hangmanService.isGameWon()) {
//            messageLabel.setText("You won! The word was: " + hangmanService.getSecretWord());
//            hangmanDrawer.playWinEffect();
//            saveGameResult("WIN");
//        } else if (hangmanService.isGameLost()) {
//            messageLabel.setText("You lost! The word was: " + hangmanService.getSecretWord());
//            hangmanDrawer.playLoseEffect();
//            saveGameResult("LOSS");
//        }
//    }
//
//    @FXML
//    private void handleRestart() {
//        hangmanService.startNewGame();
//        hangmanDrawer.reset();
//        resultSaved = false;
//        guessField.clear();
//        updateUI();
//        messageLabel.setText("New game started.");
//    }
//
//    private void updateUI() {
//        updateWordTiles();
//        triesLabel.setText("Remaining Tries: " + hangmanService.getRemainingTries());
//        guessedLettersLabel.setText("Guessed Letters: " + hangmanService.getGuessedLetters());
//
//        if (hangmanService.isGameWon()) {
//            statusLabel.setText("Status: WON");
//        } else if (hangmanService.isGameLost()) {
//            statusLabel.setText("Status: LOST");
//        } else {
//            statusLabel.setText("Status: Playing");
//        }
//    }
//
//    private void updateWordTiles() {
//        wordContainer.getChildren().clear();
//        String maskedWord = hangmanService.getMaskedWordWithoutSpaces();
//
//        for (char ch : maskedWord.toCharArray()) {
//            Label tile = new Label(String.valueOf(Character.toUpperCase(ch)));
//            tile.getStyleClass().add("letter-tile");
//            wordContainer.getChildren().add(tile);
//        }
//    }
//
//    private void saveGameResult(String result) {
//        if (resultSaved) {
//            return;
//        }
//
//        String playerName = playerNameField.getText();
//        if (playerName == null || playerName.isBlank()) {
//            playerName = "Guest";
//        }
//
//        GameRecord record = new GameRecord(
//                playerName.trim(),
//                hangmanService.getSecretWord(),
//                hangmanService.getTriesUsed(),
//                result
//        );
//
//        gameRecordDAO.saveGameRecord(record);
//        resultSaved = true;
//    }
//}
//adding version upgrade.
package com.example.hangman.controller;

import com.example.hangman.animation.HangmanDrawer;
import com.example.hangman.db.GameRecordDAO;
import com.example.hangman.model.GameRecord;
import com.example.hangman.service.HangmanService;
import com.example.hangman.utill.AppMessages;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class GameController {

    @FXML
    private TextField playerNameField;

    @FXML
    private ChoiceBox<String> difficultyBox;

    @FXML
    private Label categoryLabel;

    @FXML
    private Label triesLabel;

    @FXML
    private Label guessedLettersLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private HBox wordContainer;

    @FXML
    private Pane hangmanPane;

    @FXML
    private HBox keyboardRow1;

    @FXML
    private HBox keyboardRow2;

    @FXML
    private HBox keyboardRow3;

    private HangmanService hangmanService;
    private HangmanDrawer hangmanDrawer;
    private final GameRecordDAO gameRecordDAO = new GameRecordDAO();

    private boolean resultSaved;

    @FXML
    public void initialize() {
        difficultyBox.getItems().addAll("EASY", "MEDIUM", "HARD");
        difficultyBox.setValue("MEDIUM");

        hangmanService = new HangmanService();
        hangmanDrawer = new HangmanDrawer(hangmanPane);

        createKeyboard();
        startGame();

        messageLabel.setText(AppMessages.WELCOME_MESSAGE);
    }

    @FXML
    private void handleStartGame() {
        String playerName = playerNameField.getText();

        if (playerName == null || playerName.trim().isEmpty()) {
            messageLabel.setText("Please enter player name first.");
            return;
        }

        startGame();
        messageLabel.setText("Game started for " + playerName + "!");
    }

    @FXML
    private void handleRestart() {
        String playerName = playerNameField.getText();

        if (playerName == null || playerName.trim().isEmpty()) {
            messageLabel.setText("Please enter player name first.");
            return;
        }

        startGame();
        messageLabel.setText("New game started.");
    }

    private void startGame() {
        hangmanService.startNewGame(difficultyBox.getValue());
        hangmanDrawer.reset();
        resultSaved = false;
        resetKeyboardButtons();
        updateUI();
    }

    private void updateUI() {
        updateWordTiles();
        categoryLabel.setText("Category: " + hangmanService.getCategory());
        triesLabel.setText("Remaining Tries: " + hangmanService.getRemainingTries());
        guessedLettersLabel.setText("Guessed Letters: " + hangmanService.getGuessedLetters());

        if (hangmanService.isGameWon()) {
            statusLabel.setText("Status: WON");
        } else if (hangmanService.isGameLost()) {
            statusLabel.setText("Status: LOST");
        } else {
            statusLabel.setText("Status: Playing");
        }
    }

    private void updateWordTiles() {
        wordContainer.getChildren().clear();
        String maskedWord = hangmanService.getMaskedWordWithoutSpaces();

        for (char ch : maskedWord.toCharArray()) {
            Label tile = new Label(String.valueOf(Character.toUpperCase(ch)));
            tile.getStyleClass().add("letter-tile");
            wordContainer.getChildren().add(tile);
        }
    }

    private void createKeyboard() {
        addKeysToRow("QWERTYUIOP", keyboardRow1);
        addKeysToRow("ASDFGHJKL", keyboardRow2);
        addKeysToRow("ZXCVBNM", keyboardRow3);
    }

    private void addKeysToRow(String letters, HBox row) {
        for (char ch : letters.toCharArray()) {
            Button button = new Button(String.valueOf(ch));
            button.getStyleClass().add("keyboard-button");
            button.setOnAction(e -> handleKeyboardGuess(button, Character.toLowerCase(ch)));
            row.getChildren().add(button);
        }
    }

    private void handleKeyboardGuess(Button button, char letter) {
        String playerName = playerNameField.getText();

        if (playerName == null || playerName.trim().isEmpty()) {
            messageLabel.setText("Please enter player name first.");
            return;
        }

        if (hangmanService.isGameWon() || hangmanService.isGameLost()) {
            messageLabel.setText("Game finished. Press Restart.");
            return;
        }

        button.setDisable(true);

        boolean correct = hangmanService.guessLetter(letter);

        if (correct) {
            messageLabel.setText("Correct guess!");
            hangmanDrawer.playCorrectEffect();
        } else {
            messageLabel.setText("Wrong guess!");
            hangmanDrawer.updateState(hangmanService.getWrongAttempts());
        }

        updateUI();

        if (hangmanService.isGameWon()) {
            messageLabel.setText("You won! The word was: " + hangmanService.getSecretWord());
            hangmanDrawer.playWinEffect();
            saveGameResult("WIN");
        } else if (hangmanService.isGameLost()) {
            messageLabel.setText("You lost! The word was: " + hangmanService.getSecretWord());
            hangmanDrawer.playLoseEffect();
            saveGameResult("LOSS");
        }
    }

    private void resetKeyboardButtons() {
        enableRowButtons(keyboardRow1);
        enableRowButtons(keyboardRow2);
        enableRowButtons(keyboardRow3);
    }

    private void enableRowButtons(HBox row) {
        for (javafx.scene.Node node : row.getChildren()) {
            if (node instanceof Button) {
                node.setDisable(false);
            }
        }
    }

    private void saveGameResult(String result) {
        if (resultSaved) {
            return;
        }

        String playerName = playerNameField.getText();
        if (playerName == null || playerName.isBlank()) {
            playerName = "Guest";
        }

        GameRecord record = new GameRecord(
                playerName.trim(),
                hangmanService.getSecretWord(),
                hangmanService.getTriesUsed(),
                result
        );

        gameRecordDAO.saveGameRecord(record);
        resultSaved = true;
    }
}