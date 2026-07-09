package com.dsavisualizer.algorithms;

import com.dsavisualizer.models.ActionType;
import com.dsavisualizer.models.AnimationStep;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractSearchAlgorithm implements SearchAlgorithm {

    protected List<AnimationStep> steps;
    protected int comparisons;

    @Override
    public final List<AnimationStep> generateSteps(int[] input, int target) {
        this.steps = new ArrayList<>();
        this.comparisons = 0;
        int[] working = input.clone();
        int resultIndex = search(working, target);
        if (resultIndex >= 0) {
            record(working, new int[]{resultIndex}, ActionType.FOUND_SEARCH);
        } else {
            record(working, new int[0], ActionType.NOT_FOUND_SEARCH);
        }
        return steps;
    }

    /** Returns the index of target in arr, or -1 if not found. */
    protected abstract int search(int[] arr, int target);

    protected boolean checkCurrent(int[] arr, int index, int target) {
        comparisons++;
        record(arr, new int[]{index}, ActionType.CURRENT_SEARCH);
        return arr[index] == target;
    }

    protected void record(int[] arr, int[] highlighted, ActionType action) {
        steps.add(new AnimationStep(arr, highlighted, action, comparisons, 0));
    }
}
