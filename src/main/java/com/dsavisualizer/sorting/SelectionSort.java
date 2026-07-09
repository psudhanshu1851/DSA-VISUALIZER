package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;

public class SelectionSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (compare(arr, minIndex, j)) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                swap(arr, i, minIndex);
            }
        }
    }

    @Override
    public String getName() {
        return "Selection Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n^2) | Average: O(n^2) | Worst: O(n^2)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(1)";
    }
}
