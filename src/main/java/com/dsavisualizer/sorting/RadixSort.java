package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;

/**
 * LSD Radix Sort - a non-comparison based sort. Since radix sort natively
 * only handles non-negative integers, negative values are handled by
 * shifting the whole array up by |min| before sorting and shifting it back
 * down afterwards; both shifts are recorded as animation steps so the
 * visualization stays truthful about what is happening to the data.
 */
public class RadixSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        if (arr.length == 0) {
            return;
        }
        int min = arr[0];
        for (int value : arr) {
            if (value < min) min = value;
        }
        int shift = min < 0 ? -min : 0;
        if (shift != 0) {
            for (int i = 0; i < arr.length; i++) {
                overwrite(arr, i, arr[i] + shift);
            }
        }

        int max = arr[0];
        for (int value : arr) {
            if (value > max) max = value;
        }
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }

        if (shift != 0) {
            for (int i = 0; i < arr.length; i++) {
                overwrite(arr, i, arr[i] - shift);
            }
        }
    }

    private void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int value : arr) {
            int digit = (value / exp) % 10;
            count[digit]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }
        for (int i = 0; i < n; i++) {
            overwrite(arr, i, output[i]);
        }
    }

    @Override
    public String getName() {
        return "Radix Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(nk) | Average: O(nk) | Worst: O(nk)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(n + k)";
    }
}
