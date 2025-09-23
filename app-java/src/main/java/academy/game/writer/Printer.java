package academy.game.writer;

import academy.game.Hangman;

public class Printer {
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

    private boolean matrix[][] = new boolean[15][25];
    private final Hangman hangman;

    public Printer(Hangman hangman){
        this.hangman = hangman;
        for (int i=0; i<25; i++){
            matrix[14][i] = true;
        }
    }

    public static void clearConsole() {
        System.out.print("\033[2J\033[H");
        System.out.flush();
        System.out.print("\033[2J\033[H");
        System.out.flush();
    }

    void applyChanges(boolean[][] arr){
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                if (arr[i][j]) {
                    matrix[i][j] = arr[i][j];
                }
            }
        }
    }

    public void render(){
        clearConsole();
        String color = "";
        switch (this.hangman.getLevel()){
            case EASY:
                switch (this.hangman.getCountIncorrectAnswers()){
                    case 1:
                        applyChanges(firstPartOfPillar());
                        color = Colors.GREEN;
                        break;
                    case 2:
                        applyChanges(secondPartOfPillar());
                        color = Colors.GREEN;
                        break;
                    case 3:
                        applyChanges(firstPartOfBeam());
                        color = Colors.GREEN;
                        break;
                    case 4:
                        applyChanges(secondPartOfBeam());
                        color = Colors.YELLOW;
                        break;
                    case 5:
                        applyChanges(firstPartOfRope());
                        color = Colors.YELLOW;
                        break;
                    case 6:
                        applyChanges(secondPartOfRope());
                        color = Colors.YELLOW;
                        break;
                    case 7:
                        applyChanges(head());
                        color = Colors.ORANGE;
                        break;
                    case 8:
                        applyChanges(body());
                        color = Colors.ORANGE;
                        break;
                    case 9:
                        applyChanges(rightHand());
                        color = Colors.ORANGE;
                        break;
                    case 10:
                        applyChanges(leftHand());
                        color = Colors.RED;
                        break;
                    case 11:
                        applyChanges(rightLeg());
                        color = Colors.RED;
                        break;
                    case 12:
                        applyChanges(leftLeg());
                        color = Colors.RED;
                        break;
                }
                break;
            case MEDIUM:
                switch (this.hangman.getCountIncorrectAnswers()){
                    case 1:
                        applyChanges(firstPartOfPillar());
                        applyChanges(secondPartOfPillar());
                        color = Colors.GREEN;
                        break;
                    case 2:
                        applyChanges(firstPartOfBeam());
                        applyChanges(secondPartOfBeam());
                        color = Colors.GREEN;
                        break;
                    case 3:
                        applyChanges(firstPartOfRope());
                        applyChanges(secondPartOfRope());
                        color = Colors.YELLOW;
                        break;
                    case 4:
                        applyChanges(head());
                        applyChanges(body());
                        color = Colors.YELLOW;
                        break;
                    case 5:
                        applyChanges(rightHand());
                        color = Colors.ORANGE;
                        break;
                    case 6:
                        applyChanges(leftHand());
                        color = Colors.ORANGE;
                        break;
                    case 7:
                        applyChanges(rightLeg());
                        color = Colors.RED;
                        break;
                    case 8:
                        applyChanges(leftLeg());
                        color = Colors.RED;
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
                        color = Colors.GREEN;
                        break;
                    case 1:
                        applyChanges(head());
                        color = Colors.GREEN;
                        break;
                    case 2:
                        applyChanges(body());
                        color = Colors.GREEN;
                        break;
                    case 3:
                        applyChanges(rightHand());
                        color = Colors.YELLOW;
                        break;
                    case 4:
                        applyChanges(leftHand());
                        color = Colors.YELLOW;
                        break;
                    case 5:
                        applyChanges(rightLeg());
                        color = Colors.RED;
                        break;
                    case  6:
                        applyChanges(leftLeg());
                        color = Colors.RED;
                        break;
                }
                break;

        }
        drawHangman();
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

    public static void viewDeadPic(){
        clearConsole();
        System.out.print(Colors.ECHO_RED);
        for (int i=0; i<deadPic.length; i++){
            System.out.println(deadPic[i]);
        }
        System.out.println();
        System.out.println("ВЫ ПРОИГРАЛИ"+Colors.RESET);
    }

    public void drawHangman(){
        clearConsole();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                if (matrix[i][j]){
                    System.out.print(hangmanSourceMatrix[i].charAt(j));
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        System.out.println();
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

    public static void winPrint(){
        String[] cat = new String[]{
            "  ⠀⠀ ⠀⠀⠀⠀⠀⠀⢠⣿⣶⣄⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀",
            "  ⠀⠀⠀⠀⠀⠀⢀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣶⣦⣄⣀⡀⣠⣾⡇⠀⠀⠀⠀",
            "  ⠀⠀⠀⠀⠀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀",
            "  ⠀⠀⠀⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⢿⣿⣿⡇⠀⠀⠀⠀",
            "  ⣶⣿⣦⣜⣿⣿⣿⡟⠻⣿⣿⣿⣿⣿⣿⣿⡿⢿⡏⣴⣺⣦⣙⣿⣷⣄⠀⠀⠀",
            "  ⣯⡇⣻⣿⣿⣿⣿⣷⣾⣿⣬⣥⣭⣽⣿⣿⣧⣼⡇⣯⣇⣹⣿⣿⣿⣿⣧⠀⠀",
            "  ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠸⣿⣿⣿⣿⣿⣿⣿⣷"};

        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Printer.clearConsole();
        System.out.println("\n\n\n");
        System.out.print(Colors.GREEN);
        for (int i=0; i<cat.length; i++){
            System.out.println("\t\t\t\t\t"+cat[i]);
        }
        System.out.println("\t\t\t\t==================================================");
        System.out.println("\t\t\t\t||                    Y O U                     ||");
        System.out.println("\t\t\t\t||                 W    I    N                  ||");
        System.out.println("\t\t\t\t==================================================");
        System.out.println(Colors.RESET);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Printer.clearConsole();
    }

}
