package raf.graffito.dsw.model.space;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

public interface SpaceCheckStrategy {
    boolean hasEnoughSpace(Slide slide, SlideElement newElement, double slideWidth, double slideHeight);
}
