package com.dsavisualizer.algorithms;

import com.dsavisualizer.models.ActionType;
import com.dsavisualizer.models.AnimationStep;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class providing the bookkeeping (comparison/swap counters, step
 * recording helpers) shared by every concrete sorting strategy. This
 * follows the Template Method idea loosely: subclasses only implement
 * {@link #sort(int[])} using the protected helpers below, and never touch
 * the step list directly.
 */
public abstract class AbstractSortAlgorithm implements SortAlgorithm {

    protected List<AnimationStep> steps;
    protected int comparisons;
    protected int swaps;

    @Override
    public final List<AnimationStep> generateSteps(int[] input) {
        this.steps = new ArrayList<>();
        this.comparisons = 0;
        this.swaps = 0;
        int[] working = input.clone();
        sort(working);
        record(working, new int[0], ActionType.IDLE);
        return steps;
    }

    /** Subclasses implement the actual sorting logic here, using record()/compare()/swap() helpers. */
    protected abstract void sort(int[] arr);

    protected boolean compare(int[] arr, int i, int j) {
        comparisons++;
        record(arr, new int[]{i, j}, ActionType.COMPARE);
        return arr[i] > arr[j];
    }

    protected void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
        swaps++;
        record(arr, new int[]{i, j}, ActionType.SWAP);
    }

    protected void overwrite(int[] arr, int index, int value) {
        arr[index] = value;
        swaps++;
        record(arr, new int[]{index}, ActionType.OVERWRITE);
    }

    protected void markPivot(int[] arr, int index) {
        record(arr, new int[]{index}, ActionType.PIVOT);
    }

    protected void record(int[] arr, int[] highlighted, ActionType action) {
        steps.add(new AnimationStep(arr, highlighted, action, comparisons, swaps));
    }
}
