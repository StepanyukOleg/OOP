package ru.stepup.collectionsStreamReflection;

import java.util.Arrays;

public class pairwise {
    public static void runPairwise() {
        int N = 10;

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = i + 1;
        }

        for (int i = 0; i < N; i += 2) {
            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}