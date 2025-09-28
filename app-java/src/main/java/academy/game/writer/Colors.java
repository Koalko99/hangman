package academy.game.writer;

public enum Colors {
    RESET("\033[0m"),
    ECHO_RED("\033[5;31m"),
    BLACK("\033[0;30m"),
    RED("\033[0;31m"),
    ORANGE("\033[38;5;208m"),
    GREEN("\033[0;32m"),
    YELLOW("\033[0;33m");

    private final String code;

    Colors(String code) {
        this.code = code;
    }

    public String code() {
        return code;
    }

    @Override
    public String toString() {
        return code;
    }

    public String apply(String text) {
        return code + text + RESET.code;
    }
}
