package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.serialization.JsonSerializationStrategy;
import raf.graffito.dsw.serialization.SerializationContext;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class SaveAction extends AbstractGraffAction {

    public SaveAction() {

        putValue(NAME, "Save");
        putValue(SHORT_DESCRIPTION, "Save");
        putValue(SMALL_ICON, loadIcon("/images/icons8-save-50.png"));
    }

    private final SerializationContext context =
            new SerializationContext(new JsonSerializationStrategy());

    @Override
    public void actionPerformed(ActionEvent e) {

        Project project = MainFrame.getInstance().getProjectView().getCurrentProject();
        if (project == null) return;

        if (!project.isDirty()) {
            return;
        }

        if (project.getFile() == null) {
            new SaveAsAction().actionPerformed(e);
            return;
        }

        try {
            context.save(project, project.getFile());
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
