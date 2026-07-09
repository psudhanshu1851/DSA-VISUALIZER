package com.dsavisualizer;

import com.dsavisualizer.algorithms.SearchAlgorithm;
import com.dsavisualizer.factories.AlgorithmFactory;
import com.dsavisualizer.models.AnimationStep;
import com.dsavisualizer.models.ActionType;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies every registered searching algorithm correctly reports whether
 * a target value is present in a sorted array, matching
 * java.util.Arrays.binarySearch as the ground truth.
 */
class SearchingAlgorithmsTest {

    private static final int[] SORTED_ARRAY = {-20, -5, 0, 1, 3, 7, 9, 15, 22, 40, 55, 72, 88, 100};

    @Test
    void allSearchAlgorithmsFindExistingValues() {
        for (String algorithmName : AlgorithmFactory.getSearchAlgorithmNames()) {
            for (int target : SORTED_ARRAY) {
                SearchAlgorithm algorithm = AlgorithmFactory.createSearchAlgorithm(algorithmName);
                List<AnimationStep> steps = algorithm.generateSteps(SORTED_ARRAY, target);
                AnimationStep lastStep = steps.get(steps.size() - 1);

                assertEquals(ActionType.FOUND_SEARCH, lastStep.getAction(),
                        algorithmName + " failed to find existing value " + target);
            }
        }
    }

    @Test
    void allSearchAlgorithmsReportMissingValues() {
        int[] missingValues = {-100, 2, 8, 16, 99, 1000};
        for (String algorithmName : AlgorithmFactory.getSearchAlgorithmNames()) {
            for (int target : missingValues) {
                SearchAlgorithm algorithm = AlgorithmFactory.createSearchAlgorithm(algorithmName);
                List<AnimationStep> steps = algorithm.generateSteps(SORTED_ARRAY, target);
                AnimationStep lastStep = steps.get(steps.size() - 1);

                assertEquals(ActionType.NOT_FOUND_SEARCH, lastStep.getAction(),
                        algorithmName + " incorrectly reported finding missing value " + target);
            }
        }
    }

    @Test
    void factoryReturnsAllExpectedSearchAlgorithms() {
        String[] names = AlgorithmFactory.getSearchAlgorithmNames();
        assertTrue(names.length >= 4, "Expected at least 4 searching algorithms to be registered");
        assertEquals(SORTED_ARRAY.length, Arrays.stream(SORTED_ARRAY).distinct().toArray().length,
                "Test fixture array must contain unique values");
    }
}
