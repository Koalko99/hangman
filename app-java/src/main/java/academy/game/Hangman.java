package academy.game;

public class Hangman {

    private final byte tryings;
    private byte playerTryings = 0;
    private final Level level;

    Hangman(Level level) {
        this.level = level;
        tryings = switch (level){
            case HARD -> 6;
            case MEDIUM -> 8;
            case EASY -> 12;
        };
    }

    public final Level getLevel(){
        return this.level;
    }

    void isRightGuess(boolean ans){
        if (!ans && this.playerTryings < this.tryings) {
            this.playerTryings++;
        }
    }

    public final int getCountIncorrectAnswers(){
        return this.playerTryings;
    }

    public final int getCountOfAllTryings(){
        return this.tryings;
    }

    public final boolean isDead(){
        return this.tryings-this.playerTryings == 0;
    }



}
