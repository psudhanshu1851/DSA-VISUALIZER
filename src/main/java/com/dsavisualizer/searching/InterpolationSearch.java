package com.dsavisualizer.searching;

import com.dsavisualizer.algorithms.AbstractSearchAlgorithm;

public class InterpolationSearch extends AbstractSearchAlgorithm {

    @Override
    protected int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high && target >= arr[low] && target <= arr[high]) {
            if (low == high) {
                return checkCurrent(arr, low, target) ? low : -1;
            }
            int pos = low + (int) (((long) (high - low) * (target - arr[low])) / (arr[high] - arr[low]));
            pos = Math.max(low, Math.min(high, pos));

            if (checkCurrent(arr, pos, target)) {
                return pos;
            }
            if (arr[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }
        return -1;
    }

    @Override
    public String getName() {
        return "Interpolation Search";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(1) | Average: O(log log n) | Worst: O(n)";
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
