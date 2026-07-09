package com.dsavisualizer.themes;

import java.awt.Color;
import java.awt.Font;

public class DarkTheme implements Theme {

    @Override
    public Color background() {
        return new Color(0x12, 0x14, 0x1B);
    }

    @Override
    public Color surface() {
        return new Color(0x1A, 0x1D, 0x27);
    }

    @Override
    public Color surfaceElevated() {
        return new Color(0x22, 0x26, 0x33);
    }

    @Override
    public Color textPrimary() {
        return new Color(0xE8, 0xEA, 0xF0);
    }

    @Override
    public Color textSecondary() {
        return new Color(0x9A, 0xA0, 0xB2);
    }

    @Override
    public Color accent() {
        return new Color(0x5B, 0x8C, 0xFF);
    }

    @Override
    public Color accentHover() {
        return new Color(0x7B, 0xA5, 0xFF);
    }

    @Override
    public Color border() {
        return new Color(0x2C, 0x30, 0x3E);
    }

    @Override
    public Color barDefault() {
        return new Color(0x5B, 0x8C, 0xFF);
    }

    @Override
    public Color barComparing() {
        return new Color(0xFF, 0xD1, 0x4D);
    }

    @Override
    public Color barSwapping() {
        return new Color(0xFF, 0x5C, 0x5C);
    }

    @Override
    public Color barSorted() {
        return new Color(0x4C, 0xD9, 0x7B);
    }

    @Override
    public Color barCurrent() {
        return new Color(0xFF, 0xD1, 0x4D);
    }

    @Override
    public Color barFound() {
        return new Color(0x4C, 0xD9, 0x7B);
    }

    @Override
    public Color barNotFound() {
        return new Color(0xFF, 0x5C, 0x5C);
    }

    @Override
    public Font uiFont() {
        return new Font("Segoe UI", Font.PLAIN, 13);
    }

    @Override
    public Font monoFont() {
        return new Font("Consolas", Font.PLAIN, 13);
    }

    @Override
    public String getName() {
        return "Dark";
    }
}
