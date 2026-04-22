package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.serialization.JsonSerializationStrategy;
import raf.graffito.dsw.serialization.SerializationContext;
import raf.graffito.dsw.util.TemplateUtil;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class SaveTemplateAction extends AbstractGraffAction {

    public SaveTemplateAction() {
        putValue(NAME, "Save As Template");
        putValue(SHORT_DESCRIPTION, "Save as template");
        putValue(SMALL_ICON, loadIcon("/images/icons8-template-50.png"));
    }

    private final SerializationContext context =
            new SerializationContext(new JsonSerializationStrategy());

    @Override
    public void actionPerformed(ActionEvent e) {

        Project project = MainFrame.getInstance().getProjectView().getCurrentProject();
        if (project == null) {
            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Nema otvorenog projekta.",
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        File dir = TemplateUtil.ensureTemplateDir();

        JFileChooser chooser = new JFileChooser(dir);
        chooser.setDialogTitle("Sačuvaj kao šablon");
        chooser.setSelectedFile(new File(dir, project.getName() + ".template.json"));

        if (chooser.showSaveDialog(MainFrame.getInstance()) != JFileChooser.APPROVE_OPTION)
            return;

        File file = chooser.getSelectedFile();

        try {
            context.save(project, file);

            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Šablon uspešno sačuvan.",
                    "OK",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Greška pri snimanju šablona",
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}