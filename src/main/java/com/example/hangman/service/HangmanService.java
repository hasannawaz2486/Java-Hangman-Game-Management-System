package com.example.hangman.service;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

public class HangmanService {

    private static final int MAX_TRIES = 6;

    private static class WordData {
        private final String word;
        private final String category;

        public WordData(String word, String category) {
            this.word = word;
            this.category = category;
        }
    }

    private final List<WordData> easyWords = Arrays.asList(
            new WordData("apple", "Food"),
            new WordData("dog", "Animal"),
            new WordData("car", "Vehicle"),
            new WordData("book", "Study"),
            new WordData("milk", "Food")
    );

    private final List<WordData> mediumWords = Arrays.asList(
            new WordData("java", "Tech"),
            new WordData("pizza", "Food"),
            new WordData("laptop", "Tech"),
            new WordData("school", "Education"),
            new WordData("window", "House")
    );

    private final List<WordData> hardWords = Arrays.asList(
            new WordData("inheritance", "Programming"),
            new WordData("architecture", "Tech"),
            new WordData("microservice", "Software"),
            new WordData("abstraction", "Programming"),
            new WordData("framework", "Software")
    );

    private String secretWord;
    private String category;
    private Set<Character> guessedLetters;
    private int wrongAttempts;

    public HangmanService() {
        startNewGame("MEDIUM");
    }

    public void startNewGame(String difficulty) {
        List<WordData> selectedWords;

        switch (difficulty) {
            case "EASY":
                selectedWords = easyWords;
                break;
            case "HARD":
                selectedWords = hardWords;
                break;
            default:
                selectedWords = mediumWords;
                break;
        }

        WordData selected = selectedWords.get(new Random().nextInt(selectedWords.size()));

        secretWord = selected.word.toLowerCase();
        category = selected.category;
        guessedLetters = new LinkedHashSet<>();
        wrongAttempts = 0;
    }

    public boolean guessLetter(char letter) {
        if (isGameWon() || isGameLost() || guessedLetters.contains(letter)) {
            return false;
        }

        guessedLetters.add(letter);

        if (secretWord.indexOf(letter) >= 0) {
            return true;
        }

        wrongAttempts++;
        return false;
    }

    public boolean hasAlreadyGuessed(char letter) {
        return guessedLetters.contains(letter);
    }

    public String getMaskedWordWithoutSpaces() {
        StringBuilder builder = new StringBuilder();

        for (char ch : secretWord.toCharArray()) {
            if (guessedLetters.contains(ch)) {
                builder.append(ch);
            } else {
                builder.append('_');
            }
        }

        return builder.toString();
    }

    public String getGuessedLetters() {
        if (guessedLetters.isEmpty()) {
            return "-";
        }

        return guessedLetters.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
    }

    public boolean isGameWon() {
        for (char ch : secretWord.toCharArray()) {
            if (!guessedLetters.contains(ch)) {
                return false;
            }
        }
        return true;
    }

    public boolean isGameLost() {
        return wrongAttempts >= MAX_TRIES;
    }

    public int getWrongAttempts() {
        return wrongAttempts;
    }

    public int getRemainingTries() {
        return MAX_TRIES - wrongAttempts;
    }

    public int getTriesUsed() {
        return wrongAttempts;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public String getCategory() {
        return category;
    }
}