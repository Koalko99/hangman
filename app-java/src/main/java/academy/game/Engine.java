package academy.game;

import academy.game.words.Generator;
import academy.game.writer.Colors;
import academy.game.writer.Printer;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Engine {

    private final Level level;
    private final Hangman hangman;
    private String secretWord;
    private final String category;
    private final String hint;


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

    // parse level
    private String levelToStr(Level level) {
        return switch (level) {
            case EASY -> Colors.GREEN+"easy"+Colors.RESET;
            case MEDIUM -> Colors.YELLOW+"medium"+Colors.RESET;
            case HARD -> Colors.RED+"hard"+Colors.RESET;
            default -> throw new IllegalArgumentException("Unknown level: " + level);
        };
    }

    // for non-interactive mode
    public static String test(String word, String userWord) {
        if (word.length() != userWord.length()) {
            return Colors.RED + "[!] Different word lengths" + Colors.RESET;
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

    private static Level getLevelFromUser(){
        Scanner reader = new Scanner(System.in);
        System.out.println("Уровни:"+Colors.GREEN+"\n\t1. Easy"+Colors.RESET+Colors.YELLOW+"\n\t2. Medium"+Colors.RESET+Colors.RED+"\n\t3. Hard"+Colors.RESET);
        System.out.print("Выберите номер сложности: ");
        String input = reader.nextLine().trim();
        Printer.clearConsole();
        if (input.isEmpty()){
            return Level.values()[RANDOM.nextInt(Level.values().length)]; // random level
        }
        int intDiff = Integer.parseInt(input);
        Level level;
        switch (Math.abs(intDiff)%4){
            case 1:
                level = Level.EASY;
                break;
            case 2:
                level = Level.MEDIUM;
                break;
            case 3:
                level = Level.HARD;
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + Math.abs(intDiff)%4);
        }
        return level;
    }

    // this func return all positions of char in word 
    public static ArrayList<Integer> tryToGuess(String word, char c) {
        ArrayList<Integer> pos = new ArrayList<Integer>();
        char[] chars = word.toCharArray();
        for (int i=0; i<chars.length; i++){
            if (chars[i] == c){
                pos.add(i);
            }
        }

        return pos;
    }

    public static void helloMessage(){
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
        Printer printer = new Printer(hangman);
        StringBuilder result = new StringBuilder("*".repeat(secretWord.length()));

        while (!hangman.isDead() && !isWin()){
            printer.render();
            System.out.println("Категория: "+this.category);
            System.out.println("Сложность: "+levelToStr(this.level)+"\n");

            // checking attempts count for hint
            if (hangman.getCountOfAllTryings()-hangman.getCountIncorrectAnswers() <= 3){
                System.out.println(Colors.RED+"Подсказка: "+Colors.RESET+this.hint+"\n");
            }

            System.out.println("Слово: " + result + "\n");
            System.out.print("Введите букву, которая может содержаться в слове: "+Colors.RESET);
            String userInput = input.nextLine().trim();

            // cheching for incorrect input
            if (userInput.isEmpty() || userInput.length() != 1){
                System.out.println(Colors.RED + "ВВЕДИТЕ БУКВУ" + Colors.RESET);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                continue;
            }

            char c = userInput.charAt(0);
            ArrayList<Integer> pos = tryToGuess(this.secretWord, c);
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
            System.out.println("Слово: "+ Colors.GREEN + result + Colors.RESET+"\n");
            Printer.winPrint();
        }
    }

    private String getCategoryFromUser(String[] categories){
        Scanner reader = new Scanner(System.in);
        
        System.out.println("Категории: ");
        for (int i=1; i<=categories.length; i++){
            System.out.println("\t"+i + ". " + categories[i-1]);
        }
       
        System.out.print("Выбери номер категории: ");
        String input = reader.nextLine();
        Printer.clearConsole();

        if (input.isEmpty()){
            return categories[RANDOM.nextInt(categories.length)];
        }

        int pos = Math.abs(Integer.parseInt(input)-1) % categories.length;

        return categories[pos];
    }

    private boolean isWin(){
        String str = "#".repeat(this.secretWord.length());
        return this.secretWord.equals(str);
    }

}
