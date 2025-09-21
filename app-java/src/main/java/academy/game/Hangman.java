package academy.game;

public class Hangman {

    private byte tryings = 0;
    private byte playerTryings = 0;
    private final Level level;

    Hangman(Level level) {
        this.level = level;
        switch (level){
            case HARD:
                tryings = 6;
                break;
            case MEDIUM:
                tryings = 8;
                break;
            case EASY:
                tryings = 12;
                break;
        }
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
        return (getCountOfAllTryings()-getCountIncorrectAnswers()) == 0;
    }



}
