package ru.stepup.collectionsStreamReflection;

import java.util.ArrayList;

public class Reverse {
    public static void reverse(ArrayList<Integer> intList) {
    int n = intList.size() - 1;
    for (int i = 0; i < intList.size() / 2; i++) {
        int temp = intList.get(i);
        intList.set(i, intList.get(n - i));
        intList.set(n - i, temp);
    }
}
}
