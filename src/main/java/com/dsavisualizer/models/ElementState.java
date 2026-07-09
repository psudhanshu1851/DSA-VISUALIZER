package com.dsavisualizer.models;

/**
 * Represents the visual/logical state of a single array element
 * at a given moment in an algorithm's execution. Used by the
 * VisualizationPanel to decide which color to paint a bar.
 */
public enum ElementState {
    DEFAULT,
    COMPARING,
    SWAPPING,
    SORTED,
    CURRENT,
    FOUND,
    NOT_FOUND
}
