package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.gui.swing.command.AddElementCommand;
import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.elements.LogoElement;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.List;

public class AddLogoState implements State {

    private static final double DEFAULT_SIZE = 100;

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {
        if (view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());


        List<SlideElement> elements = slide.getElements();
        for (SlideElement el : elements) {
            el.setSelected(false);
        }

        LogoElement logo = new LogoElement("Logo", mx, my, DEFAULT_SIZE, DEFAULT_SIZE, true);

        AddElementCommand cmd = new AddElementCommand(slide, logo);

        view.getCommandManager().pushAndExecute(cmd);
    }

    @Override public void mouseDragged(MouseEvent e, SlideView view) { }
    @Override public void mouseReleased(MouseEvent e, SlideView view) { }
    @Override public void mouseClicked(MouseEvent e, SlideView view) { }
    @Override public void mouseWheelMoved(MouseWheelEvent e, SlideView view) { }
}
