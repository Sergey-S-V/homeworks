package org.example.homeworks.javacore.countelements;

import java.util.HashMap;
import java.util.Map;

public class CountElementsTask {

    static <T> Map<T, Integer> countElements(T[] array) {
        Map<T, Integer> counts = new HashMap<>();

        if (array == null || array.length == 0) {
            return counts;
        }

        for (T element : array) {
            Integer countByElement = counts.getOrDefault(element, 0);
            counts.put(element, ++countByElement);
        }

        return counts;
    }

}
