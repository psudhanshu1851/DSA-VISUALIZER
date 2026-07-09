package com.dsavisualizer.sorting;

import com.dsavisualizer.algorithms.AbstractSortAlgorithm;
import com.dsavisualizer.models.ActionType;

public class ShellSort extends AbstractSortAlgorithm {

    @Override
    protected void sort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                record(arr, new int[]{i}, ActionType.PIVOT);
                while (j >= gap) {
                    comparisons++;
                    record(arr, new int[]{j - gap, j}, ActionType.COMPARE);
                    if (arr[j - gap] > temp) {
                        arr[j] = arr[j - gap];
                        swaps++;
                        record(arr, new int[]{j}, ActionType.OVERWRITE);
                        j -= gap;
                    } else {
                        break;
                    }
                }
                arr[j] = temp;
                record(arr, new int[]{j}, ActionType.OVERWRITE);
            }
        }
    }

    @Override
    public String getName() {
        return "Shell Sort";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(n log n) | Average: O(n^1.3) | Worst: O(n^2)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(1)";
    }
}
