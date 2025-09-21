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

    public void render(){
        clearConsole();
        String color = "";
        switch (this.hangman.getLevel()){
            case EASY:
                switch (this.hangman.getCountIncorrectAnswers()){
                    case 1:
                        firstPartOfPillar();
                        color = Colors.GREEN;
                        break;
                    case 2:
                        secondPartOfPillar();
                        color = Colors.GREEN;
                        break;
                    case 3:
                        firstPartOfBeam();
                        color = Colors.GREEN;
                        break;
                    case 4:
                        secondPartOfBeam();
                        color = Colors.YELLOW;
                        break;
                    case 5:
                        firstPartOfRope();
                        color = Colors.YELLOW;
                        break;
                    case 6:
                        secondPartOfRope();
                        color = Colors.YELLOW;
                        break;
                    case 7:
                        head();
                        color = Colors.ORANGE;
                        break;
                    case 8:
                        body();
                        color = Colors.ORANGE;
                        break;
                    case 9:
                        rightHand();
                        color = Colors.ORANGE;
                        break;
                    case 10:
                        leftHand();
                        color = Colors.RED;
                        break;
                    case 11:
                        rightLeg();
                        color = Colors.RED;
                        break;
                    case 12:
                        leftLeg();
                        color = Colors.RED;
                        break;
                }
                break;
            case MEDIUM:
                switch (this.hangman.getCountIncorrectAnswers()){
                    case 1:
                        firstPartOfPillar();
                        secondPartOfPillar();
                        color = Colors.GREEN;
                        break;
                    case 2:
                        firstPartOfBeam();
                        secondPartOfBeam();
                        color = Colors.GREEN;
                        break;
                    case 3:
                        firstPartOfRope();
                        secondPartOfRope();
                        color = Colors.YELLOW;
                        break;
                    case 4:
                        head();
                        body();
                        color = Colors.YELLOW;
                        break;
                    case 5:
                        rightHand();
                        color = Colors.ORANGE;
                        break;
                    case 6:
                        leftHand();
                        color = Colors.ORANGE;
                        break;
                    case 7:
                        rightLeg();
                        color = Colors.RED;
                        break;
                    case 8:
                        leftLeg();;
                        color = Colors.RED;
                        break;
                }
                break;
            case HARD:
                switch (hangman.getCountIncorrectAnswers()){
                    case 0:
                        firstPartOfPillar();
                        secondPartOfPillar();
                        firstPartOfBeam();
                        secondPartOfBeam();
                        firstPartOfRope();
                        secondPartOfRope();
                        color = Colors.GREEN;
                        break;
                    case 1:
                        head();
                        color = Colors.GREEN;
                        break;
                    case 2:
                        body();
                        color = Colors.GREEN;
                        break;
                    case 3:
                        rightHand();
                        color = Colors.YELLOW;
                        break;
                    case 4:
                        leftHand();
                        color = Colors.YELLOW;
                        break;
                    case 5:
                        rightLeg();
                        color = Colors.RED;
                        break;
                    case  6:
                        leftLeg();
                        color = Colors.RED;
                        break;
                }
                break;

        }
        drawHangman();
        System.out.println(color + "Количество оставшихся попыток: " + (hangman.getCountOfAllTryings()-hangman.getCountIncorrectAnswers()) + Colors.RESET);

        if (hangman.isDead()){
            try {
                Thread.sleep(700);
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

    private void firstPartOfPillar(){
        for (int i=1; i<14; i++){
            matrix[i][4] = true;
            matrix[i][5] = true;
        }
    }

    private void secondPartOfPillar(){
        int j = 10;
        for (int i=1; i<6; i++, j--){
            matrix[i][j] = true;
            matrix[i][j+1] = true;
        }
    }

    private void firstPartOfBeam(){
        for (int i=0; i<13; i++){
            matrix[0][i] = true;
        }
    }

    private void secondPartOfBeam(){
        for (int i=13; i<25; i++){
            matrix[0][i] = true;
        }
    }

    private void firstPartOfRope(){
        matrix[1][18] = true;
    }

    private void secondPartOfRope(){
        matrix[2][18] = true;
    }

    private void head(){
        for (int i=17; i<20; i++){
            matrix[3][i] = true;
            matrix[5][i] = true;
        }
        matrix[4][16] = true;
        matrix[4][20] = true;
    }

    private void body(){
        for (int i=6; i<9; i++){
            matrix[i][18] = true;
        }
    }

    private void rightHand(){
        int j = 17;
        for (int i=6; i<9; i++, j--){
            matrix[i][j] = true;
        }
    }

    private void leftHand(){
        int j = 19;
        for (int i=6; i<9; i++, j++){
            matrix[i][j] = true;
        }
    }

    private void rightLeg(){
        int j = 17;
        for (int i=9; i<12; i++, j--){
            matrix[i][j] = true;
        }
    }

    private void leftLeg(){
        int j = 19;
        for (int i=9; i<12; i++, j++){
            matrix[i][j] = true;
        }
    }

    public static void winPrint(){
        String[] cat = new String[]{
            "  ⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣶⣄⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀",
            "  ⠀⠀⠀⠀⠀⠀⢀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣶⣦⣄⣀⡀⣠⣾⡇⠀⠀⠀⠀",
            "  ⠀⠀⠀⠀⠀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀",
            "  ⠀⠀⠀⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⢿⣿⣿⡇⠀⠀⠀⠀",
            "  ⣶⣿⣦⣜⣿⣿⣿⡟⠻⣿⣿⣿⣿⣿⣿⣿⡿⢿⡏⣴⣺⣦⣙⣿⣷⣄⠀⠀⠀",
            "  ⣯⡇⣻⣿⣿⣿⣿⣷⣾⣿⣬⣥⣭⣽⣿⣿⣧⣼⡇⣯⣇⣹⣿⣿⣿⣿⣧⠀⠀",
            "  ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠸⣿⣿⣿⣿⣿⣿⣿⣷"};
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
