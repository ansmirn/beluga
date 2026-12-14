package qa.junit5Lesson;

import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class JunitTest {

    @Test
    @DisplayName("проверка различных JUnit Assert")
    void junitTest() {
        assertAll(
                () -> assertTrue(1 < 2),
                () -> assertFalse(1 > 2),
                () -> assertEquals(1, 1),
                () -> assertNotEquals(1, 2)
        );
    }
    @ParameterizedTest(name = "Количество букв в имени {0}" + ": {1}")
    @MethodSource("wordLetterCountProvider")
    @DisplayName("Проверка количества букв в имени")
    void paramTest(String name, int count){
        System.out.println("Имя: " + name + ", кол-во букв: " + count);
    }

    static Stream<Arguments> wordLetterCountProvider() {
        return Stream.of(
                Arguments.of("Mishka", 6),
                Arguments.of("Andrey", 6),
                Arguments.of("Vasya", 5),
                Arguments.of("Nastya", 6)
        );
    }
}
