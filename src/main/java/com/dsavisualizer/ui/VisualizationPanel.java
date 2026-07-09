package com.dsavisualizer.ui;

import com.dsavisualizer.models.ActionType;
import com.dsavisualizer.models.AnimationStep;
import com.dsavisualizer.themes.Theme;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.HashSet;
import java.util.Set;

/**
 * Renders the array as animated bars using Java2D. Repainted every frame
 * of the AnimationEngine's timer with the latest AnimationStep. Designed
 * to never flicker: all drawing happens in paintComponent against a
 * double-buffered Swing panel (Swing does this by default).
 */
public class VisualizationPanel extends JPanel {

    private Theme theme;
    private int[] currentArray = new int[0];
    private Set<Integer> highlighted = new HashSet<>();
    private ActionType currentAction = ActionType.IDLE;
    private int sortedCount = 0;
    private boolean searchMode = false;

    public VisualizationPanel(Theme theme) {
        this.theme = theme;
        setDoubleBuffered(true);
        setOpaque(true);
    }

    public void setTheme(Theme theme) {
        this.theme = theme;
        repaint();
    }

    public void setSearchMode(boolean searchMode) {
        this.searchMode = searchMode;
    }

    public void setStaticArray(int[] array) {
        this.currentArray = array.clone();
        this.highlighted = new HashSet<>();
        this.currentAction = ActionType.IDLE;
        this.sortedCount = 0;
        repaint();
    }

    public void render(AnimationStep step) {
        this.currentArray = step.getArray();
        this.highlighted = new HashSet<>();
        for (int index : step.getHighlighted()) {
            this.highlighted.add(index);
        }
        this.currentAction = step.getAction();
        this.sortedCount = step.getSortedCount();
        repaint();
    }

    public void markAllSorted() {
        this.highlighted.clear();
        this.currentAction = ActionType.REVEAL_SORTED;
        this.sortedCount = currentArray.length;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(theme.background());
        g2.fillRect(0, 0, getWidth(), getHeight());

        if (currentArray.length == 0) {
            drawEmptyState(g2);
            g2.dispose();
            return;
        }

        int n = currentArray.length;
        int width = getWidth();
        int height = getHeight();
        int padding = 24;
        int usableWidth = width - padding * 2;
        int usableHeight = height - padding * 2;

        int min = currentArray[0];
        int max = currentArray[0];
        for (int v : currentArray) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        int range = Math.max(1, max - min);

        double barWidth = (double) usableWidth / n;
        boolean allNotFound = currentAction == ActionType.NOT_FOUND_SEARCH;

        for (int i = 0; i < n; i++) {
            double normalized = (currentArray[i] - min) / (double) range;
            int barHeight = (int) (normalized * (usableHeight - 20)) + 10;
            int x = (int) (padding + i * barWidth);
            int y = padding + usableHeight - barHeight;
            int w = Math.max(1, (int) barWidth - 2);

            Color color = resolveColor(i, allNotFound);
            g2.setColor(color);
            g2.fillRoundRect(x, y, w, barHeight, 6, 6);

            if (barWidth > 18 && n <= 60) {
                g2.setColor(theme.textPrimary());
                Font small = theme.uiFont().deriveFont(10f);
                g2.setFont(small);
                FontMetrics fm = g2.getFontMetrics();
                String label = String.valueOf(currentArray[i]);
                int textX = x + (w - fm.stringWidth(label)) / 2;
                g2.drawString(label, textX, y - 4 < padding ? y + 12 : y - 4);
            }
        }

        g2.dispose();
    }

    private Color resolveColor(int index, boolean allNotFound) {
        if (currentAction == ActionType.REVEAL_SORTED) {
            return index < sortedCount ? theme.barSorted() : theme.barDefault();
        }
        if (allNotFound) {
            return theme.barNotFound();
        }
        if (highlighted.contains(index)) {
            return switch (currentAction) {
                case COMPARE, PIVOT -> theme.barComparing();
                case SWAP, OVERWRITE, MERGE_WRITE -> theme.barSwapping();
                case CURRENT_SEARCH -> theme.barCurrent();
                case FOUND_SEARCH -> theme.barFound();
                case NOT_FOUND_SEARCH -> theme.barNotFound();
                default -> theme.barDefault();
            };
        }
        return theme.barDefault();
    }

    private void drawEmptyState(Graphics2D g2) {
        g2.setColor(theme.textSecondary());
        g2.setFont(theme.uiFont().deriveFont(14f));
        String msg = "Generate an array to begin";
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(msg)) / 2;
        int y = getHeight() / 2;
        g2.drawString(msg, Math.max(0, x), y);
    }
}
