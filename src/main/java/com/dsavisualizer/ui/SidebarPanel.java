package com.dsavisualizer.ui;

import com.dsavisualizer.components.RoundedButton;
import com.dsavisualizer.factories.AlgorithmFactory;
import com.dsavisualizer.themes.Theme;
import com.dsavisualizer.utils.ArrayMode;
import com.dsavisualizer.utils.VisualizerMode;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 * Left-hand sidebar hosting every control described in the spec:
 * algorithm dropdown, array-settings dropdown, size/speed sliders,
 * a target field for searching, and the transport buttons
 * (Generate, Shuffle, Start, Pause, Resume, Reset, Exit).
 */
public class SidebarPanel extends JPanel {

    private final JComboBox<VisualizerMode> modeCombo = new JComboBox<>(VisualizerMode.values());
    private final JComboBox<String> algorithmCombo = new JComboBox<>(AlgorithmFactory.getSortAlgorithmNames());
    private final JComboBox<ArrayMode> arrayModeCombo = new JComboBox<>(ArrayMode.values());
    private final JSlider sizeSlider = new JSlider(5, 200, 40);
    private final JSlider speedSlider = new JSlider(1, 200, 60);
    private final JTextField targetField = new JTextField("42");
    private final JTextField customArrayField = new JTextField("5,3,8,1,9,2");

    private final RoundedButton generateButton;
    private final RoundedButton shuffleButton;
    private final RoundedButton startButton;
    private final RoundedButton pauseButton;
    private final RoundedButton resumeButton;
    private final RoundedButton resetButton;
    private final RoundedButton exitButton;

    private final JLabel complexityLabel = new JLabel("<html></html>");
    private final JLabel targetLabelWidget = new JLabel("Target Value:");
    private final JLabel customLabelWidget = new JLabel("Custom Array (comma separated):");

    private Theme theme;

    public SidebarPanel(Theme theme) {
        this.theme = theme;
        setPreferredSize(new Dimension(300, 0));
        setLayout(new GridBagLayout());
        setBorder(new EmptyBorder(16, 16, 16, 16));

        generateButton = new RoundedButton("Generate New Array", theme.accent(), theme.accentHover());
        shuffleButton = new RoundedButton("Shuffle", theme.surfaceElevated(), theme.border());
        startButton = new RoundedButton("Start", new Color(0x2E, 0xC4, 0x71), new Color(0x45, 0xDA, 0x88));
        pauseButton = new RoundedButton("Pause", new Color(0xF5, 0xA6, 0x23), new Color(0xFF, 0xB8, 0x40));
        resumeButton = new RoundedButton("Resume", theme.accent(), theme.accentHover());
        resetButton = new RoundedButton("Reset", new Color(0xE0, 0x3B, 0x3B), new Color(0xF0, 0x55, 0x55));
        exitButton = new RoundedButton("Exit", new Color(0x3A, 0x3E, 0x4C), new Color(0x4A, 0x4E, 0x5C));

        buildLayout();
        applyTheme(theme);
    }

    private void buildLayout() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        int row = 0;

        gbc.gridy = row++;
        add(sectionLabel("Mode"), gbc);
        gbc.gridy = row++;
        add(modeCombo, gbc);

        gbc.gridy = row++;
        add(sectionLabel("Algorithm"), gbc);
        gbc.gridy = row++;
        add(algorithmCombo, gbc);

        gbc.gridy = row++;
        add(complexityLabel, gbc);

        gbc.gridy = row++;
        add(sectionLabel("Array Settings"), gbc);
        gbc.gridy = row++;
        add(arrayModeCombo, gbc);

        gbc.gridy = row++;
        add(customLabelWidget, gbc);
        gbc.gridy = row++;
        add(customArrayField, gbc);

        gbc.gridy = row++;
        add(targetLabelWidget, gbc);
        gbc.gridy = row++;
        add(targetField, gbc);

