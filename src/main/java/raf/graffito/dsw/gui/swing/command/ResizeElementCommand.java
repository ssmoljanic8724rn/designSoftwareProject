package raf.graffito.dsw.gui.swing.command;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.elements.TextElement;

import java.awt.*;

public class ResizeElementCommand implements Command {

    private final Slide slide;
    private final SlideElement element;

    private final double oldW;
    private final double oldH;
    private final double newW;
    private final double newH;

    private final Integer oldFontSize;
    private final Integer newFontSize;

    public ResizeElementCommand(
            Slide slide,
            SlideElement element,
            double oldW, double oldH,
            double newW, double newH,
            Integer oldFontSize,
            Integer newFontSize
    ) {
        this.slide = slide;
        this.element = element;
        this.oldW = oldW;
        this.oldH = oldH;
        this.newW = newW;
        this.newH = newH;
        this.oldFontSize = oldFontSize;
        this.newFontSize = newFontSize;
    }

    @Override
    public void execute() {
        element.setWidth(newW);
        element.setHeight(newH);
        applyFontSize(newFontSize);
        slide.notifySubscribers(slide);
    }

    @Override
    public void undo() {
        element.setWidth(oldW);
        element.setHeight(oldH);
        applyFontSize(oldFontSize);
        slide.notifySubscribers(slide);
    }

    private void applyFontSize(Integer size) {
        if (size == null) return;

        if (element instanceof TextElement te) {
            Font oldFont = te.getFont();
            if (oldFont == null) {
                oldFont = new Font("SansSerif", Font.PLAIN, size);
            }
            te.setFont(oldFont.deriveFont((float) size));
        }
    }
}
