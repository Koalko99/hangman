package academy.game;

public class Hangman {

    private final byte attempts; // all attempts
    private byte incorrectAttempts = 0;
    private final Level level;

    Hangman(Level level) {
        this.level = level;
        attempts = switch (level){
            case HARD -> 6;
            case MEDIUM -> 8;
            case EASY -> 12;
        };
    }

    public final Level getLevel(){
        return this.level;
    }

    void isRightGuess(boolean ans){
        /* 
           this func like quession
           if answer isn't right (false)
           counter increases
           else answer is right (true)
           counter doesn't change
        */
        if (!ans && incorrectAttempts < attempts) {
            incorrectAttempts++;
        }
    }

    public final int getCountIncorrectAnswers(){
        return incorrectAttempts;
    }

    public final int getCountOfAllTryings(){
        return attempts;
    }

    public final boolean isDead(){
        return attempts-incorrectAttempts == 0;
    }



}