        gbc.gridy = row++;
        add(sectionLabel("Array Size"), gbc);
        gbc.gridy = row++;
        add(sizeSlider, gbc);

        gbc.gridy = row++;
        add(sectionLabel("Speed"), gbc);
        gbc.gridy = row++;
        add(speedSlider, gbc);

        gbc.gridy = row++;
        gbc.insets = new Insets(14, 0, 6, 0);
        add(generateButton, gbc);
        gbc.gridy = row++;
        gbc.insets = new Insets(6, 0, 6, 0);
        add(shuffleButton, gbc);

        gbc.gridy = row++;
        gbc.insets = new Insets(14, 0, 6, 0);
        add(startButton, gbc);
        gbc.gridy = row++;
        gbc.insets = new Insets(6, 0, 6, 0);
        add(pauseButton, gbc);
        gbc.gridy = row++;
        add(resumeButton, gbc);
        gbc.gridy = row++;
        add(resetButton, gbc);

        gbc.gridy = row++;
        gbc.insets = new Insets(20, 0, 6, 0);
        add(exitButton, gbc);

        gbc.gridy = row++;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        add(spacer, gbc);
    }

    private JLabel sectionLabel(String text) {
        JLabel label = new JLabel(text.toUpperCase());
        label.setFont(theme.uiFont().deriveFont(11f));
        return label;
    }

    public void applyTheme(Theme theme) {
        this.theme = theme;
        setBackground(theme.surface());
        for (var comp : getComponents()) {
            if (comp instanceof JLabel label) {
                label.setForeground(theme.textSecondary());
                label.setFont(theme.uiFont().deriveFont(11f));
            }
        }
        complexityLabel.setForeground(theme.textSecondary());

        generateButton.updateColors(theme.accent(), theme.accentHover());
        shuffleButton.updateColors(theme.surfaceElevated(), theme.border());
        resumeButton.updateColors(theme.accent(), theme.accentHover());

        modeCombo.setBackground(theme.surfaceElevated());
        algorithmCombo.setBackground(theme.surfaceElevated());
        arrayModeCombo.setBackground(theme.surfaceElevated());
        targetField.setBackground(theme.surfaceElevated());
        targetField.setForeground(theme.textPrimary());
        customArrayField.setBackground(theme.surfaceElevated());
        customArrayField.setForeground(theme.textPrimary());

        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, theme.border()));
        repaint();
    }

    public void setComplexityText(String timeComplexity, String spaceComplexity) {
        complexityLabel.setText("<html><body style='width:240px'>" +
                "<b>Time:</b> " + timeComplexity + "<br><b>Space:</b> " + spaceComplexity + "</body></html>");
    }

    public void setSearchModeVisible(boolean visible) {
        targetLabelWidget.setVisible(visible);
        targetField.setVisible(visible);
    }

    // --- Getters used by the controller to wire listeners and read values ---

    public JComboBox<VisualizerMode> getModeCombo() {
        return modeCombo;
    }

    public JComboBox<String> getAlgorithmCombo() {
        return algorithmCombo;
    }

    public JComboBox<ArrayMode> getArrayModeCombo() {
        return arrayModeCombo;
    }

    public JSlider getSizeSlider() {
        return sizeSlider;
    }

    public JSlider getSpeedSlider() {
        return speedSlider;
    }

    public JTextField getTargetField() {
        return targetField;
    }

    public JTextField getCustomArrayField() {
        return customArrayField;
    }

    public RoundedButton getGenerateButton() {
        return generateButton;
    }

    public RoundedButton getShuffleButton() {
        return shuffleButton;
    }

    public RoundedButton getStartButton() {
        return startButton;
    }

    public RoundedButton getPauseButton() {
        return pauseButton;
    }

    public RoundedButton getResumeButton() {
        return resumeButton;
    }

    public RoundedButton getResetButton() {
        return resetButton;
    }

    public RoundedButton getExitButton() {
        return exitButton;
    }
}
