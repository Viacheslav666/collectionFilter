package org.example;

public class Main {
    public static void main(String[] args) {
        String[] src = {"a", "b"};
        String[] out = ArrayUtilsFilter.filter(src, o -> o == null ? null : o.toUpperCase());
        for (String s : out) {
            System.out.println(s.toString());
        }
        CountUtils.count(src).forEach((k, v) -> System.out.println(k + " -> " + v));
    }
}