package com.maheswara660.lingora.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_progress")
public class UserProgressEntity {

    @PrimaryKey
    private int id = 1; // Single row table for user state

    private int streakDays;
    private int totalXp;
    private int wordsLearned;
    private int quizzesCompleted;
    private int quizHighScore;
    private long lastStudiedDate;

    public UserProgressEntity(int id, int streakDays, int totalXp, int wordsLearned,
                              int quizzesCompleted, int quizHighScore, long lastStudiedDate) {
        this.id = id;
        this.streakDays = streakDays;
        this.totalXp = totalXp;
        this.wordsLearned = wordsLearned;
        this.quizzesCompleted = quizzesCompleted;
        this.quizHighScore = quizHighScore;
        this.lastStudiedDate = lastStudiedDate;
    }

    public static UserProgressEntity createInitial() {
        return new UserProgressEntity(1, 1, 150, 0, 0, 0, System.currentTimeMillis());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStreakDays() {
        return streakDays;
    }

    public void setStreakDays(int streakDays) {
        this.streakDays = streakDays;
    }

    public int getTotalXp() {
        return totalXp;
    }

    public void setTotalXp(int totalXp) {
        this.totalXp = totalXp;
    }

    public int getWordsLearned() {
        return wordsLearned;
    }

    public void setWordsLearned(int wordsLearned) {
        this.wordsLearned = wordsLearned;
    }

    public int getQuizzesCompleted() {
        return quizzesCompleted;
    }

    public void setQuizzesCompleted(int quizzesCompleted) {
        this.quizzesCompleted = quizzesCompleted;
    }

    public int getQuizHighScore() {
        return quizHighScore;
    }

    public void setQuizHighScore(int quizHighScore) {
        this.quizHighScore = quizHighScore;
    }

    public long getLastStudiedDate() {
        return lastStudiedDate;
    }

    public void setLastStudiedDate(long lastStudiedDate) {
        this.lastStudiedDate = lastStudiedDate;
    }
}
