package raf.graffito.dsw.gui.swing.command;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class MoveElementsCommand implements Command {

    private final Slide slide;
    private final List<SlideElement> elements;

    private final List<Double> oldX;
    private final List<Double> oldY;
    private final List<Double> newX;
    private final List<Double> newY;

    public MoveElementsCommand(
            Slide slide,
            List<SlideElement> elements,
            List<Double> oldX,
            List<Double> oldY,
            List<Double> newX,
            List<Double> newY
    ) {
        this.slide = slide;
        this.elements = new ArrayList<>(elements);
        this.oldX = new ArrayList<>(oldX);
        this.oldY = new ArrayList<>(oldY);
        this.newX = new ArrayList<>(newX);
        this.newY = new ArrayList<>(newY);
    }

    @Override
    public void execute() {
        for (int i = 0; i < elements.size(); i++) {
            SlideElement el = elements.get(i);
            el.setX(newX.get(i));
            el.setY(newY.get(i));
        }
        slide.notifySubscribers(slide);
    }

    @Override
    public void undo() {
        for (int i = 0; i < elements.size(); i++) {
            SlideElement el = elements.get(i);
            el.setX(oldX.get(i));
            el.setY(oldY.get(i));
        }
        slide.notifySubscribers(slide);
    }
}