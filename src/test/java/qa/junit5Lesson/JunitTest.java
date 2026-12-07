package qa.junit5Lesson;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class JunitTest {

    @Test
    void junitTest() {
        assertAll(
                () -> assertTrue(1 < 2),
                () -> assertFalse(1 > 2),
                () -> assertEquals(1, 1),
                () -> assertNotEquals(1, 2)
        );
    }
    @ParameterizedTest
    @MethodSource("wordLetterCountProvider")
    void paramtTest(String name, int age){
        System.out.println("Имя: " + name + ", кол-во букв: " + age);
    }

    static Stream<Arguments> wordLetterCountProvider() {
        return Stream.of(
                Arguments.of("Mishka", 6),
                Arguments.of("Andrey", 6),
                Arguments.of("Vasya", 4),
                Arguments.of("Nastya", 6)
        );
    }
}
