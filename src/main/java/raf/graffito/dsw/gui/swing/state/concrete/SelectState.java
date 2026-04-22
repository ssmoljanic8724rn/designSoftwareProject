package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.List;

public class SelectState implements State {

    private boolean draggingRect = false;
    private double startX, startY;
    private double endX, endY;

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {
        if (view == null) return;
        Slide slide = view.getSlide();
        if (slide == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        List<SlideElement> elements = slide.getElements();
        if (elements == null) return;


        SlideElement clicked = null;
        for (int i = elements.size() - 1; i >= 0; i--) {
            SlideElement el = elements.get(i);
            if (el.contains(mx, my)) {
                clicked = el;
                break;
            }
        }

        if (clicked != null) {

            for (SlideElement el : elements) {
                el.setSelected(false);
            }
            clicked.setSelected(true);
            slide.notifySubscribers(slide);
            draggingRect = false;
            return;
        }


        draggingRect = true;
        startX = mx;
        startY = my;
        endX = mx;
        endY = my;


        for (SlideElement el : elements) {
            el.setSelected(false);
        }

        view.setSelectionRectangle(startX, startY, endX, endY);
    }

    @Override
    public void mouseDragged(MouseEvent e, SlideView view) {
        if (!draggingRect || view == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        endX = mx;
        endY = my;

        view.setSelectionRectangle(startX, startY, endX, endY);
    }

    @Override
    public void mouseReleased(MouseEvent e, SlideView view) {
        if (view == null) return;
        Slide slide = view.getSlide();
        if (slide == null) return;

        if (!draggingRect) return;

        draggingRect = false;
        view.clearSelectionRectangle();

        double x1 = Math.min(startX, endX);
        double y1 = Math.min(startY, endY);
        double x2 = Math.max(startX, endX);
        double y2 = Math.max(startY, endY);

        List<SlideElement> elements = slide.getElements();
        if (elements == null) return;

        for (SlideElement el : elements) {
            double ex1 = el.getX();
            double ey1 = el.getY();
            double ex2 = el.getX() + el.getWidth();
            double ey2 = el.getY() + el.getHeight();


            boolean inside =
                    ex1 >= x1 && ey1 >= y1 &&
                            ex2 <= x2 && ey2 <= y2;

            el.setSelected(inside);
        }

        slide.notifySubscribers(slide);
    }

    @Override public void mouseClicked(MouseEvent e, SlideView view) { }
    @Override public void mouseWheelMoved(MouseWheelEvent e, SlideView view) { }
}
