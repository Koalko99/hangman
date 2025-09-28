package academy.game.writer;

import academy.game.Hangman;

public class HangmanPrinter {

    public HangmanPrinter(Hangman hangman){
        this.hangman = hangman;
        boolean[][] m = new boolean[15][25];
        for (int i=0; i<25; i++){
            m[14][i] = true;
        }
        applyChanges(m);
    }

    private static final String[] hangmanSourceMatrix = new String[]{
        "=========================",
        "    ||    //      |      ",
        "    ||   //       |      ",
        "    ||  //       OOO     ",
        "    || //       O   O    ",
        "    ||//         OOO     ",
        "    ||           /|\\    ",
        "    ||          / | \\   ",
        "    ||         /  |  \\  ",
        "    ||           / \\    ",
        "    ||          /   \\   ",
        "    ||         /     \\  ",
        "    ||                   ",
        "    ||                   ",
        "========================="
    };

    private static final String[] deadPic = new String[]{
        "                 uuuuuuu",
        "             uu$$$$$$$$$$$uu",
        "          uu$$$$$$$$$$$$$$$$$uu",
        "        u$$$$$$$$$$$$$$$$$$$$$$$u",
        "       u$$$$$$$$$$$$$$$$$$$$$$$$$u",
        "       u$$$$$$\"   \"$$$\"   \"$$$$$$u",
        "       \"$$$$\"      u$u       $$$$\"",
        "        $$$u       u$u       u$$$",
        "        $$$u      u$$$u      u$$$",
        "         \"$$$$uu$$$   $$$uu$$$$\"",
        "          \"$$$$$$$\"   \"$$$$$$$\"",
        "            u$$$$$$$u$$$$$$$u",
        "             u$\"$\"$\"$\"$\"$\"$u",
        "  uuu        $$u$ $ $ $ $u$$       uuu",
        " u$$$$        $$$$$u$u$u$$$       u$$$$",
        "  $$$$$uu      \"$$$$$$$$$\"     uu$$$$$$",
        "u$$$$$$$$$$$uu    \"\"\"\"\"    uuuu$$$$$$$$$$",
        "$$$$\"\"\"$$$$$$$$$$uuu   uu$$$$$$$$$\"\"\"$$$\"",
        " \"\"\"      \"\"$$$$$$$$$$$uu \"\"$\"\"\"",
        "           uuuu \"\"$$$$$$$$$$uuu",
        "  u$$$uuu$$$$$$$$$uu \"\"$$$$$$$$$$$uuu$$$",
        "  $$$$$$$$$$\"\"\"\"           \"\"$$$$$$$$$$$\"",
        "   \"$$$$$\"                      \"\"$$$$\"\"",
        "     $$$\"                         $$$$\""
    };
    private final Hangman hangman;
    private char[][] matrix = new char[15][25];


    public static void viewDeadPic(){
        char[][] m = new char[26][41];
        String text = "ВЫ ПРОИГРАЛИ";
        for (int i = 0; i < text.length(); i++) {
            m[25][i] = text.charAt(i);
        }
        System.out.print(Colors.ECHO_RED);

        for (int i=0; i<deadPic.length; i++){
            for (int j=0; j<deadPic[i].length(); j++){
                if (deadPic[i].charAt(j) != 0){
                    m[i][j] = deadPic[i].charAt(j);
                } else {
                    m[i][j] = ' ';
                }
            }
        }
        Printer.print(m);
        System.out.println(Colors.RESET);
    }

