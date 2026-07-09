package com.dsavisualizer.searching;

import com.dsavisualizer.algorithms.AbstractSearchAlgorithm;

public class BinarySearch extends AbstractSearchAlgorithm {

    @Override
    protected int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (checkCurrent(arr, mid, target)) {
                return mid;
            }
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    @Override
    public String getName() {
        return "Binary Search";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(1) | Average: O(log n) | Worst: O(log n)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(1)";
    }

    @Override
    public boolean requiresSortedArray() {
        return true;
    }
}
