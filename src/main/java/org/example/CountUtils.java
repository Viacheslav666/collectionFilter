package org.example;

import java.util.HashMap;
import java.util.Map;

public class CountUtils {

    public static <T> Map<T, Integer> count(T[] array) {
        if (array.length == 0) {
            return null;
        }
        Map<T, Integer> result = new HashMap<>();
        for (T t : array) {
            result.merge(t, 1, Integer::sum);
        }
        return result;
    }
}
