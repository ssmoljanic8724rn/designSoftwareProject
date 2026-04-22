package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import java.awt.event.ActionEvent;

public class AddLogoStateAction extends AbstractGraffAction {

    public AddLogoStateAction() {
        putValue(NAME, "Add Logo");
        putValue(SHORT_DESCRIPTION, "Add logo");
        putValue(SMALL_ICON, loadIcon("/images/icons8-add-new-50.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setAddLogoState();
    }
}
