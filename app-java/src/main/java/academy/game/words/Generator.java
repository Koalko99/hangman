package academy.game.words;

import academy.game.Level;
import java.util.List;
import java.util.Random;

public class Generator implements Loader{

    private final Level level;
    private final WordsList config;
    private final Random RANDOM = new Random(System.currentTimeMillis());

    public Generator(Level level){
        this.level = level;
        config = Loader.loadWordsConfig();
    }

    public final String[] getCategories(){
        return config.categories().keySet().toArray(new String[0]);
    }

    final String[] getWords(String category){
        List<Word> diff;
        Category cat = config.categories().get(category);
        switch (level){
            case EASY:
                diff = cat.easy();
                break;
            case MEDIUM:
                diff = cat.medium();
                break;
            case HARD:
                diff = cat.hard();
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + level);
        }
        return diff.stream().map(Word::word).toArray(String[]::new);
    }

    public final String getHint(String category, String word) {
        List<Word> diff;
        Category cat = config.categories().get(category);
        String wordHint = null;
        switch (level){
            case EASY:
                diff = cat.easy();
                break;
            case MEDIUM:
                diff = cat.medium();
                break;
            case HARD:
                diff = cat.hard();
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + level);
        }
        for (var s: diff){
            if (s.word().equals(word)){
                wordHint = s.hint();
                break;
            }
        }
        return wordHint;
    }

    public final String getRandomWord(String category) {
        String[] words = getWords(category);
        return words[RANDOM.nextInt(words.length)];
    }

}
