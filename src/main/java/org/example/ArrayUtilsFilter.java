package org.example;

import java.lang.reflect.Array;

public class ArrayUtilsFilter {
    @SuppressWarnings("unchecked")
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        if (array == null) {
            return null;
        }
        Class<?> componentType = array.getClass().getComponentType();
        int length = array.length;
        T[] newArray = (T[]) Array.newInstance(componentType, length);
        for (int i = 0; i < length; i++) {
            newArray[i] = filter.apply(array[i]);
        }
        return newArray;
    }
}