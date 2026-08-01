package com.maheswara660.lingora.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.maheswara660.lingora.data.local.entity.UserProgressEntity;

@Dao
public interface UserProgressDao {

    @Query("SELECT * FROM user_progress WHERE id = 1 LIMIT 1")
    LiveData<UserProgressEntity> getUserProgressLiveData();

    @Query("SELECT * FROM user_progress WHERE id = 1 LIMIT 1")
    UserProgressEntity getUserProgressSync();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertUserProgress(UserProgressEntity progress);

    @Update
    void updateUserProgress(UserProgressEntity progress);

    @Query("UPDATE user_progress SET totalXp = totalXp + :xpAmount WHERE id = 1")
    void addXp(int xpAmount);

    @Query("UPDATE user_progress SET streakDays = streakDays + 1 WHERE id = 1")
    void incrementStreak();

    @Query("UPDATE user_progress SET wordsLearned = wordsLearned + 1 WHERE id = 1")
    void incrementWordsLearned();

    @Query("UPDATE user_progress SET quizzesCompleted = quizzesCompleted + 1 WHERE id = 1")
    void incrementQuizzesCompleted();

    @Query("UPDATE user_progress SET quizHighScore = :highScore WHERE id = 1 AND :highScore > quizHighScore")
    void updateHighScore(int highScore);

    @Query("UPDATE user_progress SET streakDays = 1, totalXp = 0, wordsLearned = 0, quizzesCompleted = 0, quizHighScore = 0 WHERE id = 1")
    void resetProgress();
}
