package raf.graffito.dsw.controller;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.tree.GraffTree;
import raf.graffito.dsw.gui.swing.tree.GraffTreeImpl;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;
import raf.graffito.dsw.serialization.JsonSerializationStrategy;
import raf.graffito.dsw.serialization.SerializationContext;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import java.awt.event.ActionEvent;
import java.io.File;

public class OpenAction extends AbstractGraffAction {

    public OpenAction() {

        putValue(NAME, "Open");
        putValue(SHORT_DESCRIPTION, "Open");
        putValue(SMALL_ICON, loadIcon("/images/icons8-opened-folder-50.png"));

    }

    private final SerializationContext context = new SerializationContext(new JsonSerializationStrategy());

    @Override
    public void actionPerformed(ActionEvent e) {

        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(MainFrame.getInstance()) != JFileChooser.APPROVE_OPTION)
            return;

        File file = chooser.getSelectedFile();

        try {
            Project project = context.load(file, Project.class);
            project.setFile(file);
            project.clearDirty();

            MainFrame mf = MainFrame.getInstance();

            mf.getProjectView().setCurrentProject(project);

            GraffTreeImpl treeImpl = (GraffTreeImpl) MainFrame.getInstance().getGraffTree();
            treeImpl.loadProject(project);

            mf.clearCommandManagers();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Greška pri otvaranju projekta",
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