    public static void winPrint(){
        String[] cat = new String[]{
            "  ⠀⠀ ⠀⠀⠀⠀⠀⠀⢠⣿⣶⣄⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀",
            "  ⠀⠀⠀⠀⠀⠀⢀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣶⣦⣄⣀⡀⣠⣾⡇⠀⠀⠀⠀",
            "  ⠀⠀⠀⠀⠀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀",
            "  ⠀⠀⠀⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⢿⣿⣿⡇⠀⠀⠀⠀",
            "  ⣶⣿⣦⣜⣿⣿⣿⡟⠻⣿⣿⣿⣿⣿⣿⣿⡿⢿⡏⣴⣺⣦⣙⣿⣷⣄⠀⠀⠀",
            "  ⣯⡇⣻⣿⣿⣿⣿⣷⣾⣿⣬⣥⣭⣽⣿⣿⣧⣼⡇⣯⣇⣹⣿⣿⣿⣿⣧⠀⠀",
            "  ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠸⣿⣿⣿⣿⣿⣿⣿⣷"};
        String[] winMessage = {
        "==================================================",
        "||                    Y O U                     ||",
        "||                 W    I    N                  ||",
        "=================================================="};

        char[][] m = new char[14][64];
        
        for (int i=3; i<14; i++){ // init matrix
            for (int j=0; j<54; j++){
                m[i][j] = ' ';
            }
        }

        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (int i=3; i<10; i++){ // add tab's for cat
            for (int j=0; j<5; j++){
                m[i][j] = '\t';
            }
        }

        for (int i=10; i<14; i++){ // add tab's for message
            for (int j=0; j<4; j++){
                m[i][j] = '\t';
            }
        }

        System.out.print(Colors.GREEN);

        // draw cat in matrix
        for (int i=0; i<cat.length; i++){ 
            for (int j=0; j<cat[i].length(); j++){
                m[i+3][j+5] = cat[i].charAt(j);
            }
        }
        for (int i=0; i<winMessage.length; i++){
            for (int j=0; j<winMessage[i].length(); j++){
                m[i+10][j+5] = winMessage[i].charAt(j);
            }
        }
        
        Printer.print(m);
        System.out.println(Colors.RESET);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Printer.clearConsole();
    }

    public void render(){
        Printer.clearConsole();
        String color = "";
        switch (this.hangman.getLevel()){
            case EASY:
                switch (this.hangman.getCountIncorrectAnswers()){
                    case 1:
                        applyChanges(firstPartOfPillar());
                        color = Colors.GREEN.code();
                        break;
                    case 2:
                        applyChanges(secondPartOfPillar());
                        color = Colors.GREEN.code();
                        break;
                    case 3:
                        applyChanges(firstPartOfBeam());
                        color = Colors.GREEN.code();
                        break;
                    case 4:
                        applyChanges(secondPartOfBeam());
                        color = Colors.YELLOW.code();
                        break;
                    case 5:
                        applyChanges(firstPartOfRope());
                        color = Colors.YELLOW.code();
                        break;
                    case 6:
                        applyChanges(secondPartOfRope());
                        color = Colors.YELLOW.code();
                        break;
                    case 7:
                        applyChanges(head());
                        color = Colors.ORANGE.code();
                        break;
                    case 8:
                        applyChanges(body());
                        color = Colors.ORANGE.code();
                        break;
                    case 9:
                        applyChanges(rightHand());
                        color = Colors.ORANGE.code();
                        break;
                    case 10:
                        applyChanges(leftHand());
                        color = Colors.RED.code();
                        break;
                    case 11:
                        applyChanges(rightLeg());
                        color = Colors.RED.code();
                        break;
                    case 12:
                        applyChanges(leftLeg());
                        color = Colors.RED.code();
                        break;
                }
                break;
            case MEDIUM:
                switch (this.hangman.getCountIncorrectAnswers()){
                    case 1:
                        applyChanges(firstPartOfPillar());
                        applyChanges(secondPartOfPillar());
                        color = Colors.GREEN.code();
                        break;
                    case 2:
                        applyChanges(firstPartOfBeam());
                        applyChanges(secondPartOfBeam());
                        color = Colors.GREEN.code();
                        break;
                    case 3:
                        applyChanges(firstPartOfRope());
                        applyChanges(secondPartOfRope());
                        color = Colors.YELLOW.code();
                        break;
                    case 4:
                        applyChanges(head());
                        applyChanges(body());
                        color = Colors.YELLOW.code();
                        break;
                    case 5:
                        applyChanges(rightHand());
                        color = Colors.ORANGE.code();
                        break;
                    case 6:
                        applyChanges(leftHand());
                        color = Colors.ORANGE.code();
                        break;
                    case 7:
                        applyChanges(rightLeg());
                        color = Colors.RED.code();
                        break;
                    case 8:
                        applyChanges(leftLeg());
                        color = Colors.RED.code();
                        break;
                }
                break;
            case HARD:
                switch (hangman.getCountIncorrectAnswers()){
                    case 0:
                        applyChanges(firstPartOfPillar());
                        applyChanges(secondPartOfPillar());
                        applyChanges(firstPartOfBeam());
                        applyChanges(secondPartOfBeam());
                        applyChanges(firstPartOfRope());
                        applyChanges(secondPartOfRope());
                        color = Colors.GREEN.code();
                        break;
                    case 1:
                        applyChanges(head());
                        color = Colors.GREEN.code();
                        break;
                    case 2:
                        applyChanges(body());
                        color = Colors.GREEN.code();
                        break;
                    case 3:
                        applyChanges(rightHand());
                        color = Colors.YELLOW.code();
                        break;
                    case 4:
                        applyChanges(leftHand());
                        color = Colors.YELLOW.code();
                        break;
                    case 5:
                        applyChanges(rightLeg());
                        color = Colors.RED.code();
                        break;
                    case  6:
                        applyChanges(leftLeg());
                        color = Colors.RED.code();
                        break;
                }
                break;

        }
        Printer.print(matrix);
        System.out.println(color + "Количество оставшихся попыток: " + (hangman.getCountOfAllTryings()-hangman.getCountIncorrectAnswers()) + Colors.RESET);

        if (hangman.isDead()){
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            viewDeadPic();
        }
    }


