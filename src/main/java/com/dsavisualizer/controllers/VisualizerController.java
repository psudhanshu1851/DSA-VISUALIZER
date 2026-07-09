package com.dsavisualizer.controllers;

import com.dsavisualizer.algorithms.SearchAlgorithm;
import com.dsavisualizer.algorithms.SortAlgorithm;
import com.dsavisualizer.animations.AnimationEngine;
import com.dsavisualizer.factories.AlgorithmFactory;
import com.dsavisualizer.models.AnimationStep;
import com.dsavisualizer.models.ArrayModel;
import com.dsavisualizer.ui.SidebarPanel;
import com.dsavisualizer.ui.StatusBarPanel;
import com.dsavisualizer.ui.VisualizationPanel;
import com.dsavisualizer.utils.ArrayGenerator;
import com.dsavisualizer.utils.ArrayMode;
import com.dsavisualizer.utils.VisualizerMode;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The "Controller" in the MVC architecture. Owns no Swing painting logic
 * itself; instead it reacts to UI events from SidebarPanel, asks the
 * Factory for the right Strategy (algorithm), runs it off the EDT, and
 * feeds the resulting AnimationSteps into the AnimationEngine which in
 * turn drives the VisualizationPanel and StatusBarPanel.
 */
public class VisualizerController {

    private final SidebarPanel sidebar;
    private final VisualizationPanel visualizationPanel;
    private final StatusBarPanel statusBar;
    private final ArrayModel model;
    private final AnimationEngine engine = new AnimationEngine();

    private long runStartTime;
    private int frameCounter = 0;
    private long lastFpsSampleTime = System.currentTimeMillis();

    public VisualizerController(SidebarPanel sidebar, VisualizationPanel visualizationPanel,
                                 StatusBarPanel statusBar, ArrayModel model) {
        this.sidebar = sidebar;
        this.visualizationPanel = visualizationPanel;
        this.statusBar = statusBar;
        this.model = model;

        wireEvents();
        engine.setOnStep(this::onStep);
        engine.setOnFinished(this::onFinished);
        engine.setOnFrame(this::onFrame);
        engine.setSpeed(sidebar.getSpeedSlider().getValue());

        refreshComplexityLabel();
        generateArray();
    }

    private void wireEvents() {
        sidebar.getModeCombo().addActionListener(e -> onModeChanged());
        sidebar.getAlgorithmCombo().addActionListener(e -> refreshComplexityLabel());
        sidebar.getGenerateButton().addActionListener(e -> generateArray());
        sidebar.getShuffleButton().addActionListener(e -> shuffleArray());
        sidebar.getStartButton().addActionListener(e -> start());
        sidebar.getPauseButton().addActionListener(e -> pause());
        sidebar.getResumeButton().addActionListener(e -> resume());
        sidebar.getResetButton().addActionListener(e -> reset());
        sidebar.getExitButton().addActionListener(e -> System.exit(0));
        sidebar.getSpeedSlider().addChangeListener(e -> engine.setSpeed(sidebar.getSpeedSlider().getValue()));

        onModeChanged();
    }

    private void onModeChanged() {
        VisualizerMode mode = (VisualizerMode) sidebar.getModeCombo().getSelectedItem();
        boolean searching = mode == VisualizerMode.SEARCHING;
        sidebar.getAlgorithmCombo().removeAllItems();
        String[] names = searching ? AlgorithmFactory.getSearchAlgorithmNames() : AlgorithmFactory.getSortAlgorithmNames();
        for (String name : names) {
            sidebar.getAlgorithmCombo().addItem(name);
        }
        sidebar.setSearchModeVisible(searching);
        visualizationPanel.setSearchMode(searching);
        refreshComplexityLabel();
    }

    private void refreshComplexityLabel() {
        String selected = (String) sidebar.getAlgorithmCombo().getSelectedItem();
        if (selected == null) {
            return;
        }
        VisualizerMode mode = (VisualizerMode) sidebar.getModeCombo().getSelectedItem();
        if (mode == VisualizerMode.SEARCHING) {
            SearchAlgorithm alg = AlgorithmFactory.createSearchAlgorithm(selected);
            sidebar.setComplexityText(alg.getTimeComplexity(), alg.getSpaceComplexity());
        } else {
            SortAlgorithm alg = AlgorithmFactory.createSortAlgorithm(selected);
            sidebar.setComplexityText(alg.getTimeComplexity(), alg.getSpaceComplexity());
        }
    }

