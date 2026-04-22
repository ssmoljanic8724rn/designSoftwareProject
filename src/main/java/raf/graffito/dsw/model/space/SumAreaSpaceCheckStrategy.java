package raf.graffito.dsw.model.space;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

public class SumAreaSpaceCheckStrategy implements SpaceCheckStrategy {

    @Override
    public boolean hasEnoughSpace(Slide slide, SlideElement newElement, double slideWidth, double slideHeight) {
        if (slide == null || newElement == null) return false;

        double total = slideWidth * slideHeight;
        if (total <= 0) return false;

        double occupied = 0.0;
        for (SlideElement el : slide.getElements()) {
            occupied += Math.max(0, el.getWidth()) * Math.max(0, el.getHeight());
        }
        occupied += Math.max(0, newElement.getWidth()) * Math.max(0, newElement.getHeight());

        double maxOccupied = (1.0 - SpaceRules.MIN_FREE_RATIO) * total; // 80%
        return occupied <= maxOccupied;
    }
}