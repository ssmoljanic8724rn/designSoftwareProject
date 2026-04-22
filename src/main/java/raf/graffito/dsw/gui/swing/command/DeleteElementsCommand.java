package raf.graffito.dsw.gui.swing.command;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.util.ArrayList;
import java.util.List;

public class DeleteElementsCommand implements Command {

    private final Slide slide;
    private final List<SlideElement> elements;

    public DeleteElementsCommand(Slide slide, List<SlideElement> elements) {
        this.slide = slide;
        this.elements = new ArrayList<>(elements);
    }

    @Override
    public void execute() {
        for (SlideElement el : elements) {
            slide.removeElement(el);
        }
    }

    @Override
    public void undo() {
        for (SlideElement el : elements) {
            slide.addElement(el);
        }
    }
}
