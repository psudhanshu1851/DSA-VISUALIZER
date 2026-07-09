package com.dsavisualizer.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayModelTest {

    @Test
    void constructorCopiesInitialDataAndExposesSize() {
        int[] initial = {4, 1, 7};
        ArrayModel model = new ArrayModel(initial);

        assertEquals(3, model.size());
        assertEquals(4, model.getData()[0]);
        assertEquals(1, model.getData()[1]);
        assertEquals(7, model.getData()[2]);

        initial[0] = 99;
        assertEquals(4, model.getData()[0]);
    }

    @Test
    void setDataAndStatsUpdateAreTracked() {
        ArrayModel model = new ArrayModel(new int[]{1, 2, 3});
        final int[] seenData = new int[1];
        final int[] stats = new int[3];

        model.addListener(new ArrayModelListener() {
            @Override
            public void onArrayChanged(int[] data) {
                seenData[0] = data[0];
            }

            @Override
            public void onStatsChanged(int comparisons, int swaps, long elapsedMillis) {
                stats[0] = comparisons;
                stats[1] = swaps;
                stats[2] = (int) elapsedMillis;
            }
        });

        model.setData(new int[]{9, 8, 7});
        model.updateStats(3, 2, 42);

        assertEquals(9, seenData[0]);
        assertEquals(3, model.getComparisons());
        assertEquals(2, model.getSwaps());
        assertEquals(42, model.getElapsedMillis());
        assertEquals(3, stats[0]);
        assertEquals(2, stats[1]);
        assertEquals(42, stats[2]);
    }

    @Test
    void resetStatsClearsCounters() {
        ArrayModel model = new ArrayModel(new int[]{1});
        model.updateStats(5, 4, 10);

        model.resetStats();

        assertEquals(0, model.getComparisons());
        assertEquals(0, model.getSwaps());
        assertEquals(0, model.getElapsedMillis());
    }

    @Test
    void removeListenerStopsNotifications() {
        ArrayModel model = new ArrayModel(new int[]{1});
        final boolean[] notified = {false};
        ArrayModelListener listener = new ArrayModelListener() {
            @Override
            public void onArrayChanged(int[] data) {
                notified[0] = true;
            }

            @Override
            public void onStatsChanged(int comparisons, int swaps, long elapsedMillis) {
                notified[0] = true;
            }
        };

        model.addListener(listener);
        model.removeListener(listener);
        model.setData(new int[]{2});

        assertTrue(!notified[0]);
    }
}
