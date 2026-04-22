package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import java.awt.event.ActionEvent;

public class AddImageStateAction extends AbstractGraffAction {

    public AddImageStateAction() {
        putValue(NAME, "Add Image");
        putValue(SHORT_DESCRIPTION, "Add image");
        putValue(SMALL_ICON, loadIcon("/images/icons8-add-image-48.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setAddImageState();
    }
}
