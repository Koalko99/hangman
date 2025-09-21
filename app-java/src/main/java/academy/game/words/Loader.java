package academy.game.words;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public interface Loader {
    WordsList WORDS = loadWordsConfig();

    static WordsList loadWordsConfig() {
        ClassLoader classloader = Thread.currentThread().getContextClassLoader();
        var mapper = new ObjectMapper(new JsonFactory()).findAndRegisterModules();

        try (InputStream is = classloader.getResourceAsStream("words.json")) {
            if (is == null) {
                System.exit(1);
            }
            return mapper.readValue(is, WordsList.class);
        } catch (IOException e) {
            System.exit(1);
            return null;
        }
    }


    record WordsList(Map<String, Category> categories) {}

    record Category(List<Word> easy, List<Word> medium, List<Word> hard) {}

    record Word(String word, String hint) {}
}
