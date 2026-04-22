package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.view.WindowMode;

import java.awt.event.ActionEvent;

public class NormalModeAction extends AbstractGraffAction {

    public NormalModeAction() {
        putValue(NAME, "Normal");
        putValue(SHORT_DESCRIPTION, "Normal mode");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getWindowModeManager()
                .setMode(WindowMode.NORMAL);
    }
}

