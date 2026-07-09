package com.dsavisualizer;

import com.dsavisualizer.algorithms.SortAlgorithm;
import com.dsavisualizer.factories.AlgorithmFactory;
import com.dsavisualizer.models.AnimationStep;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies every registered sorting algorithm produces a correctly sorted
 * array (compared against java.util.Arrays.sort) across a range of edge
 * cases: empty arrays, single elements, duplicates, negatives, already
 * sorted, and reverse sorted input.
 */
class SortingAlgorithmsTest {

    private static int[][] testCases() {
        return new int[][]{
                {5, 3, 8, 1, 9, 2, 7, 4, 6, 0},
                {1},
                {},
                {2, 2, 2, 2, 2},
                {-5, 3, -8, 1, 9, -2, 0, -100, 42},
                {100, 99, 98, 97, 96, 95},
                {1, 2, 3, 4, 5, 6, 7, 8},
                {7, 7, 7, 1, 1, 9, 9, 3}
        };
    }

    @Test
    void allSortAlgorithmsSortAllTestCasesCorrectly() {
        for (String algorithmName : AlgorithmFactory.getSortAlgorithmNames()) {
            for (int[] original : testCases()) {
                SortAlgorithm algorithm = AlgorithmFactory.createSortAlgorithm(algorithmName);
                List<AnimationStep> steps = algorithm.generateSteps(original);

                int[] expected = original.clone();
                Arrays.sort(expected);

                int[] actual = steps.isEmpty() ? original.clone() : steps.get(steps.size() - 1).getArray();

                assertArrayEquals(expected, actual,
                        algorithmName + " failed to correctly sort " + Arrays.toString(original));
            }
        }
    }

    @Test
    void factoryReturnsAllExpectedSortAlgorithms() {
        String[] names = AlgorithmFactory.getSortAlgorithmNames();
        assertTrue(names.length >= 9, "Expected at least 9 sorting algorithms to be registered");
    }
}
