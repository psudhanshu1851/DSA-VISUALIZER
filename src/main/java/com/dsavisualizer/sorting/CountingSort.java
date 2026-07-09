package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;

/**
 * Counting Sort - a non-comparison based sort. Supports negative values by
 * offsetting into the counting array internally; the visualized array
 * always shows the real (unshifted) values.
 */
public class CountingSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        if (arr.length == 0) {
            return;
        }
        int min = arr[0];
        int max = arr[0];
        for (int value : arr) {
            if (value < min) min = value;
            if (value > max) max = value;
        }
        int range = max - min + 1;
        int[] count = new int[range];
        for (int value : arr) {
            count[value - min]++;
        }
        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }
        int[] output = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            int bucket = arr[i] - min;
            output[count[bucket] - 1] = arr[i];
            count[bucket]--;
        }
        for (int i = 0; i < arr.length; i++) {
            overwrite(arr, i, output[i]);
        }
    }

    @Override
    public String getName() {
        return "Counting Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n + k) | Average: O(n + k) | Worst: O(n + k)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(n + k)";
    }
}
