package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.gui.swing.command.MoveElementsCommand;
import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.ArrayList;
import java.util.List;

public class MoveState implements State {


    private double startMouseX;
    private double startMouseY;


    private boolean dragging = false;


    private final List<SlideElement> movingElements = new ArrayList<>();
    private final List<Double> startX = new ArrayList<>();
    private final List<Double> startY = new ArrayList<>();

    private final List<Double> endX = new ArrayList<>();
    private final List<Double> endY = new ArrayList<>();

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {
        if (view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;


        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        List<SlideElement> elements = slide.getElements();


        List<SlideElement> selected = getSelected(elements);
        if (selected.isEmpty()) {
            SlideElement clicked = findTopmostElementAt(elements, mx, my);
            if (clicked != null) {
                deselectAll(elements);
                clicked.setSelected(true);
                selected.add(clicked);
            }
        }


        if (selected.isEmpty()) {
            dragging = false;
            return;
        }


        dragging = true;
        startMouseX = mx;
        startMouseY = my;

        movingElements.clear();
        startX.clear();
        startY.clear();

        for (SlideElement el : selected) {
            movingElements.add(el);
            startX.add(el.getX());
            startY.add(el.getY());
        }


        slide.notifySubscribers(slide);
    }

    @Override
    public void mouseDragged(MouseEvent e, SlideView view) {
        if (!dragging || view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        double dx = mx - startMouseX;
        double dy = my - startMouseY;


        for (int i = 0; i < movingElements.size(); i++) {
            SlideElement el = movingElements.get(i);
            double sx = startX.get(i);
            double sy = startY.get(i);

            el.setX(sx + dx);
            el.setY(sy + dy);
        }

        slide.notifySubscribers(slide);
    }

    @Override
    public void mouseReleased(MouseEvent e, SlideView view) {
        if (!dragging || view == null) return;
        dragging = false;

        Slide slide = view.getSlide();
        if (slide == null) return;

        endX.clear();
        endY.clear();

        for (SlideElement el : movingElements) {
            endX.add(el.getX());
            endY.add(el.getY());
        }

        boolean changed = false;
        for (int i = 0; i < startX.size(); i++) {
            if (!startX.get(i).equals(endX.get(i)) ||
                    !startY.get(i).equals(endY.get(i))) {
                changed = true;
                break;
            }
        }

        if (changed) {
            MoveElementsCommand cmd = new MoveElementsCommand(slide, movingElements, startX, startY, endX, endY);

            view.getCommandManager().pushAndExecute(cmd);
        }

        movingElements.clear();
        startX.clear();
        startY.clear();
        endX.clear();
        endY.clear();
    }

    @Override
    public void mouseClicked(MouseEvent e, SlideView view) {

    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e, SlideView view) {

    }



    private List<SlideElement> getSelected(List<SlideElement> elements) {
        List<SlideElement> selected = new ArrayList<>();
        for (SlideElement el : elements) {
            if (el.isSelected()) {
                selected.add(el);
            }
        }
        return selected;
    }

    private void deselectAll(List<SlideElement> elements) {
        for (SlideElement el : elements) {
            el.setSelected(false);
        }
    }

    private SlideElement findTopmostElementAt(List<SlideElement> elements, double mx, double my) {

        for (int i = elements.size() - 1; i >= 0; i--) {
            SlideElement el = elements.get(i);
            if (el.contains(mx, my)) {
                return el;
            }
        }
        return null;
    }
}