    void applyChanges(boolean[][] arr){
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                if (arr[i][j]) {
                    matrix[i][j] = hangmanSourceMatrix[i].charAt(j);
                } else if (matrix[i][j] == 0) {
                    matrix[i][j] = ' ';
                }
            }
        }
    }

    public static boolean[][] firstPartOfPillar(){
        boolean[][] m = new boolean[15][25];
        for (int i=1; i<14; i++){
            m[i][4] = true;
            m[i][5] = true;
        }
        return m;
    }

    public static boolean[][] secondPartOfPillar(){
        int j = 10;
        boolean[][] m = new boolean[15][25];
        for (int i=1; i<6; i++, j--){
            m[i][j] = true;
            m[i][j+1] = true;
        }
        return m;
    }

    public static boolean[][] firstPartOfBeam(){
        boolean[][] m = new boolean[15][25];
        for (int i=0; i<13; i++){
            m[0][i] = true;
        }
        return m;
    }

    public static boolean[][] secondPartOfBeam(){
        boolean[][] m = new boolean[15][25];
        for (int i=13; i<25; i++){
            m[0][i] = true;
        }
        return m;
    }

    public static boolean[][] firstPartOfRope(){
        boolean[][] m = new boolean[15][25];
        m[1][18] = true;
        return m;
    }

    public static boolean[][] secondPartOfRope(){
        boolean[][] m = new boolean[15][25];
        m[2][18] = true;
        return m;
    }

    public static boolean[][] head(){
        boolean[][] m = new boolean[15][25];
        for (int i=17; i<20; i++){
            m[3][i] = true;
            m[5][i] = true;
        }
        m[4][16] = true;
        m[4][20] = true;
        return m;
    }

    public static boolean[][] body(){
        boolean[][] m = new boolean[15][25];
        for (int i=6; i<9; i++){
            m[i][18] = true;
        }
        return m;
    }

    public static boolean[][] rightHand(){
        boolean[][] m = new boolean[15][25];
        int j = 17;
        for (int i=6; i<9; i++, j--){
            m[i][j] = true;
        }
        return m;
    }

    public static boolean[][] leftHand(){
        boolean[][] m = new boolean[15][25];
        int j = 19;
        for (int i=6; i<9; i++, j++){
            m[i][j] = true;
        }
        return m;
    }

    public static boolean[][] rightLeg(){
        boolean[][] m = new boolean[15][25];
        int j = 17;
        for (int i=9; i<12; i++, j--){
            m[i][j] = true;
        }
        return m;
    }

    public static boolean[][] leftLeg(){
        boolean[][] m = new boolean[15][25];
        int j = 19;
        for (int i=9; i<12; i++, j++){
            m[i][j] = true;
        }
        return m;
    }
}
