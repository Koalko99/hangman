package academy.game.words;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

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

        try (InputStream is = classloader.getResourceAsStream("words.json")) {
            if (is == null) {
                throw new IllegalStateException("File words.json not found");
            }
            return mapper.readValue(is, WordsList.class);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed read words.json", e);
        }
    }

    @Override
    public WordsList loadConfig() {
        return words;
    }
}
