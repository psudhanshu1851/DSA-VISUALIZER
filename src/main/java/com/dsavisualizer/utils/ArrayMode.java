package com.dsavisualizer.utils;

public enum ArrayMode {
    RANDOM("Random Array"),
    REVERSE("Reverse Array"),
    NEARLY_SORTED("Nearly Sorted Array"),
    DUPLICATES("Duplicate Values"),
    NEGATIVE("Negative Values"),
    CUSTOM("Custom Array");

    private final String label;

    ArrayMode(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
