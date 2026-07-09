package com.dsavisualizer.models;

import java.util.Arrays;

/**
 * An immutable snapshot of the array (or a portion of algorithm state)
 * at one point in time, plus metadata describing what just happened.
 * A sorting/searching algorithm produces an ordered list of these,
 * which the AnimationEngine later plays back frame by frame.
 */
public final class AnimationStep {

    private final int[] array;
    private final int[] highlighted;
    private final ActionType action;
    private final int comparisons;
    private final int swaps;
    /** Number of leading (or arbitrary, per algorithm) indices considered final/sorted so far. Only used during reveal. */
    private final int sortedCount;

    public AnimationStep(int[] array, int[] highlighted, ActionType action, int comparisons, int swaps) {
        this(array, highlighted, action, comparisons, swaps, 0);
    }

    public AnimationStep(int[] array, int[] highlighted, ActionType action, int comparisons, int swaps, int sortedCount) {
        this.array = array.clone();
        this.highlighted = highlighted == null ? new int[0] : highlighted.clone();
        this.action = action;
        this.comparisons = comparisons;
        this.swaps = swaps;
        this.sortedCount = sortedCount;
    }

    public int[] getArray() {
        return array.clone();
    }

    public int[] getHighlighted() {
        return highlighted.clone();
    }

    public ActionType getAction() {
        return action;
    }

    public int getComparisons() {
        return comparisons;
    }

    public int getSwaps() {
        return swaps;
    }

    public int getSortedCount() {
        return sortedCount;
    }

    @Override
    public String toString() {
        return "AnimationStep{action=" + action + ", highlighted=" + Arrays.toString(highlighted)
                + ", comparisons=" + comparisons + ", swaps=" + swaps + "}";
    }
}
