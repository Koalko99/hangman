package academy.game.words;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonLoader implements Loader{
    
    private final WordsList words;

    public JsonLoader() {
        this(Thread.currentThread().getContextClassLoader());
    }

    public JsonLoader(ClassLoader classloader) {
        this.words = loadConfigFromClasspath(classloader);
    }

    private WordsList loadConfigFromClasspath(ClassLoader classloader) {
        var mapper = new ObjectMapper(new JsonFactory()).findAndRegisterModules();

        try {
            InputStream is = classloader.getResourceAsStream("words.json");
            return mapper.readValue(is, WordsList.class);
        } catch (NullPointerException e) {
            System.out.println("File words.json not found");
            return new WordsList(new HashMap<>());
        } catch (IOException e) {
            throw new RuntimeException("Failed to read words.json");
        }
    }

    @Override
    public WordsList loadConfig() {
        return words;
    }
}
