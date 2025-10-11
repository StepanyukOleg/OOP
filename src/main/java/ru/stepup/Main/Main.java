package ru.stepup.Main;

import ru.stepup.MethodsByThemes.Theme10;
import ru.stepup.collectionsStreamReflection.pairwise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n-------------------\nTheme  10. Part 1. Task 1.\n-------------------\n");
        pairwise.runPairwise();
        System.out.println("\n-------------------\nTheme  10. Part 1. Task 2.\n-------------------\n");
        Theme10.BubbleExample();
        System.out.println("\n-------------------\nTheme  10. Part 1. Task 3.\n-------------------\n");
        Theme10.ReverseExample();
        System.out.println("\n-------------------\nTheme  10. Part 2. Task 1.\n-------------------\n");
        List<String> words = Arrays.asList("Привет", "как", "дела");
        String result = Theme10.getStringFromStream(words.stream());
        System.out.println(result);
        System.out.println("\n-------------------\nTheme  10. Part 2. Task 2.\n-------------------\n");
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
        Theme10.printList(list);
    }
}
