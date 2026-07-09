package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;
import com.dsavisualizer.models.ActionType;

public class QuickSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        markPivot(arr, high);
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            record(arr, new int[]{j, high}, ActionType.COMPARE);
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    @Override
    public String getName() {
        return "Quick Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n log n) | Average: O(n log n) | Worst: O(n^2)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(log n)";
    }
}
