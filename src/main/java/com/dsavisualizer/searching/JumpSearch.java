package com.dsavisualizer.searching;

import com.dsavisualizer.algorithms.AbstractSearchAlgorithm;

public class JumpSearch extends AbstractSearchAlgorithm {

    @Override
    protected int search(int[] arr, int target) {
        int n = arr.length;
        if (n == 0) {
            return -1;
        }
        int step = Math.max(1, (int) Math.sqrt(n));
        int prev = 0;
        int curr = 0;

        while (curr < n && !checkCurrent(arr, curr, target) && arr[curr] < target) {
            prev = curr;
            curr = Math.min(curr + step, n - 1);
            if (prev == curr) {
                break;
            }
        }
        if (curr < n && arr[curr] == target) {
            return curr;
        }

        for (int i = prev; i <= Math.min(curr, n - 1); i++) {
            if (checkCurrent(arr, i, target)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String getName() {
        return "Jump Search";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(1) | Average: O(sqrt n) | Worst: O(sqrt n)";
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
