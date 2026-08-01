package com.maheswara660.lingora.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.maheswara660.lingora.data.local.entity.WordEntity;
import java.util.List;

@Dao
public interface WordDao {

    @Query("SELECT * FROM words ORDER BY id ASC")
    LiveData<List<WordEntity>> getAllWordsLiveData();

    @Query("SELECT * FROM words ORDER BY id ASC")
    List<WordEntity> getAllWordsSync();

    @Query("SELECT * FROM words WHERE category = :category ORDER BY id ASC")
    LiveData<List<WordEntity>> getWordsByCategory(String category);

    @Query("SELECT * FROM words WHERE category = :category ORDER BY id ASC")
    List<WordEntity> getWordsByCategorySync(String category);

    @Query("SELECT * FROM words WHERE isLearned = 0 ORDER BY RANDOM()")
    List<WordEntity> getRandomUnlearnedWordsSync();

    @Query("SELECT * FROM words WHERE isFavorite = 1")
    LiveData<List<WordEntity>> getFavoriteWords();

    @Query("SELECT * FROM words WHERE isCustom = 1")
    LiveData<List<WordEntity>> getCustomWords();

    @Query("SELECT COUNT(*) FROM words")
    int getTotalWordCountSync();

    @Query("SELECT COUNT(*) FROM words WHERE isLearned = 1")
    int getLearnedWordCountSync();

    @Query("SELECT COUNT(*) FROM words WHERE category = :category")
    int getCategoryWordCountSync(String category);

    @Query("SELECT COUNT(*) FROM words WHERE category = :category AND isLearned = 1")
    int getCategoryLearnedCountSync(String category);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertWord(WordEntity word);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertWords(List<WordEntity> words);

    @Update
    void updateWord(WordEntity word);

    @Delete
    void deleteWord(WordEntity word);

    @Query("DELETE FROM words WHERE id = :id")
    void deleteWordById(int id);

    @Query("UPDATE words SET isLearned = 0, masteryScore = 0")
    void resetAllLearnedStatus();
}
