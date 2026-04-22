package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.view.WindowMode;

import java.awt.event.ActionEvent;

public class SmallModeAction extends AbstractGraffAction {

    public SmallModeAction() {
        putValue(NAME, "Small");
        putValue(SHORT_DESCRIPTION, "Small mode");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getWindowModeManager()
                .setMode(WindowMode.SMALL);
    }
}

