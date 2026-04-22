package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.project.SlideView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class UndoAction extends AbstractGraffAction {

    public UndoAction() {
        putValue(NAME, "Undo");
        putValue(SHORT_DESCRIPTION, "Undo");
        putValue(SMALL_ICON, loadIcon("/images/icons8-undo-50.png"));
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideView slideView = getCurrentSlideView();
        if (slideView == null) return;

        slideView.getCommandManager().undo();
    }


}
