package ru.stepup.MethodsByThemes;

import ru.stepup.collectionsStreamReflection.*;

import java.util.ArrayList;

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
}

