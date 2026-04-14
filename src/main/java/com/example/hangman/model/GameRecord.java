package com.example.hangman.model;

import java.time.LocalDateTime;

public class GameRecord {

    private int id;
    private String playerName;
    private String secretWord;
    private int triesUsed;
    private String result;
    private LocalDateTime playedAt;

    public GameRecord() {
    }

    public GameRecord(String playerName, String secretWord, int triesUsed, String result) {
        this.playerName = playerName;
        this.secretWord = secretWord;
        this.triesUsed = triesUsed;
        this.result = result;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public void setSecretWord(String secretWord) {
        this.secretWord = secretWord;
    }

    public int getTriesUsed() {
        return triesUsed;
    }

    public void setTriesUsed(int triesUsed) {
        this.triesUsed = triesUsed;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public LocalDateTime getPlayedAt() {
        return playedAt;
    }

    public void setPlayedAt(LocalDateTime playedAt) {
        this.playedAt = playedAt;
    }
}