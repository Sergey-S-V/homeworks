package org.example.homeworks.javacore.countelements;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CountElementsTaskTest {

    @ParameterizedTest
    @MethodSource("testCasesCountElements")
    <T> void shouldCountElements(
            T[] array,
            Map<T, Integer> expected
    ) {
        assertEquals(
                expected,
                CountElementsTask.countElements(array)
        );
    }

    private static Stream<Arguments> testCasesCountElements() {

        return Stream.of(
                Arguments.of(
                        new String[]{"Java", "Python", "Java", "C++", "Python", "Java"},
                        Map.of("Java", 3, "Python", 2, "C++", 1)
                ),
                Arguments.of(
                        new Integer[]{1, 2, 3, 1, 2, 1, 5, 5, 5, 5},
                        Map.of(1, 3, 2, 2, 3, 1, 5, 4)
                ),
                Arguments.of(
                        null,
                        Map.of()
                ),
                Arguments.of(
                        new Integer[]{},
                        Map.of()
                ),
                Arguments.of(
                        new Integer[]{1, 1, 1, 1, 1},
                        Map.of(1, 5)
                ),
                Arguments.of(
                        new Integer[]{1, 2, 3, 4},
                        Map.of(1, 1, 2, 1, 3, 1, 4, 1)
                )
        );
    }

}