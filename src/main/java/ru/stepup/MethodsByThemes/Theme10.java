package ru.stepup.MethodsByThemes;

import ru.stepup.collectionsStreamReflection.Reverse;
import ru.stepup.collectionsStreamReflection.bubbleSort;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Theme10 {
    public static void BubbleExample() {
        int[] numbers = {5, 2, 9, 1, 3};
        bubbleSort.runBubbleSort(numbers);
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }

    public static void ReverseExample() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        Reverse.reverse(list);

        System.out.println(list);
    }

    public static String getStringFromStream(Stream<String> stringStream) {
        return stringStream.collect(Collectors.joining(" "));
    }
    public static void printList(ArrayList<Integer> list) {
        list.forEach(element -> System.out.println(element));
    }
}

