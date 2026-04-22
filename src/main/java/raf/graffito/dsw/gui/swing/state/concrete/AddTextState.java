package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.gui.swing.command.AddElementCommand;
import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.elements.TextElement;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.List;

public class AddTextState implements State {

    private static final double DEFAULT_WIDTH = 50;
    private static final double DEFAULT_HEIGHT = 50;

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {
        if (view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        String text = JOptionPane.showInputDialog(
                view,
                "Unesite tekst:",
                "Novi tekst",
                JOptionPane.PLAIN_MESSAGE
        );
        if (text == null || text.trim().isEmpty()) {
            return;
        }


        List<SlideElement> elements = slide.getElements();
        for (SlideElement el : elements) {
            el.setSelected(false);
        }

        TextElement txt = new TextElement(
                "Text",
                text,
                mx,
                my,
                DEFAULT_WIDTH,
                DEFAULT_HEIGHT,
                true
        );

        AddElementCommand cmd = new AddElementCommand(slide, txt);

        view.getCommandManager().pushAndExecute(cmd);
    }

    @Override public void mouseDragged(MouseEvent e, SlideView view) { }
    @Override public void mouseReleased(MouseEvent e, SlideView view) { }
    @Override public void mouseClicked(MouseEvent e, SlideView view) { }
    @Override public void mouseWheelMoved(MouseWheelEvent e, SlideView view) { }
}
