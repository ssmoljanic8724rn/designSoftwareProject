package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.view.WindowMode;

import java.awt.event.ActionEvent;

public class FullscreenModeAction extends AbstractGraffAction {

    public FullscreenModeAction() {
        putValue(NAME, "Fullscreen");
        putValue(SHORT_DESCRIPTION, "Fullscreen mode");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getWindowModeManager()
                .setMode(WindowMode.FULLSCREEN);
    }
}

