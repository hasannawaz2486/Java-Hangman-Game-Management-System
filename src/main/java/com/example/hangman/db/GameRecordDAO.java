package com.example.hangman.db;

import com.example.hangman.model.GameRecord;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class GameRecordDAO {

    public void saveGameRecord(GameRecord record) {
        String sql = "INSERT INTO game_records (player_name, secret_word, tries_used, result) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, record.getPlayerName());
            statement.setString(2, record.getSecretWord());
            statement.setInt(3, record.getTriesUsed());
            statement.setString(4, record.getResult());

            statement.executeUpdate();
            System.out.println("Game record saved successfully.");

        } catch (SQLException e) {
            System.out.println("Database save failed: " + e.getMessage());
        }
    }
}