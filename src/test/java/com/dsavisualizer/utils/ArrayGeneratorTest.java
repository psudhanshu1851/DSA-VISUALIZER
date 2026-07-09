package com.dsavisualizer.utils;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayGeneratorTest {

    @Test
    void randomReturnsRequestedSizeAndRange() {
        int[] result = ArrayGenerator.random(10, -5, 5);

        assertEquals(10, result.length);
        for (int value : result) {
            assertTrue(value >= -5 && value <= 5);
        }
    }

    @Test
    void reverseReturnsDescendingValuesWithinRange() {
        int[] result = ArrayGenerator.reverse(8, 2, 9);

        assertEquals(8, result.length);
        for (int i = 0; i < result.length - 1; i++) {
            assertTrue(result[i] >= result[i + 1]);
        }
        for (int value : result) {
            assertTrue(value >= 2 && value <= 9);
        }
    }

    @Test
    void nearlySortedKeepsSizeAndBounds() {
        int[] result = ArrayGenerator.nearlySorted(12, 0, 20);

        assertEquals(12, result.length);
        for (int value : result) {
            assertTrue(value >= 0 && value <= 20);
        }
    }

    @Test
    void withDuplicatesUsesDistinctValuesWithinRequestedRange() {
        int[] result = ArrayGenerator.withDuplicates(15, 3);

        assertEquals(15, result.length);
        for (int value : result) {
            assertTrue(value >= 1 && value <= 3);
        }

        Set<Integer> distinct = Arrays.stream(result).boxed().collect(Collectors.toSet());
        assertTrue(distinct.size() <= 3);
    }

    @Test
    void withNegativesGeneratesValuesWithinSignedRange() {
        int[] result = ArrayGenerator.withNegatives(10, -3, 6);

        assertEquals(10, result.length);
        for (int value : result) {
            assertTrue(value >= -3 && value <= 6);
        }
    }

    @Test
    void shufflePreservesValuesAndLength() {
        int[] input = {1, 2, 3, 4, 5};
        int[] result = ArrayGenerator.shuffle(input);

        assertEquals(input.length, result.length);

        int[] expectedSorted = input.clone();
        Arrays.sort(expectedSorted);
        int[] actualSorted = result.clone();
        Arrays.sort(actualSorted);
        assertArrayEquals(expectedSorted, actualSorted);
    }
}
