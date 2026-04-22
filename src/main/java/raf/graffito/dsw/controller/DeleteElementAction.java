package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.command.DeleteElementsCommand;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.gui.swing.view.project.PresentationView;
import raf.graffito.dsw.gui.swing.view.project.ProjectView;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class DeleteElementAction extends AbstractGraffAction{

    public DeleteElementAction() {
        putValue(SMALL_ICON, loadIcon("/images/icons8-delete-48.png"));
        putValue(NAME, "Delete element");
        putValue(SHORT_DESCRIPTION, "Delete element");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        ProjectView projectView = MainFrame.getInstance().getProjectView();
        if (projectView == null) return;

        JTabbedPane tabs = projectView.getTabbedPane();
        Component c = tabs.getSelectedComponent();
        if (!(c instanceof PresentationView presView)) return;

        SlideView slideView = presView.getSlideView();
        if (slideView == null) return;

        Slide slide = slideView.getSlide();
        if (slide == null) return;

        List<SlideElement> toDelete = new ArrayList<>();
        for (SlideElement el : slide.getElements()) {
            if (el.isSelected()) {
                toDelete.add(el);
            }
        }

        for (SlideElement el : toDelete) {

            DeleteElementsCommand cmd = new DeleteElementsCommand(slide, toDelete);

            slideView.getCommandManager().pushAndExecute(cmd);
        }

        slide.notifySubscribers(slide);
    }

}
