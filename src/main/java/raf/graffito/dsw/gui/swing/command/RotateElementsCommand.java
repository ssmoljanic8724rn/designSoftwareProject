package raf.graffito.dsw.gui.swing.command;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class RotateElementsCommand implements Command {

    private final Slide slide;
    private final List<SlideElement> elements;

    private final List<Double> oldAngles;
    private final List<Double> newAngles;

    public RotateElementsCommand(
            Slide slide,
            List<SlideElement> elements,
            double deltaAngle
    ) {
        this.slide = slide;
        this.elements = new ArrayList<>(elements);

        this.oldAngles = new ArrayList<>();
        this.newAngles = new ArrayList<>();

        for (SlideElement el : elements) {
            double oldA = el.getRotation();
            oldAngles.add(oldA);
            newAngles.add(oldA + deltaAngle);
        }
    }

    @Override
    public void execute() {
        for (int i = 0; i < elements.size(); i++) {
            elements.get(i).setRotation(newAngles.get(i));
        }
        slide.notifySubscribers(slide);
    }

    @Override
    public void undo() {
        for (int i = 0; i < elements.size(); i++) {
            elements.get(i).setRotation(oldAngles.get(i));
        }
        slide.notifySubscribers(slide);
    }
}