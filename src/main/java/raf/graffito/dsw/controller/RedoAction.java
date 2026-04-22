package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.project.SlideView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class RedoAction extends AbstractGraffAction {

    public RedoAction() {
        putValue(NAME, "Redo");
        putValue(SHORT_DESCRIPTION, "Redo");
        putValue(SMALL_ICON, loadIcon("/images/icons8-redo-50.png"));
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_Y, InputEvent.CTRL_DOWN_MASK));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideView slideView = getCurrentSlideView();
        if (slideView == null) return;

        slideView.getCommandManager().redo();
    }
}
