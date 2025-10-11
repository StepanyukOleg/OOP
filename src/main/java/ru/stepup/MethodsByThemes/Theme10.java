package ru.stepup.MethodsByThemes;

import ru.stepup.collectionsStreamReflection.*;

public class Theme10 {
    public static void BubbleExample() {
        int[] numbers = {5, 2, 9, 1, 3};
        bubbleSort.runBubbleSort(numbers);
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}

