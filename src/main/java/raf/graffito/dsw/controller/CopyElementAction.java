package raf.graffito.dsw.controller;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.gui.swing.view.project.ProjectView;
import raf.graffito.dsw.gui.swing.view.project.PresentationView;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.elements.ElementPrototype;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class CopyElementAction extends AbstractGraffAction {

    public CopyElementAction() {

        putValue(SMALL_ICON, loadIcon("/images/icons8-copy-50.png"));
        putValue(NAME, "Copy element");
        putValue(SHORT_DESCRIPTION, "");
        putValue(SHORT_DESCRIPTION, "Duplicate");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        ProjectView projectView = MainFrame.getInstance().getProjectView();

        JTabbedPane tabs = projectView.getTabbedPane();
        Component c = tabs.getSelectedComponent();
        if (!(c instanceof PresentationView presView)) {
            MessageGenerator.getInstance()
                    .generateMessage("Nijedna prezentacija nije aktivna.", "GREŠKA");
            return;
        }


        SlideView slideView = presView.getSlideView();

        Slide slide = slideView.getSlide();


        List<SlideElement> elements = slide.getElements();
        if (elements == null || elements.isEmpty()) {
            MessageGenerator.getInstance()
                    .generateMessage("Na slajdu nema elemenata za kopiranje.", "OBAVEŠTENJE");
            return;
        }


        List<SlideElement> selected = new ArrayList<>();
        for (SlideElement el : elements) {
            if (el.isSelected()) {
                selected.add(el);
            }
        }

        if (selected.isEmpty()) {
            MessageGenerator.getInstance()
                    .generateMessage("Nijedan element nije selektovan za kopiranje.", "OBAVEŠTENJE");
            return;
        }


        final double OFFSET = 20.0;
        List<SlideElement> clones = new ArrayList<>();

        for (SlideElement el : selected) {
            ElementPrototype proto = el.clone();

            if (!(proto instanceof SlideElement copy)) {
                continue;
            }


            el.setSelected(false);


            copy.setSelected(true);
            copy.setX(el.getX() + OFFSET);
            copy.setY(el.getY() + OFFSET);


            copy.setName(el.getName() + " (copy)");

            clones.add(copy);
        }


        for (SlideElement copy : clones) {
            slide.addElement(copy);
        }
    }
}
