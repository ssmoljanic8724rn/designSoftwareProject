package raf.graffito.dsw.gui.swing.tree.controller;

import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.GraffNodeComposite;
import raf.graffito.dsw.model.Project;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellEditor;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.EventObject;

public class GraffTreeCellEditor extends DefaultTreeCellEditor implements ActionListener {
    private Object clickedOn = null;
    private JTextField edit = null;

    public GraffTreeCellEditor(JTree arg0, DefaultTreeCellRenderer arg1) {
        super(arg0, arg1);
    }

    public Component getTreeCellEditorComponent(JTree arg0, Object arg1, boolean arg2, boolean arg3, boolean arg4, int arg5) {
        //super.getTreeCellEditorComponent(arg0,arg1,arg2,arg3,arg4,arg5);
        clickedOn = arg1;
        edit = new JTextField(arg1.toString());
        edit.addActionListener(this);
        return edit;
    }


    public boolean isCellEditable(EventObject arg0) {
        if (arg0 instanceof MouseEvent)
            if (((MouseEvent) arg0).getClickCount() == 3) {
                return true;
            }
        return false;
    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (!(clickedOn instanceof GraffTreeItem))
            return;

        GraffTreeItem clicked = (GraffTreeItem) clickedOn;
        String newName = e.getActionCommand();

        if (newName == null || newName.isBlank())
            return;

        GraffNode node = clicked.getGraffNode();
        GraffNode parent = node.getParent();

        if (parent instanceof GraffNodeComposite composite) {
            for (GraffNode sibling : composite.getChildren()) {
                if (sibling != node && newName.equals(sibling.getName())) {
                    MessageGenerator.getInstance()
                            .generateMessage("Čvor sa imenom '" + newName + "' već postoji u ovom direktorijumu.", "GREŠKA");
                    return;
                }
            }
        }

        node.setName(newName);
        clicked.setName(newName);
    }





}
