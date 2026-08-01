package com.maheswara660.lingora.data.local;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.maheswara660.lingora.data.local.dao.UserProgressDao;
import com.maheswara660.lingora.data.local.dao.WordDao;
import com.maheswara660.lingora.data.local.entity.UserProgressEntity;
import com.maheswara660.lingora.data.local.entity.WordEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

@Database(entities = { WordEntity.class, UserProgressEntity.class }, version = 1, exportSchema = false)
public abstract class LingoraDatabase extends RoomDatabase {

    private static final String DATABASE_NAME = "lingora_db";
    private static volatile LingoraDatabase INSTANCE;

    public abstract WordDao wordDao();

    public abstract UserProgressDao userProgressDao();

    public static LingoraDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (LingoraDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            LingoraDatabase.class,
                            DATABASE_NAME)
                            .addCallback(roomCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback roomCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            Executors.newSingleThreadExecutor().execute(() -> {
                if (INSTANCE != null) {
                    // Seed initial user progress
                    INSTANCE.userProgressDao().insertUserProgress(UserProgressEntity.createInitial());

                    // Seed rich initial learning content
                    List<WordEntity> initialWords = getSeedWords();
                    INSTANCE.wordDao().insertWords(initialWords);
                }
            });
        }
    };

    private static List<WordEntity> getSeedWords() {
        List<WordEntity> list = new ArrayList<>();

        // VOCABULARY - Spanish
        list.add(WordEntity.createDefault("Hola", "Hello", "oh-lah", "Vocabulary", "Spanish", "¡Hola! ¿Cómo estás?",
                "Standard friendly greeting in Spanish."));
        list.add(WordEntity.createDefault("Gracias", "Thank you", "grah-syahs", "Vocabulary", "Spanish",
                "Muchas gracias por tu ayuda.", "Expresses gratitude."));
        list.add(WordEntity.createDefault("Por favor", "Please", "pohr fah-bohr", "Vocabulary", "Spanish",
                "Un café, por favor.", "Polite term for asking things."));
        list.add(WordEntity.createDefault("Amigo", "Friend", "ah-mee-goh", "Vocabulary", "Spanish",
                "Él es mi mejor amigo.", "Noun for a male friend."));
        list.add(WordEntity.createDefault("Biblioteca", "Library", "bee-blyoh-teh-kah", "Vocabulary", "Spanish",
                "La biblioteca está abierta.", "Place where books are kept."));
        list.add(WordEntity.createDefault("Sol", "Sun", "sohl", "Vocabulary", "Spanish", "El sol brilla intensamente.",
                "Celestial star giving light."));
        list.add(WordEntity.createDefault("Agua", "Water", "ah-gwah", "Vocabulary", "Spanish",
                "Necesito un vaso de agua.", "Feminine noun used with 'el' in singular."));
        list.add(WordEntity.createDefault("Libro", "Book", "lee-broh", "Vocabulary", "Spanish",
                "Estoy leyendo un buen libro.", "Masculine noun for book."));
        list.add(WordEntity.createDefault("Comida", "Food / Meal", "koh-mee-dah", "Vocabulary", "Spanish",
                "La comida mexicana es deliciosa.", "General term for food or lunch."));
        list.add(WordEntity.createDefault("Viaje", "Trip / Journey", "byah-heh", "Vocabulary", "Spanish",
                "Buen viaje a todos.", "Masculine noun for travel or trip."));

        // PHRASES - Spanish
        list.add(WordEntity.createDefault("¿Cómo te llamas?", "What is your name?", "koh-moh teh yah-mahs", "Phrases",
                "Spanish", "¿Hola! ¿Cómo te llamas?", "Informal way to ask someone's name."));
        list.add(WordEntity.createDefault("Mucho gusto", "Nice to meet you", "moo-choh goos-toh", "Phrases", "Spanish",
                "Mucho gusto en conocerte.", "Polite expression when introduced to someone."));
        list.add(WordEntity.createDefault("¿Dónde está el baño?", "Where is the bathroom?",
                "dohn-deh ehs-tah el bah-nyoh", "Phrases", "Spanish", "Disculpe, ¿dónde está el baño?",
                "Essential phrase when traveling."));
        list.add(WordEntity.createDefault("No entiendo", "I don't understand", "noh ehn-tyehn-doh", "Phrases",
                "Spanish", "Lo siento, no entiendo.", "Useful when learning or struggling with speech."));
        list.add(WordEntity.createDefault("¿Cuánto cuesta esto?", "How much does this cost?",
                "kwahn-toh kwes-tah ehs-toh", "Phrases", "Spanish", "¿Cuánto cuesta este recuerdo?",
                "Asking price while shopping."));

        // GRAMMAR - Spanish
        list.add(WordEntity.createDefault("Ser vs Estar", "To be (Permanent vs Temporary)", "sehr / ehs-tahr",
                "Grammar", "Spanish", "Soy médico (Ser) vs Estoy cansado (Estar).",
                "'Ser' is for essential qualities; 'Estar' for temporary states & locations."));
        list.add(WordEntity.createDefault("Gender Agreements", "Nouns & Adjectives match Gender", "hen-eh-roh",
                "Grammar", "Spanish", "El gato negro / La gata negra.",
                "Nouns ending in -o are typically masculine; -a are feminine."));
        list.add(WordEntity.createDefault("Present Tense -AR", "Regular Verb Conjugation", "preh-sehn-teh", "Grammar",
                "Spanish", "Hablar -> Hablo, Hablas, Habla, Hablamos, Hablan.",
                "Drop -ar and add -o, -as, -a, -amos, -an."));

        // VOCABULARY - French
        list.add(WordEntity.createDefault("Bonjour", "Hello / Good morning", "bohn-zhoor", "Vocabulary", "French",
                "Bonjour tout le monde!", "Formal & standard day greeting in French."));
        list.add(WordEntity.createDefault("Merci beaucoup", "Thank you very much", "mehr-see boh-koo", "Vocabulary",
                "French", "Merci beaucoup pour votre aide.", "Strong expression of appreciation."));
        list.add(WordEntity.createDefault("L'amour", "Love", "lah-moor", "Vocabulary", "French",
                "L'amour conçoit toutes choses.", "French noun for love."));

        return list;
    }
}
