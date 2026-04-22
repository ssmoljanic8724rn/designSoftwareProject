package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import java.awt.event.ActionEvent;

public class ResizeStateAction extends AbstractGraffAction {

    public ResizeStateAction() {
        putValue(NAME, "Resize");
        putValue(SHORT_DESCRIPTION, "Resize");
        putValue(SMALL_ICON, loadIcon("/images/icons8-resize-50.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setResizeState();
    }
}

