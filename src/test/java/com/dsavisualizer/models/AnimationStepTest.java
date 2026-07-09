package com.dsavisualizer.models;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnimationStepTest {

    @Test
    void constructorCopiesArraysAndCapturesMetadata() {
        int[] array = {3, 1, 2};
        int[] highlighted = {1, 2};
        AnimationStep step = new AnimationStep(array, highlighted, ActionType.SWAP, 4, 2, 1);

        assertArrayEquals(array, step.getArray());
        assertArrayEquals(highlighted, step.getHighlighted());
        assertEquals(ActionType.SWAP, step.getAction());
        assertEquals(4, step.getComparisons());
        assertEquals(2, step.getSwaps());
        assertEquals(1, step.getSortedCount());

        array[0] = 99;
        highlighted[0] = 99;

        assertEquals(3, step.getArray()[0]);
        assertEquals(1, step.getHighlighted()[0]);
    }

    @Test
    void nullHighlightedValuesAreNormalizedToEmptyArray() {
        AnimationStep step = new AnimationStep(new int[]{1}, null, ActionType.IDLE, 0, 0);

        assertNotNull(step.getHighlighted());
        assertEquals(0, step.getHighlighted().length);
    }

    @Test
    void toStringIncludesKeyMetadata() {
        AnimationStep step = new AnimationStep(new int[]{1, 2}, new int[]{0}, ActionType.COMPARE, 1, 0);

        String text = step.toString();

        assertTrue(text.contains("COMPARE"));
        assertTrue(text.contains("[0]"));
        assertTrue(text.contains("comparisons=1"));
        assertTrue(text.contains("swaps=0"));
    }
}
