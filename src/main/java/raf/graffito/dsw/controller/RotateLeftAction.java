package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.command.RotateElementsCommand;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.gui.swing.view.project.ProjectView;
import raf.graffito.dsw.gui.swing.view.project.PresentationView;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class RotateLeftAction extends AbstractGraffAction {

    public RotateLeftAction() {
        putValue(NAME, "Rotate left");
        putValue(SHORT_DESCRIPTION, "Rotate left");
        putValue(SMALL_ICON, loadIcon("/images/icons8-rotate-left-50.png"));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SlideView slideView = getCurrentSlideView();
        if (slideView == null) return;

        Slide slide = slideView.getSlide();
        if (slide == null) return;

        List<SlideElement> selected = slide.getElements().stream()
                .filter(SlideElement::isSelected)
                .toList();

        if (selected.isEmpty()) return;

        RotateElementsCommand cmd = new RotateElementsCommand(
                slide,
                selected,
                -Math.PI / 2
        );

        slideView.getCommandManager().pushAndExecute(cmd);
    }
}
