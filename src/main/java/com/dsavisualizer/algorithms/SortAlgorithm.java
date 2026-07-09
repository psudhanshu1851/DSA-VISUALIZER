package com.dsavisualizer.algorithms;

import com.dsavisualizer.models.AnimationStep;

import java.util.List;

/**
 * Strategy interface (Strategy design pattern) implemented by every
 * sorting algorithm. Each implementation performs the sort against a
 * private copy of the input and records every comparison/swap/overwrite
 * as an AnimationStep, so the algorithm itself has zero knowledge of
 * Swing or the animation engine (Single Responsibility / Dependency
 * Inversion).
 */
public interface SortAlgorithm {

    /**
     * Runs the algorithm on a copy of {@code input} and returns the full
     * ordered list of animation steps needed to visualize it.
     */
    List<AnimationStep> generateSteps(int[] input);

    /** Human readable name shown in the algorithm dropdown. */
    String getName();

    /** Big-O time complexity, best/average/worst - used for the info panel. */
    String getTimeComplexity();

    /** Big-O space complexity - used for the info panel. */
    String getSpaceComplexity();
}
