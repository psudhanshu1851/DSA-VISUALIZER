package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;

public class BubbleSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swappedAny = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (compare(arr, j, j + 1)) {
                    swap(arr, j, j + 1);
                    swappedAny = true;
                }
            }
            if (!swappedAny) {
                break;
            }
        }
    }

    @Override
    public String getName() {
        return "Bubble Sort";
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
