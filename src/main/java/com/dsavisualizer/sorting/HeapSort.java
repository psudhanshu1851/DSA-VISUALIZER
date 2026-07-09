package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;

public class HeapSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0);
        }
    }

    private void heapify(int[] arr, int n, int rootIndex) {
        int largest = rootIndex;
        int left = 2 * rootIndex + 1;
        int right = 2 * rootIndex + 2;

        if (left < n && compare(arr, left, largest)) {
            largest = left;
        }
        if (right < n && compare(arr, right, largest)) {
            largest = right;
        }
        if (largest != rootIndex) {
            swap(arr, rootIndex, largest);
            heapify(arr, n, largest);
        }
    }

    @Override
    public String getName() {
        return "Heap Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n log n) | Average: O(n log n) | Worst: O(n log n)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(1)";
    }
}
