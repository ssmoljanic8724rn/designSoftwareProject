package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.model.Project;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ChangeProjectAuthorAction extends AbstractGraffAction {

    public ChangeProjectAuthorAction() {

        putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_A, ActionEvent.CTRL_MASK));
        putValue(SMALL_ICON, loadIcon("/images/icons8-change-user-50.png"));
        putValue(NAME, "Change author");
        putValue(SHORT_DESCRIPTION, "Change author");

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GraffTreeItem selected = MainFrame.getInstance().getGraffTree().getSelectedNode();
        if (selected == null || !(selected.getGraffNode() instanceof Project)){
            MessageGenerator.getInstance()
                    .generateMessage("Autor se može menjati samo za projekat.", "GREŠKA");
            return;
        }

        Project p = (Project) selected.getGraffNode();
        String newAuthor = JOptionPane.showInputDialog("Unesi novog autora:", p.getAuthor());
        if (newAuthor == null || newAuthor.trim().isEmpty()){
            return;
        }

        p.setAuthor(newAuthor.trim());
    }
}
