package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.serialization.JsonSerializationStrategy;
import raf.graffito.dsw.serialization.SerializationContext;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class SaveAsAction extends AbstractGraffAction {

    public SaveAsAction() {

        putValue(NAME, "Save As");
        putValue(SHORT_DESCRIPTION, "Save as");
        putValue(SMALL_ICON, loadIcon("/images/icons8-save-as-50.png"));

    }

    private final SerializationContext context = new SerializationContext(new JsonSerializationStrategy());

    @Override
    public void actionPerformed(ActionEvent e) {

        Project project = MainFrame.getInstance().getProjectView().getCurrentProject();
        if (project == null) return;

        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(MainFrame.getInstance()) != JFileChooser.APPROVE_OPTION)
            return;

        File file = chooser.getSelectedFile();

        try {
            context.save(project, file);
            project.setFile(file);
            project.clearDirty();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Greška pri snimanju projekta",
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
