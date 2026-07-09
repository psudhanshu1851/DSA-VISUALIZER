package com.dsavisualizer.factories;

import com.dsavisualizer.algorithms.SearchAlgorithm;
import com.dsavisualizer.algorithms.SortAlgorithm;
import com.dsavisualizer.searching.BinarySearch;
import com.dsavisualizer.searching.InterpolationSearch;
import com.dsavisualizer.searching.JumpSearch;
import com.dsavisualizer.searching.LinearSearch;
import com.dsavisualizer.sorting.BubbleSort;
import com.dsavisualizer.sorting.CountingSort;
import com.dsavisualizer.sorting.HeapSort;
import com.dsavisualizer.sorting.InsertionSort;
import com.dsavisualizer.sorting.MergeSort;
import com.dsavisualizer.sorting.QuickSort;
import com.dsavisualizer.sorting.RadixSort;
import com.dsavisualizer.sorting.SelectionSort;
import com.dsavisualizer.sorting.ShellSort;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Factory design pattern: centralizes creation of algorithm strategy
 * instances by name, so the UI layer never needs to know about concrete
 * classes - only the SortAlgorithm/SearchAlgorithm interfaces.
 */
public final class AlgorithmFactory {

    private static final Map<String, Supplier<SortAlgorithm>> SORTERS = new LinkedHashMap<>();
    private static final Map<String, Supplier<SearchAlgorithm>> SEARCHERS = new LinkedHashMap<>();

    static {
        SORTERS.put("Bubble Sort", BubbleSort::new);
        SORTERS.put("Selection Sort", SelectionSort::new);
        SORTERS.put("Insertion Sort", InsertionSort::new);
        SORTERS.put("Merge Sort", MergeSort::new);
        SORTERS.put("Quick Sort", QuickSort::new);
        SORTERS.put("Heap Sort", HeapSort::new);
        SORTERS.put("Shell Sort", ShellSort::new);
        SORTERS.put("Radix Sort", RadixSort::new);
        SORTERS.put("Counting Sort", CountingSort::new);

        SEARCHERS.put("Linear Search", LinearSearch::new);
        SEARCHERS.put("Binary Search", BinarySearch::new);
        SEARCHERS.put("Jump Search", JumpSearch::new);
        SEARCHERS.put("Interpolation Search", InterpolationSearch::new);
    }

    private AlgorithmFactory() {
    }

    public static SortAlgorithm createSortAlgorithm(String name) {
        Supplier<SortAlgorithm> supplier = SORTERS.get(name);
        if (supplier == null) {
            throw new IllegalArgumentException("Unknown sorting algorithm: " + name);
        }
        return supplier.get();
    }

    public static SearchAlgorithm createSearchAlgorithm(String name) {
        Supplier<SearchAlgorithm> supplier = SEARCHERS.get(name);
        if (supplier == null) {
            throw new IllegalArgumentException("Unknown searching algorithm: " + name);
        }
        return supplier.get();
    }

    public static String[] getSortAlgorithmNames() {
        return SORTERS.keySet().toArray(new String[0]);
    }

    public static String[] getSearchAlgorithmNames() {
        return SEARCHERS.keySet().toArray(new String[0]);
    }
}
