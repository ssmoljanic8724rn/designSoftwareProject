package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.gui.swing.view.project.SlideView;

import javax.swing.*;
import java.awt.*;

public class WindowModeManager {

    private WindowMode currentMode = WindowMode.NORMAL;

    private final JFrame frame;
    private SlideView activeSlideView;

    private final Rectangle normalBounds;

    private final Rectangle smallBounds;

    private static final double ZOOM_NORMAL = 1.0;
    private static final double ZOOM_FULLSCREEN = 1.3;
    private static final double ZOOM_SMALL = 0.5;

    public WindowModeManager(JFrame frame) {
        this.frame = frame;

        Rectangle start = frame.getBounds();
        this.normalBounds = new Rectangle(start);

        this.smallBounds = new Rectangle(
                normalBounds.x,
                normalBounds.y,
                Math.max(600, normalBounds.width / 2),
                Math.max(400, normalBounds.height / 2)
        );

        frame.addWindowStateListener(e -> {
            boolean isMax = (e.getNewState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH;
            if (isMax) {
                currentMode = WindowMode.FULLSCREEN;
                if (activeSlideView != null) activeSlideView.setZoom(ZOOM_FULLSCREEN);
            } else {
                currentMode = WindowMode.NORMAL;
                if (activeSlideView != null) activeSlideView.setZoom(ZOOM_NORMAL);
            }
            frame.getContentPane().revalidate();
            frame.repaint();
        });
    }

    public void setActiveSlideView(SlideView slideView) {
        this.activeSlideView = slideView;
        applyMode(currentMode);
    }

    public WindowMode getCurrentMode() {
        return currentMode;
    }

    public void setMode(WindowMode mode) {
        if (mode == null) return;
        if (mode == currentMode) return;

        currentMode = mode;
        applyMode(mode);
    }

    private void applyMode(WindowMode mode) {
        switch (mode) {
            case FULLSCREEN -> enterFullscreen();
            case NORMAL -> enterNormal();
            case SMALL -> enterSmall();
        }
    }

    private void enterFullscreen() {
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        if (activeSlideView != null) activeSlideView.setZoom(ZOOM_FULLSCREEN);

        frame.getContentPane().revalidate();
        frame.repaint();
    }

    private void enterNormal() {
        exitNativeFullscreenIfNeeded();

        frame.setExtendedState(JFrame.NORMAL);

        // macOS umije da prepiše bounds odmah nakon izlaska iz fullscreen space-a,
        // zato invokeLater
        SwingUtilities.invokeLater(() -> {
            frame.setBounds(normalBounds);
            if (activeSlideView != null) activeSlideView.setZoom(ZOOM_NORMAL);
            frame.getContentPane().revalidate();
            frame.repaint();
        });
    }

    private void enterSmall() {
        exitNativeFullscreenIfNeeded();

        frame.setExtendedState(JFrame.NORMAL);

        SwingUtilities.invokeLater(() -> {
            frame.setBounds(smallBounds);
            if (activeSlideView != null) activeSlideView.setZoom(ZOOM_SMALL);
            frame.getContentPane().revalidate();
            frame.repaint();
        });
    }

    private void exitNativeFullscreenIfNeeded() {
        try {
            GraphicsDevice gd = frame.getGraphicsConfiguration().getDevice();
            if (gd.getFullScreenWindow() == frame) {
                gd.setFullScreenWindow(null);
            }

            // macOS: dispose + show ponovo (da izađe iz fullscreen Space-a)
            if (frame.isDisplayable()) {
                boolean wasVisible = frame.isVisible();
                frame.dispose();
                if (wasVisible) frame.setVisible(true);
            }
        } catch (Exception ignored) {}
    }
}
