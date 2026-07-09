package com.dsavisualizer.themes;

import java.awt.Color;
import java.awt.Font;

public class LightTheme implements Theme {

    @Override
    public Color background() {
        return new Color(0xF4, 0xF6, 0xFA);
    }

    @Override
    public Color surface() {
        return new Color(0xFF, 0xFF, 0xFF);
    }

    @Override
    public Color surfaceElevated() {
        return new Color(0xEC, 0xEF, 0xF5);
    }

    @Override
    public Color textPrimary() {
        return new Color(0x1B, 0x1E, 0x27);
    }

    @Override
    public Color textSecondary() {
        return new Color(0x5B, 0x60, 0x70);
    }

    @Override
    public Color accent() {
        return new Color(0x33, 0x66, 0xF5);
    }

    @Override
    public Color accentHover() {
        return new Color(0x54, 0x83, 0xFF);
    }

    @Override
    public Color border() {
        return new Color(0xD9, 0xDE, 0xE8);
    }

    @Override
    public Color barDefault() {
        return new Color(0x33, 0x66, 0xF5);
    }

    @Override
    public Color barComparing() {
        return new Color(0xF5, 0xA6, 0x23);
    }

    @Override
    public Color barSwapping() {
        return new Color(0xE0, 0x3B, 0x3B);
    }

    @Override
    public Color barSorted() {
        return new Color(0x2A, 0xB0, 0x64);
    }

    @Override
    public Color barCurrent() {
        return new Color(0xF5, 0xA6, 0x23);
    }

    @Override
    public Color barFound() {
        return new Color(0x2A, 0xB0, 0x64);
    }

    @Override
    public Color barNotFound() {
        return new Color(0xE0, 0x3B, 0x3B);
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
        return "Light";
    }
}
