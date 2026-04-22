package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import java.awt.event.ActionEvent;

public class SelectStateAction extends AbstractGraffAction {

    public SelectStateAction() {
        putValue(NAME, "Select");
        putValue(SHORT_DESCRIPTION, "Select");
        putValue(SMALL_ICON, loadIcon("/images/icons8-select-50.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setSelectState();
    }
}
