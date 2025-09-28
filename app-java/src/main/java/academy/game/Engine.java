package academy.game;

import academy.game.words.Generator;
import academy.game.writer.Colors;
import academy.game.writer.ConsolePrinter;
import academy.game.writer.HangmanPrinter;
import academy.game.writer.Printer;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Engine {

    private Level level;
    private Hangman hangman;
    private String secretWord;
    private String category;
    private String hint;


    private static final Random RANDOM = new Random(System.currentTimeMillis());

    public Engine() {
        helloMessage();
        this.level = getLevelFromUser();
        Generator gen = new Generator(this.level);
        category = getCategoryFromUser(gen.getCategories());
        this.secretWord = gen.getRandomWord(category);
        this.hint = gen.getHint(category, this.secretWord);
        this.hangman = new Hangman(this.level);
    }

    public Engine(String word){
        secretWord = word;
    }

    // parse level
    private String levelToStr(Level level) {
        return switch (level) {
            case EASY -> Colors.GREEN.apply("easy");
            case MEDIUM -> Colors.YELLOW.apply("medium");
            case HARD -> Colors.RED.apply("hard");
            default -> throw new IllegalArgumentException("Unknown level: " + level);
        };
    }

    // for non-interactive mode
    public static String test(String word, String userWord) {
        if (word.length() != userWord.length()) {
            return Colors.RED.apply("[!] Different word lengths");
        }

        StringBuilder result = new StringBuilder("*".repeat(word.length()));

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == userWord.charAt(i)) {
                result.setCharAt(i, word.charAt(i));
            }
        }

        result.append(word.equalsIgnoreCase(userWord) ? ";POS" : ";NEG");
        return result.toString();
    }

    public boolean canParseInt(String str){
        try{
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
    }

    private Level getLevelFromUser(){
        Scanner reader = new Scanner(System.in);
        int intDiff = 0;
        
        while (true) {
            ConsolePrinter.printDifficulties();
            System.out.print("Выберите номер сложности: ");
            String input = reader.nextLine().trim();
            
            Printer.clearConsole();
            if (input.isEmpty()){
                return Level.values()[RANDOM.nextInt(Level.values().length)]; // random level
            } else if (canParseInt(input) && 0 < Integer.parseInt(input) && Integer.parseInt(input) < 4){
                intDiff = Integer.parseInt(input);
                break;
            } else {
                System.out.println(Colors.RED.apply("Введите число от 1 до 3"));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Printer.clearConsole();
                continue;
            }
        }
        Level level = null;
        switch (intDiff){
            case 1:
                level = Level.EASY;
                break;
            case 2:
                level = Level.MEDIUM;
                break;
            case 3:
                level = Level.HARD;
                break;
        }
        return level;
    }

    // this func return all positions of char in word 
    public ArrayList<Integer> tryToGuess(char c) {
        ArrayList<Integer> pos = new ArrayList<Integer>();
        char[] chars = secretWord.toCharArray();
        for (int i=0; i<chars.length; i++){
            if (chars[i] == c){
                pos.add(i);
            }
        }

        return pos;
    }

    public void helloMessage(){
        Printer.clearConsole();
        System.out.println("\n\n\n\n\n\n\n");
        System.out.print(Colors.YELLOW);
        System.out.println("\t\t\t\t==================================================");
        System.out.println("\t\t\t\t||      W e l c o m e    t o    t h e           ||");
        System.out.println("\t\t\t\t||         H a n g m a n   G a m e              ||");
        System.out.println("\t\t\t\t==================================================");
        System.out.println(Colors.RESET);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Printer.clearConsole();
    }

    public void play(){

        Scanner input = new Scanner(System.in);
        HangmanPrinter printer = new HangmanPrinter(hangman);
        StringBuilder result = new StringBuilder("*".repeat(secretWord.length()));

        while (!hangman.isDead() && !isWin()){
            printer.render();
            System.out.println("Категория: "+this.category);
            System.out.println("Сложность: "+levelToStr(this.level)+"\n");

            // checking attempts count for hint
            if (hangman.getCountOfAllTryings()-hangman.getCountIncorrectAnswers() <= 3){
                System.out.println(Colors.RED.apply("Подсказка: ")+this.hint+"\n");
            }

            System.out.println("Слово: " + result + "\n");
            System.out.print("Введите букву, которая может содержаться в слове: ");
            String userInput = input.nextLine().trim();

            // cheching for incorrect input
            if (userInput.isEmpty() || userInput.length() != 1){
                System.out.println(Colors.RED.apply("ВВЕДИТЕ БУКВУ"));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                continue;
            }

            char c = userInput.charAt(0);
            ArrayList<Integer> pos = tryToGuess(c);
            char[] charSecretWord = this.secretWord.toCharArray();
            hangman.isRightGuess(!pos.isEmpty());

            if (!pos.isEmpty()){
                for (int i=0; i<pos.size(); i++){
                    result.setCharAt(pos.get(i), c);
                    charSecretWord[pos.get(i)] = '#';
                }
                this.secretWord = new String(charSecretWord);
            }
        }

        printer.render();
        if (isWin()){
            System.out.println("Категория: "+this.category);
            System.out.println("Сложность: "+levelToStr(this.level)+"\n");
            System.out.println("Слово: "+ Colors.GREEN.apply(result.toString())+"\n");
            HangmanPrinter.winPrint();
        }
    }

    private String getCategoryFromUser(String[] categories){
        Scanner reader = new Scanner(System.in);
        
        int pos = 0;

        while (true){
            ConsolePrinter.printCategories(categories);
            System.out.print("Выбери номер категории: ");
            String input = reader.nextLine().trim();
            Printer.clearConsole();

            if (input.isEmpty()){
                return categories[RANDOM.nextInt(categories.length)];
            } else if (canParseInt(input) && Integer.parseInt(input) > 0 && Integer.parseInt(input) < categories.length+1){
                pos = Integer.parseInt(input)-1;
                break;
            } else {
                System.out.println(Colors.RED.apply("Введите число от 1 до "+categories.length));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                Printer.clearConsole();
                continue;
            }
        }
        return categories[pos];
    }

    private boolean isWin(){
        String str = "#".repeat(this.secretWord.length());
        return this.secretWord.equals(str);
    }

}
