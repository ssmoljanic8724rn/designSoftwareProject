package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import java.awt.event.ActionEvent;

public class AddTextStateAction extends AbstractGraffAction {

    public AddTextStateAction() {
        putValue(NAME, "Add Text");
        putValue(SHORT_DESCRIPTION, "Add text");
        putValue(SMALL_ICON, loadIcon("/images/icons8-add-text-50.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setAddTextState();
    }
}
