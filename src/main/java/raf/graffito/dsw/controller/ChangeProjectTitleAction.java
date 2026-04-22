package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.tree.GraffTreeImpl;
import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ChangeProjectTitleAction extends AbstractGraffAction {

    public ChangeProjectTitleAction() {
        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_T, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/icons8-change-50.png"));
        putValue(NAME, "Change title");
        putValue(SHORT_DESCRIPTION, "Change title");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedNode();
        MainFrame.getInstance().getGraffTree().renameNode(selected);
    }

}
