package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.event.ActionEvent;
import java.io.File;

public class LoadImageAction extends AbstractGraffAction {

    public LoadImageAction() {
        putValue(NAME, "Load Images");
        putValue(SHORT_DESCRIPTION, "Load images");
        putValue(SMALL_ICON, loadIcon("/images/icons8-image-50.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Project p = MainFrame.getInstance().getProjectView().getCurrentProject();
        if (p == null) return;

        JFileChooser chooser = new JFileChooser();
        chooser.setMultiSelectionEnabled(true);
        chooser.setFileFilter(new FileNameExtensionFilter(
                "Images (png, jpg, jpeg)", "png", "jpg", "jpeg"
        ));

        if (chooser.showOpenDialog(MainFrame.getInstance()) != JFileChooser.APPROVE_OPTION)
            return;

        File[] files = chooser.getSelectedFiles();
        if (files == null || files.length == 0) return;

        for (File f : files) {
            p.addImagePath(f.getAbsolutePath());
        }
    }
}
