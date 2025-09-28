package academy;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import academy.game.writer.HangmanPrinter;
import org.junit.jupiter.api.Test;

public class PrinterTest {

    @Test
    void firstPartOfPillarTest(){
        boolean[][] m = new boolean[15][25];
        for (int i=1; i<14; i++){
            m[i][4] = true;
            m[i][5] = true;
        }
        boolean[][] mt = HangmanPrinter.firstPartOfPillar();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void secondPartOfPillarTest(){
        int j = 10;
        boolean[][] m = new boolean[15][25];
        for (int i=1; i<6; i++, j--){
            m[i][j] = true;
            m[i][j+1] = true;
        }
        boolean[][] mt = HangmanPrinter.secondPartOfPillar();
        for (int i=0; i<15; i++){
            for (j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void firstPartOfBeamTest(){
        boolean[][] m = new boolean[15][25];
        for (int i=0; i<13; i++){
            m[0][i] = true;
        }
        boolean[][] mt = HangmanPrinter.firstPartOfBeam();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void secondPartOfBeamTest(){
        boolean[][] m = new boolean[15][25];
        for (int i=13; i<25; i++){
            m[0][i] = true;
        }
        boolean[][] mt = HangmanPrinter.secondPartOfBeam();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void firstPartOfRopeTest(){
        boolean[][] m = new boolean[15][25];
        m[1][18] = true;
        boolean[][] mt = HangmanPrinter.firstPartOfRope();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void secondPartOfRopeTest(){
        boolean[][] m = new boolean[15][25];
        m[2][18] = true;
        boolean[][] mt = HangmanPrinter.secondPartOfRope();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void headTest(){
        boolean[][] m = new boolean[15][25];
        for (int i=17; i<20; i++){
            m[3][i] = true;
            m[5][i] = true;
        }
        m[4][16] = true;
        m[4][20] = true;
        boolean[][] mt = HangmanPrinter.head();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void bodyTest(){
        boolean[][] m = new boolean[15][25];
        for (int i=6; i<9; i++){
            m[i][18] = true;
        }
        boolean[][] mt = HangmanPrinter.body();
        for (int i=0; i<15; i++){
            for (int j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void rightHandTest(){
        boolean[][] m = new boolean[15][25];
        int j = 17;
        for (int i=6; i<9; i++, j--){
            m[i][j] = true;
        }
        boolean[][] mt = HangmanPrinter.rightHand();
        for (int i=0; i<15; i++){
            for (j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void leftHandTest(){
        boolean[][] m = new boolean[15][25];
        int j = 19;
        for (int i=6; i<9; i++, j++){
            m[i][j] = true;
        }
        boolean[][] mt = HangmanPrinter.leftHand();
        for (int i=0; i<15; i++){
            for (j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void rightLegTest(){
        boolean[][] m = new boolean[15][25];
        int j = 17;
        for (int i=9; i<12; i++, j--){
            m[i][j] = true;
        }
        boolean[][] mt = HangmanPrinter.rightLeg();
        for (int i=0; i<15; i++){
            for (j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }

    @Test
    void leftLegTest(){
        boolean[][] m = new boolean[15][25];
        int j = 19;
        for (int i=9; i<12; i++, j++){
            m[i][j] = true;
        }
        boolean[][] mt = HangmanPrinter.leftLeg();
        for (int i=0; i<15; i++){
            for (j=0; j<25; j++){
                assertThat(m[i][j]).isEqualTo(mt[i][j]);
            }
        }
    }
}
