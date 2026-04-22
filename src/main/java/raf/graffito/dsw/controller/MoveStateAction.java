package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class MoveStateAction extends AbstractGraffAction {

    public MoveStateAction() {
        putValue(NAME, "Move");
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_T, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/icons8-move-50.png"));
        putValue(SHORT_DESCRIPTION, "Move");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ApplicationFramework.getInstance()
                .getStateManager()
                .setMoveState();
    }
}
