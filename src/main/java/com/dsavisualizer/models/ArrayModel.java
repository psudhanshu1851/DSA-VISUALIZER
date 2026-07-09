package com.dsavisualizer.models;

import java.util.ArrayList;
import java.util.List;

/**
 * The "Model" in the MVC architecture. Holds the array currently being
 * visualized along with running statistics. Acts as the Subject in the
 * Observer pattern - registered listeners are notified of changes so the
 * UI (StatusBarPanel, VisualizationPanel, etc.) can react without the
 * model needing any knowledge of Swing.
 */
public class ArrayModel {

    private int[] data;
    private int comparisons;
    private int swaps;
    private long elapsedMillis;

    private final List<ArrayModelListener> listeners = new ArrayList<>();

    public ArrayModel(int[] initial) {
        this.data = initial.clone();
    }

    public void addListener(ArrayModelListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ArrayModelListener listener) {
        listeners.remove(listener);
    }

    public int[] getData() {
        return data.clone();
    }

    public int size() {
        return data.length;
    }

    public void setData(int[] newData) {
        this.data = newData.clone();
        fireArrayChanged();
    }

    public void updateStats(int comparisons, int swaps, long elapsedMillis) {
        this.comparisons = comparisons;
        this.swaps = swaps;
        this.elapsedMillis = elapsedMillis;
        fireStatsChanged();
    }

    public void resetStats() {
        updateStats(0, 0, 0);
    }

    public int getComparisons() {
        return comparisons;
    }

    public int getSwaps() {
        return swaps;
    }

    public long getElapsedMillis() {
        return elapsedMillis;
    }

    private void fireArrayChanged() {
        for (ArrayModelListener l : listeners) {
            l.onArrayChanged(data.clone());
        }
    }

    private void fireStatsChanged() {
        for (ArrayModelListener l : listeners) {
            l.onStatsChanged(comparisons, swaps, elapsedMillis);
        }
    }
}
