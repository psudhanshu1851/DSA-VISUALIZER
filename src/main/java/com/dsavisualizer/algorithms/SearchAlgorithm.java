package com.dsavisualizer.algorithms;

import com.dsavisualizer.models.AnimationStep;

import java.util.List;

/**
 * Strategy interface implemented by every searching algorithm.
 */
public interface SearchAlgorithm {

    /**
     * Runs the search for {@code target} against {@code input} and returns
     * the ordered list of animation steps to visualize the process.
     * Some search algorithms (binary/interpolation/jump) require the array
     * to be sorted beforehand - callers are responsible for that.
     */
    List<AnimationStep> generateSteps(int[] input, int target);

    String getName();

    String getTimeComplexity();

    String getSpaceComplexity();

    /** Whether this algorithm requires a sorted array to function correctly. */
    boolean requiresSortedArray();
}
