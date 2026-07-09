package com.dsavisualizer.models;

/**
 * The kind of operation an AnimationStep captures. The
 * VisualizationPanel maps each ActionType to an ElementState/color.
 */
public enum ActionType {
    COMPARE,
    SWAP,
    OVERWRITE,
    PIVOT,
    MERGE_WRITE,
    CURRENT_SEARCH,
    FOUND_SEARCH,
    NOT_FOUND_SEARCH,
    REVEAL_SORTED,
    IDLE
}
