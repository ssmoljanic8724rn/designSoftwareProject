package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.gui.swing.view.project.PresentationView;
import raf.graffito.dsw.gui.swing.view.project.ProjectView;
import raf.graffito.dsw.gui.swing.view.project.SlideView;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public abstract class AbstractGraffAction extends AbstractAction {
    protected Icon loadIcon(String path) {
        Icon icon = null;
        URL ImageURL = getClass().getResource(path);
        if (ImageURL != null) {
            Image img = new ImageIcon(ImageURL).getImage();
            Image newImg = img.getScaledInstance(30, 30, Image.SCALE_DEFAULT);
            icon = new ImageIcon(newImg);
        } else {
            System.err.println("File not found");
        }
        return icon;
    }

    public SlideView getCurrentSlideView() {
        ProjectView projectView = MainFrame.getInstance().getProjectView();
        if (projectView == null) return null;

        Component c = projectView.getTabbedPane().getSelectedComponent();
        if (!(c instanceof PresentationView presView)) return null;

        return presView.getSlideView();
    }

}
