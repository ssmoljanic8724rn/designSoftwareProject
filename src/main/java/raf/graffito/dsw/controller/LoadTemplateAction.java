package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.tree.GraffTreeImpl;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.serialization.JsonSerializationStrategy;
import raf.graffito.dsw.serialization.SerializationContext;
import raf.graffito.dsw.util.TemplateApplier;
import raf.graffito.dsw.util.TemplateUtil;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class LoadTemplateAction extends AbstractGraffAction {

    public LoadTemplateAction() {
        putValue(NAME, "Load Template");
        putValue(SHORT_DESCRIPTION, "Load template");
        putValue(SMALL_ICON, loadIcon("/images/icons8-load-50.png"));
    }

    private final SerializationContext context =
            new SerializationContext(new JsonSerializationStrategy());

    @Override
    public void actionPerformed(ActionEvent e) {

        Project target = MainFrame.getInstance().getProjectView().getCurrentProject();
        if (target == null) {
            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Nema otvorenog projekta na koji može da se primeni šablon.",
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        File dir = TemplateUtil.ensureTemplateDir();
        JFileChooser chooser = new JFileChooser(dir);
        chooser.setDialogTitle("Učitaj šablon");

        if (chooser.showOpenDialog(MainFrame.getInstance()) != JFileChooser.APPROVE_OPTION)
            return;

        File file = chooser.getSelectedFile();

        try {
            Project template = context.load(file, Project.class);

            TemplateApplier.applyTo(target, template);

            MainFrame.getInstance().getProjectView().setCurrentProject(target);

            GraffTreeImpl treeImpl = (GraffTreeImpl) MainFrame.getInstance().getGraffTree();
            treeImpl.loadProject(target);

            MainFrame.getInstance().clearCommandManagers();

            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Šablon uspešno primenjen.",
                    "OK",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    MainFrame.getInstance(),
                    "Greška pri učitavanju šablona",
                    "Greška",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}