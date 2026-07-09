package com.dsavisualizer.models;

/**
 * Observer interface (Observer design pattern). Implementations are
 * notified whenever the underlying ArrayModel's data or statistics change.
 */
public interface ArrayModelListener {
    void onArrayChanged(int[] newArray);

    void onStatsChanged(int comparisons, int swaps, long elapsedMillis);
}
