package com.dsavisualizer.ui;

import com.dsavisualizer.controllers.VisualizerController;
import com.dsavisualizer.models.ArrayModel;
import com.dsavisualizer.themes.DarkTheme;
import com.dsavisualizer.themes.LightTheme;
import com.dsavisualizer.themes.Theme;
import com.dsavisualizer.utils.ArrayGenerator;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * The main application window. Assembles the menu bar, top toolbar,
 * left sidebar (controls), central visualization canvas, and bottom
 * status bar into a single modern dashboard layout.
 */
public class MainFrame extends JFrame {

    private Theme theme = new DarkTheme();

    private final VisualizationPanel visualizationPanel;
    private final SidebarPanel sidebarPanel;
    private final StatusBarPanel statusBarPanel;
    private final JPanel toolbarPanel;
    private final JLabel titleLabel;
    private final ArrayModel model;
    private final VisualizerController controller;

    private boolean fullscreen = false;

    public MainFrame() {
        super("DSA Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 650));
        setSize(1280, 800);
        setLocationRelativeTo(null);

        model = new ArrayModel(ArrayGenerator.random(40, 5, 500));
        visualizationPanel = new VisualizationPanel(theme);
        sidebarPanel = new SidebarPanel(theme);
        statusBarPanel = new StatusBarPanel(theme);
        toolbarPanel = new JPanel(new BorderLayout());
        titleLabel = new JLabel("  DSA Visualizer");

        buildToolbar();
        buildMenuBar();

        setLayout(new BorderLayout());
        add(toolbarPanel, BorderLayout.NORTH);
        add(sidebarPanel, BorderLayout.WEST);

        JPanel centerWrap = new JPanel(new BorderLayout());
        centerWrap.setBorder(new EmptyBorder(12, 12, 12, 12));
        centerWrap.add(visualizationPanel, BorderLayout.CENTER);
        add(centerWrap, BorderLayout.CENTER);

        add(statusBarPanel, BorderLayout.SOUTH);

        controller = new VisualizerController(sidebarPanel, visualizationPanel, statusBarPanel, model);

        applyTheme(theme);
    }

    private void buildToolbar() {
        toolbarPanel.setPreferredSize(new Dimension(0, 48));
        titleLabel.setFont(theme.uiFont().deriveFont(java.awt.Font.BOLD, 16f));
        toolbarPanel.add(titleLabel, BorderLayout.WEST);
    }

    private void buildMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        newItem.addActionListener(e -> sidebarPanel.getGenerateButton().doClick());
        JMenuItem openItem = new JMenuItem("Open");
        openItem.addActionListener(e -> openCustomArrayDialog());
        JMenuItem saveScreenshotItem = new JMenuItem("Save Screenshot");
        saveScreenshotItem.addActionListener(e -> saveScreenshot());
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveScreenshotItem);
        fileMenu.add(new JSeparator());
        fileMenu.add(exitItem);

        JMenu algorithmsMenu = new JMenu("Algorithms");
        JMenu sortingSubMenu = new JMenu("Sorting");
        for (String name : com.dsavisualizer.factories.AlgorithmFactory.getSortAlgorithmNames()) {
            JMenuItem item = new JMenuItem(name);
            item.addActionListener(e -> selectAlgorithm(false, name));
            sortingSubMenu.add(item);
        }
        JMenu searchingSubMenu = new JMenu("Searching");
        for (String name : com.dsavisualizer.factories.AlgorithmFactory.getSearchAlgorithmNames()) {
            JMenuItem item = new JMenuItem(name);
            item.addActionListener(e -> selectAlgorithm(true, name));
            searchingSubMenu.add(item);
        }
        algorithmsMenu.add(sortingSubMenu);
        algorithmsMenu.add(searchingSubMenu);

        JMenu viewMenu = new JMenu("View");
        JCheckBoxMenuItem darkModeItem = new JCheckBoxMenuItem("Dark Mode", true);
        JCheckBoxMenuItem lightModeItem = new JCheckBoxMenuItem("Light Mode", false);
        darkModeItem.addActionListener(e -> {
            lightModeItem.setSelected(false);
            darkModeItem.setSelected(true);
            applyTheme(new DarkTheme());
        });
        lightModeItem.addActionListener(e -> {
            darkModeItem.setSelected(false);
            lightModeItem.setSelected(true);
            applyTheme(new LightTheme());
        });
        JMenuItem fullscreenItem = new JMenuItem("Toggle Fullscreen");
        fullscreenItem.addActionListener(e -> toggleFullscreen());
        viewMenu.add(darkModeItem);
        viewMenu.add(lightModeItem);
        viewMenu.add(new JSeparator());
        viewMenu.add(fullscreenItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(algorithmsMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void selectAlgorithm(boolean searching, String name) {
        sidebarPanel.getModeCombo().setSelectedItem(
                searching ? com.dsavisualizer.utils.VisualizerMode.SEARCHING
                        : com.dsavisualizer.utils.VisualizerMode.SORTING);
        sidebarPanel.getAlgorithmCombo().setSelectedItem(name);
    }

    private void openCustomArrayDialog() {
        String input = JOptionPane.showInputDialog(this,
                "Enter comma separated integers:", sidebarPanel.getCustomArrayField().getText());
        if (input != null && !input.isBlank()) {
            sidebarPanel.getCustomArrayField().setText(input);
            sidebarPanel.getArrayModeCombo().setSelectedItem(com.dsavisualizer.utils.ArrayMode.CUSTOM);
            sidebarPanel.getGenerateButton().doClick();
        }
    }

    private void saveScreenshot() {
        BufferedImage image = new BufferedImage(visualizationPanel.getWidth(), visualizationPanel.getHeight(),
                BufferedImage.TYPE_INT_ARGB);
        visualizationPanel.paint(image.getGraphics());

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("dsa-visualizer-screenshot.png"));
        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                ImageIO.write(image, "png", file);
                JOptionPane.showMessageDialog(this, "Screenshot saved to " + file.getAbsolutePath());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Failed to save screenshot: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void toggleFullscreen() {
        GraphicsDevice device = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        dispose();
        if (!fullscreen) {
            setUndecorated(true);
            device.setFullScreenWindow(this);
            fullscreen = true;
        } else {
            device.setFullScreenWindow(null);
            setUndecorated(false);
            fullscreen = false;
        }
        setVisible(true);
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
                "DSA Visualizer 1.0.0\n\nA modern Java Swing desktop application for visualizing\n"
                        + "sorting and searching algorithms in real time.\n\nBuilt with Java 25, Swing and Java2D.",
                "About DSA Visualizer", JOptionPane.INFORMATION_MESSAGE);
    }

    private void applyTheme(Theme newTheme) {
        this.theme = newTheme;
        getContentPane().setBackground(theme.background());
        toolbarPanel.setBackground(theme.surface());
        toolbarPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, theme.border()));
        titleLabel.setForeground(theme.textPrimary());
        titleLabel.setFont(theme.uiFont().deriveFont(java.awt.Font.BOLD, 16f));

        visualizationPanel.setTheme(theme);
        sidebarPanel.applyTheme(theme);
        statusBarPanel.applyTheme(theme);

        SwingUtilities.updateComponentTreeUI(this);
        repaint();
    }
}
