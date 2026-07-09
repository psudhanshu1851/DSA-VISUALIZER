package com.dsavisualizer.themes;

import java.awt.Color;
import java.awt.Font;

/**
 * Theme abstraction - concrete DarkTheme/LightTheme implement this so the
 * whole UI can be re-skinned by swapping a single object (Strategy-like
 * usage applied to visual styling).
 */
public interface Theme {

    Color background();

    Color surface();

    Color surfaceElevated();

    Color textPrimary();

    Color textSecondary();

    Color accent();

    Color accentHover();

    Color border();

    Color barDefault();

    Color barComparing();

    Color barSwapping();

    Color barSorted();

    Color barCurrent();

    Color barFound();

    Color barNotFound();

    Font uiFont();

    Font monoFont();

    String getName();
}
