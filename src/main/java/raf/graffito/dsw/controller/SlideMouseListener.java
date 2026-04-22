package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.state.StateManager;
import raf.graffito.dsw.gui.swing.view.project.SlideView;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

public class SlideMouseListener implements
        MouseListener, MouseMotionListener, MouseWheelListener {

    private final SlideView slideView;
    private final StateManager stateManager;

    public SlideMouseListener(SlideView slideView, StateManager stateManager) {
        this.slideView = slideView;
        this.stateManager = stateManager;
    }

    private State currentState() {
        if (stateManager == null) {
            return null;
        }
        return stateManager.getCurrentState();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        State s = currentState();
        if (s != null) {
            s.mousePressed(e, slideView);
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        State s = currentState();
        if (s != null) {
            s.mouseDragged(e, slideView);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        State s = currentState();
        if (s != null) {
            s.mouseReleased(e, slideView);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        State s = currentState();
        if (s != null) {
            s.mouseClicked(e, slideView);
        }
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        State s = currentState();
        if (s != null) {
            s.mouseWheelMoved(e, slideView);
        }
    }

    @Override public void mouseEntered(MouseEvent e) { }
    @Override public void mouseExited(MouseEvent e) { }
    @Override public void mouseMoved(MouseEvent e) { }
}
