package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;
import com.dsavisualizer.models.ActionType;

public class InsertionSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            record(arr, new int[]{i}, ActionType.PIVOT);
            while (j >= 0) {
                comparisons++;
                record(arr, new int[]{j, j + 1}, ActionType.COMPARE);
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    swaps++;
                    record(arr, new int[]{j, j + 1}, ActionType.OVERWRITE);
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
            record(arr, new int[]{j + 1}, ActionType.OVERWRITE);
        }
    }

    @Override
    public String getName() {
        return "Insertion Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n) | Average: O(n^2) | Worst: O(n^2)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(1)";
    }
}
