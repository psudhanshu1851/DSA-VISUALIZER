package com.dsavisualizer.ui;

import com.dsavisualizer.themes.Theme;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

/**
 * Bottom status bar showing live statistics: comparisons, swaps, elapsed
 * time, memory usage and an FPS counter, plus a general status message.
 */
public class StatusBarPanel extends JPanel {

    private final JLabel statusLabel = new JLabel("Ready");
    private final JLabel comparisonsLabel = new JLabel("Comparisons: 0");
    private final JLabel swapsLabel = new JLabel("Swaps: 0");
    private final JLabel timeLabel = new JLabel("Time: 0 ms");
    private final JLabel memoryLabel = new JLabel("Memory: 0 MB");
    private final JLabel fpsLabel = new JLabel("FPS: 0");

    private Theme theme;

    public StatusBarPanel(Theme theme) {
        this.theme = theme;
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(6, 12, 6, 12));

        add(statusLabel, BorderLayout.WEST);

        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 0));
        statsPanel.setOpaque(false);
        statsPanel.add(comparisonsLabel);
        statsPanel.add(swapsLabel);
        statsPanel.add(timeLabel);
        statsPanel.add(memoryLabel);
        statsPanel.add(fpsLabel);
        add(statsPanel, BorderLayout.EAST);

        applyTheme(theme);
    }

    public void applyTheme(Theme theme) {
        this.theme = theme;
        setBackground(theme.surface());
        for (JLabel label : new JLabel[]{statusLabel, comparisonsLabel, swapsLabel, timeLabel, memoryLabel, fpsLabel}) {
            label.setForeground(theme.textSecondary());
            label.setFont(theme.monoFont().deriveFont(12f));
            label.setHorizontalAlignment(SwingConstants.LEFT);
        }
    }

    public void setStatus(String text) {
        statusLabel.setText(text);
    }

    public void updateStats(int comparisons, int swaps, long elapsedMillis) {
        comparisonsLabel.setText("Comparisons: " + comparisons);
        swapsLabel.setText("Swaps: " + swaps);
        timeLabel.setText("Time: " + elapsedMillis + " ms");
    }

    public void updateMemory() {
        Runtime runtime = Runtime.getRuntime();
        long used = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);
        memoryLabel.setText("Memory: " + used + " MB");
    }

    public void updateFps(int fps) {
        fpsLabel.setText("FPS: " + fps);
    }
}
