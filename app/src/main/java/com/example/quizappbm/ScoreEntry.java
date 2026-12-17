package com.example.quizappbm;

public class ScoreEntry {
    public String username;
    public int score;

    public ScoreEntry() {
        // Required default constructor for Firebase
    }

    public ScoreEntry(String username, int score) {
        this.username = username;
        this.score = score;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
