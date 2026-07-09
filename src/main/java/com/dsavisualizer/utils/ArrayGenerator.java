package com.dsavisualizer.utils;

import java.util.Random;

/**
 * Utility class producing arrays for the various "Array Settings" modes
 * offered on the home screen (random, reverse, nearly sorted, duplicates,
 * negative values).
 */
public final class ArrayGenerator {

    private static final Random RANDOM = new Random();

    private ArrayGenerator() {
    }

    public static int[] random(int size, int min, int max) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = min + RANDOM.nextInt(max - min + 1);
        }
        return arr;
    }

    public static int[] reverse(int size, int min, int max) {
        int[] arr = random(size, min, max);
        java.util.Arrays.sort(arr);
        int[] reversed = new int[size];
        for (int i = 0; i < size; i++) {
            reversed[i] = arr[size - 1 - i];
        }
        return reversed;
    }

    public static int[] nearlySorted(int size, int min, int max) {
        int[] arr = random(size, min, max);
        java.util.Arrays.sort(arr);
        int swapsToPerform = Math.max(1, size / 10);
        for (int s = 0; s < swapsToPerform; s++) {
            int i = RANDOM.nextInt(size);
            int j = RANDOM.nextInt(size);
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return arr;
    }

    public static int[] withDuplicates(int size, int distinctValues) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = 1 + RANDOM.nextInt(Math.max(1, distinctValues));
        }
        return arr;
    }

    public static int[] withNegatives(int size, int min, int max) {
        int lower = -Math.abs(min);
        int upper = Math.abs(max);
        return random(size, lower, upper);
    }

    public static int[] shuffle(int[] input) {
        int[] arr = input.clone();
        for (int i = arr.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return arr;
    }
}
