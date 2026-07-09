package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;
import com.dsavisualizer.models.ActionType;

public class MergeSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    private void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int[] leftArr = new int[mid - left + 1];
        int[] rightArr = new int[right - mid];
        System.arraycopy(arr, left, leftArr, 0, leftArr.length);
        System.arraycopy(arr, mid + 1, rightArr, 0, rightArr.length);

        int i = 0, j = 0, k = left;
        while (i < leftArr.length && j < rightArr.length) {
            comparisons++;
            record(arr, new int[]{left + i, mid + 1 + j}, ActionType.COMPARE);
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            swaps++;
            record(arr, new int[]{k}, ActionType.MERGE_WRITE);
            k++;
        }
        while (i < leftArr.length) {
            arr[k] = leftArr[i];
            swaps++;
            record(arr, new int[]{k}, ActionType.MERGE_WRITE);
            i++;
            k++;
        }
        while (j < rightArr.length) {
            arr[k] = rightArr[j];
            swaps++;
            record(arr, new int[]{k}, ActionType.MERGE_WRITE);
            j++;
            k++;
        }
    }

    @Override
    public String getName() {
        return "Merge Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n log n) | Average: O(n log n) | Worst: O(n log n)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(n)";
    }
}
