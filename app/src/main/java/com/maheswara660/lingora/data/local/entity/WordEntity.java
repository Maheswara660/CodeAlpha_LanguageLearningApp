package com.maheswara660.lingora.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "words")
public class WordEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String word;
    private String translation;
    private String phonetic;
    private String category; // "Vocabulary", "Grammar", "Phrases"
    private String language; // e.g. "Spanish", "French", "German"
    private String exampleSentence;
    private String explanation;
    private boolean isLearned;
    private boolean isFavorite;
    private boolean isCustom;
    private int masteryScore;
    private long createdAt;

    public WordEntity(int id, String word, String translation, String phonetic,
                      String category, String language, String exampleSentence,
                      String explanation, boolean isLearned, boolean isFavorite,
                      boolean isCustom, int masteryScore, long createdAt) {
        this.id = id;
        this.word = word;
        this.translation = translation;
        this.phonetic = phonetic;
        this.category = category;
        this.language = language;
        this.exampleSentence = exampleSentence;
        this.explanation = explanation;
        this.isLearned = isLearned;
        this.isFavorite = isFavorite;
        this.isCustom = isCustom;
        this.masteryScore = masteryScore;
        this.createdAt = createdAt;
    }

    public static WordEntity createDefault(String word, String translation, String phonetic,
                                           String category, String language,
                                           String exampleSentence, String explanation) {
        return new WordEntity(0, word, translation, phonetic, category, language,
                exampleSentence, explanation, false, false, false, 0, System.currentTimeMillis());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getTranslation() {
        return translation;
    }

    public void setTranslation(String translation) {
        this.translation = translation;
    }

    public String getPhonetic() {
        return phonetic;
    }

    public void setPhonetic(String phonetic) {
        this.phonetic = phonetic;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getExampleSentence() {
        return exampleSentence;
    }

    public void setExampleSentence(String exampleSentence) {
        this.exampleSentence = exampleSentence;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public boolean isLearned() {
        return isLearned;
    }

    public void setLearned(boolean learned) {
        isLearned = learned;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    public boolean isCustom() {
        return isCustom;
    }

    public void setCustom(boolean custom) {
        isCustom = custom;
    }

    public int getMasteryScore() {
        return masteryScore;
    }

    public void setMasteryScore(int masteryScore) {
        this.masteryScore = masteryScore;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
}
