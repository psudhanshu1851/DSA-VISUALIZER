package com.dsavisualizer.searching;

import com.dsavisualizer.algorithms.AbstractSearchAlgorithm;

public class LinearSearch extends AbstractSearchAlgorithm {

    @Override
    protected int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (checkCurrent(arr, i, target)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String getName() {
        return "Linear Search";
    }

    @Override
    public String getTimeComplexity() {
        return "Best: O(1) | Average: O(n) | Worst: O(n)";
    }

    @Override
    public String getSpaceComplexity() {
        return "O(1)";
    }

    @Override
    public boolean requiresSortedArray() {
        return false;
    }
}
