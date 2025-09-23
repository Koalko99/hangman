package academy;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.ArrayList;

import academy.game.Engine;
import academy.game.writer.Colors;

import org.junit.jupiter.api.Test;

public class EngineTest{

    @Test
    void nonInteractiveTest1(){
        String word = "окно";
        String userWord = "окно";
        String expectedResult = "окно;POS";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }

    @Test
    void nonInteractiveTest2(){
        String word = "саша";
        String userWord = "маша";
        String expectedResult = "*аша;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }

    @Test
    void nonInteractiveTest3(){
        String word = "лось";
        String userWord = "лиса";
        String expectedResult = "л*с*;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }

    @Test
    void nonInteractiveTest4(){
        String word = "код";
        String userWord = "кот";
        String expectedResult = "ко*;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }

    @Test
    void nonInteractiveTest5(){
        String word = "дом";
        String userWord = "дома";
        String expectedResult = Colors.RED + "[!] Different word lengths" + Colors.RESET;
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }
    
    @Test
    void nonInteractiveTest6(){
        String word = "конфигурация";
        String userWord = "конфедерация";
        String expectedResult = "конф***рация;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }
    
    @Test
    void nonInteractiveTest7(){
        String word = "информация";
        String userWord = "деформация";
        String expectedResult = "**формация;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }
    
    @Test
    void nonInteractiveTest8(){
        String word = "объект";
        String userWord = "объект";
        String expectedResult = "объект;POS";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }
    
    @Test
    void nonInteractiveTest9(){
        String word = "москва";
        String userWord = "россия";
        String expectedResult = "*ос***;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }
    
    @Test
    void nonInteractiveTest10(){
        String word = "пппппп";
        String userWord = "фыаппв";
        String expectedResult = "***пп*;NEG";
        assertThat(Engine.test(word, userWord)).isEqualTo(expectedResult);
    }


    @Test
    void charPositionTest1(){
        String word = "борода";
        char c = 'р';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{2};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest2(){
        String word = "шкаф";
        char c = 'ш';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{0};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest3(){
        String word = "даша";
        char c = 'ю';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{-1};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest4(){
        String word = "компьютер";
        char c = 'ь';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{4};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest5(){
        String word = "ники";
        char c = 'и';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{1, 3};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest6(){
        String word = "лабрадор";
        char c = 'а';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{1, 4};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest7(){
        String word = "телефон";
        char c = 'е';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{1, 3};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest8(){
        String word = "электроперфоратор";
        char c = 'р';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{5, 9, 12, 16};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest9(){
        String word = "позиция";
        char c = 'и';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{3, 5};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }
    @Test
    void charPositionTest10(){
        String word = "загадка";
        char c = 'а';
        ArrayList<Integer> pos = Engine.tryToGuess(word, c);
        int[] srcArray = new int[]{1, 3, 6};
        for (int i=0; i<pos.size(); i++){
            assertThat(pos.get(i)).isEqualTo(srcArray[i]);
        }
    }


}