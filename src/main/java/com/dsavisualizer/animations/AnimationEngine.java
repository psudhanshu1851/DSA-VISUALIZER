package com.dsavisualizer.animations;

import com.dsavisualizer.models.ActionType;
import com.dsavisualizer.models.AnimationStep;

import javax.swing.Timer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Drives playback of a list of AnimationSteps using a Swing Timer running
 * at up to 60 frames per second. The number of algorithm-steps advanced
 * per tick is derived from the user's speed slider so that fast settings
 * skip ahead rather than reducing frame rate (which would look choppy).
 */
public class AnimationEngine {

    private static final int TARGET_FPS = 60;
    private static final int BASE_DELAY_MS = 1000 / TARGET_FPS;

    private Timer timer;
    private List<AnimationStep> steps = new ArrayList<>();
    private int currentIndex = 0;
    private int stepsPerTick = 1;

    private Consumer<AnimationStep> onStep;
    private Runnable onFinished;
    private Runnable onFrame;

    public void setOnStep(Consumer<AnimationStep> onStep) {
        this.onStep = onStep;
    }

    public void setOnFinished(Runnable onFinished) {
        this.onFinished = onFinished;
    }

    /** Called on every timer tick, even ones that don't advance a step (useful for FPS counters). */
    public void setOnFrame(Runnable onFrame) {
        this.onFrame = onFrame;
    }

    public void load(List<AnimationStep> steps) {
        stop();
        this.steps = steps;
        this.currentIndex = 0;
    }

    /**
     * Sets playback speed from a 1-200 slider value. Higher values play
     * back faster by advancing more algorithm-steps per rendered frame.
     */
    public void setSpeed(int speedSliderValue) {
        int clamped = Math.max(1, Math.min(200, speedSliderValue));
        this.stepsPerTick = Math.max(1, clamped / 10);
    }

    public void start() {
        if (steps.isEmpty()) {
            return;
        }
        if (timer != null && timer.isRunning()) {
            return;
        }
        timer = new Timer(BASE_DELAY_MS, e -> tick());
        timer.start();
    }

    public void pause() {
        if (timer != null) {
            timer.stop();
        }
    }

    public void resume() {
        start();
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
        currentIndex = 0;
    }

    public boolean isRunning() {
        return timer != null && timer.isRunning();
    }

    public boolean isFinished() {
        return currentIndex >= steps.size();
    }

    private void tick() {
        if (onFrame != null) {
            onFrame.run();
        }
        if (currentIndex >= steps.size()) {
            timer.stop();
            if (onFinished != null) {
                onFinished.run();
            }
            return;
        }
        AnimationStep step = null;
        for (int i = 0; i < stepsPerTick && currentIndex < steps.size(); i++) {
            step = steps.get(currentIndex);
            currentIndex++;
        }
        if (step != null && onStep != null) {
            onStep.accept(step);
        }
        if (currentIndex >= steps.size()) {
            timer.stop();
            if (onFinished != null) {
                onFinished.run();
            }
        }
    }

    /** Builds the "reveal sorted bars left-to-right" flourish appended after any sort finishes. */
    public static List<AnimationStep> buildSortedRevealSteps(int[] finalArray) {
        List<AnimationStep> reveal = new ArrayList<>();
        for (int i = 1; i <= finalArray.length; i++) {
            reveal.add(new AnimationStep(finalArray, new int[0], ActionType.REVEAL_SORTED, 0, 0, i));
        }
        return reveal;
    }
}