    private void generateArray() {
        engine.stop();
        int size = sidebar.getSizeSlider().getValue();
        ArrayMode arrayMode = (ArrayMode) sidebar.getArrayModeCombo().getSelectedItem();
        int[] data;
        switch (arrayMode) {
            case REVERSE -> data = ArrayGenerator.reverse(size, 5, 500);
            case NEARLY_SORTED -> data = ArrayGenerator.nearlySorted(size, 5, 500);
            case DUPLICATES -> data = ArrayGenerator.withDuplicates(size, Math.max(2, size / 5));
            case NEGATIVE -> data = ArrayGenerator.withNegatives(size, 250, 250);
            case CUSTOM -> data = parseCustomArray();
            default -> data = ArrayGenerator.random(size, 5, 500);
        }
        model.setData(data);
        model.resetStats();
        visualizationPanel.setStaticArray(data);
        statusBar.setStatus("Array generated (" + data.length + " elements)");
        statusBar.updateStats(0, 0, 0);
    }

    private int[] parseCustomArray() {
        try {
            String text = sidebar.getCustomArrayField().getText();
            String[] parts = text.split(",");
            int[] result = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                result[i] = Integer.parseInt(parts[i].trim());
            }
            return result;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(sidebar, "Invalid custom array. Using random values instead.",
                    "Parse Error", JOptionPane.WARNING_MESSAGE);
            return ArrayGenerator.random(sidebar.getSizeSlider().getValue(), 5, 500);
        }
    }

    private void shuffleArray() {
        engine.stop();
        int[] shuffled = ArrayGenerator.shuffle(model.getData());
        model.setData(shuffled);
        model.resetStats();
        visualizationPanel.setStaticArray(shuffled);
        statusBar.setStatus("Array shuffled");
    }

    private void start() {
        VisualizerMode mode = (VisualizerMode) sidebar.getModeCombo().getSelectedItem();
        String algName = (String) sidebar.getAlgorithmCombo().getSelectedItem();
        if (algName == null) {
            return;
        }
        runStartTime = System.currentTimeMillis();

        SwingWorker<List<AnimationStep>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<AnimationStep> doInBackground() {
                if (mode == VisualizerMode.SEARCHING) {
                    return buildSearchSteps(algName);
                } else {
                    return buildSortSteps(algName);
                }
            }

            @Override
            protected void done() {
                try {
                    List<AnimationStep> steps = get();
                    engine.load(steps);
                    engine.start();
                    statusBar.setStatus("Running " + algName + "...");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(sidebar, "Error running algorithm: " + ex.getMessage(),
                            "Execution Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private List<AnimationStep> buildSortSteps(String algName) {
        SortAlgorithm algorithm = AlgorithmFactory.createSortAlgorithm(algName);
        List<AnimationStep> steps = new ArrayList<>(algorithm.generateSteps(model.getData()));
        int[] finalArray = steps.isEmpty() ? model.getData() : steps.get(steps.size() - 1).getArray();
        steps.addAll(AnimationEngine.buildSortedRevealSteps(finalArray));
        return steps;
    }

    private List<AnimationStep> buildSearchSteps(String algName) {
        SearchAlgorithm algorithm = AlgorithmFactory.createSearchAlgorithm(algName);
        int[] data = model.getData();
        if (algorithm.requiresSortedArray()) {
            data = data.clone();
            Arrays.sort(data);
            model.setData(data);
            visualizationPanel.setStaticArray(data);
        }
        int target;
        try {
            target = Integer.parseInt(sidebar.getTargetField().getText().trim());
        } catch (NumberFormatException ex) {
            target = data.length > 0 ? data[0] : 0;
        }
        return algorithm.generateSteps(data, target);
    }

    private void onStep(AnimationStep step) {
        visualizationPanel.render(step);
        long elapsed = System.currentTimeMillis() - runStartTime;
        model.updateStats(step.getComparisons(), step.getSwaps(), elapsed);
        statusBar.updateStats(step.getComparisons(), step.getSwaps(), elapsed);
    }

    private void onFrame() {
        frameCounter++;
        long now = System.currentTimeMillis();
        if (now - lastFpsSampleTime >= 1000) {
            statusBar.updateFps(frameCounter);
            statusBar.updateMemory();
            frameCounter = 0;
            lastFpsSampleTime = now;
        }
    }

    private void onFinished() {
        SwingUtilities.invokeLater(() -> statusBar.setStatus("Finished"));
    }

    private void pause() {
        engine.pause();
        statusBar.setStatus("Paused");
    }

    private void resume() {
        engine.resume();
        statusBar.setStatus("Resumed");
    }

    private void reset() {
        engine.stop();
        visualizationPanel.setStaticArray(model.getData());
        model.resetStats();
        statusBar.updateStats(0, 0, 0);
        statusBar.setStatus("Reset");
    }
}
