package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import java.awt.event.ActionEvent;

public class ZoomStateAction extends AbstractGraffAction {

    public ZoomStateAction() {
        putValue(NAME, "Zoom");
        putValue(SMALL_ICON, loadIcon("/images/icons8-zoom-50.png"));
        putValue(SHORT_DESCRIPTION, "Zoom");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setZoomState();
    }
}
