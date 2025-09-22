package academy;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import academy.game.Engine;
import org.junit.jupiter.api.Test;

public class EngineTest{

    @Test
    void nonInteractiveTest1(){
        String word = "окно";
        String userWord = "окно";
        String expectedResult = "окно;POS";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }

    @Test
    void nonInteractiveTest2(){
        String word = "саша";
        String userWord = "маша";
        String expectedResult = "*аша;NEG";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }

    @Test
    void nonInteractiveTest3(){
        String word = "лось";
        String userWord = "лиса";
        String expectedResult = "л*с*;NEG";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }

    @Test
    void nonInteractiveTest4(){
        String word = "код";
        String userWord = "кот";
        String expectedResult = "ко*;NEG";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }

    @Test
    void nonInteractiveTest5(){
        String word = "дом";
        String userWord = "дома";
        String expectedResult = "[!] Different word lengths";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }
    
    @Test
    void nonInteractiveTest6(){
        String word = "конфигурация";
        String userWord = "конфедерация";
        String expectedResult = "конф***рация;NEG";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }
    
    @Test
    void nonInteractiveTest7(){
        String word = "информация";
        String userWord = "деформация";
        String expectedResult = "**формация;NEG";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }
    
    @Test
    void nonInteractiveTest8(){
        String word = "объект";
        String userWord = "объект";
        String expectedResult = "объект;POS";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }
    
    @Test
    void nonInteractiveTest9(){
        String word = "москва";
        String userWord = "россия";
        String expectedResult = "*ос***;NEG";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }
    
    @Test
    void nonInteractiveTest10(){
        String word = "соловей";
        String userWord = "";
        String expectedResult = "[!] Different word lengths";
        assertThat(Engine.test(word, userWord).equals(expectedResult));
    }


    @Test
    void charPositionTest1(){
        String word = "борода";
        char c = 'р';
        assertThat(Engine.tryToStaticGuess(word, c) == 2);
    }
    @Test
    void charPositionTest2(){
        String word = "шкаф";
        char c = 'ш';
        assertThat(Engine.tryToStaticGuess(word, c) == 0);
    }
    @Test
    void charPositionTest3(){
        String word = "даша";
        char c = 'ю';
        assertThat(Engine.tryToStaticGuess(word, c) == -1);
    }
    @Test
    void charPositionTest4(){
        String word = "компьютер";
        char c = 'ь';
        assertThat(Engine.tryToStaticGuess(word, c) == 4);
    }
    @Test
    void charPositionTest5(){
        String word = "ники";
        char c = 'и';
        assertThat(Engine.tryToStaticGuess(word, c) == 1);
    }
    @Test
    void charPositionTest6(){
        String word = "лабрадор";
        char c = 'д';
        assertThat(Engine.tryToStaticGuess(word, c) == 5);
    }
    @Test
    void charPositionTest7(){
        String word = "телефон";
        char c = 'а';
        assertThat(Engine.tryToStaticGuess(word, c) == -1);
    }
    @Test
    void charPositionTest8(){
        String word = "электроперфоратор";
        char c = 'ф';
        assertThat(Engine.tryToStaticGuess(word, c) == 10);
    }
    @Test
    void charPositionTest9(){
        String word = "позиция";
        char c = 'я';
        assertThat(Engine.tryToStaticGuess(word, c) == 6);
    }
    @Test
    void charPositionTest10(){
        String word = "загадка";
        char c = 'а';
        assertThat(Engine.tryToStaticGuess(word, c) == 1);
    }


}