package raf.graffito.dsw.model.space;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.space.SpaceCheckStrategy;
import raf.graffito.dsw.model.space.SumAreaSpaceCheckStrategy;

public class SlideSpaceService {

    private SpaceCheckStrategy strategy;

    public SlideSpaceService() {
        this.strategy = new SumAreaSpaceCheckStrategy(); // default
    }

    public void setStrategy(SpaceCheckStrategy strategy) {
        if (strategy != null) this.strategy = strategy;
    }

    public SpaceCheckStrategy getStrategy() {
        return strategy;
    }

    public boolean canAdd(Slide slide, SlideElement newElement, double slideW, double slideH) {
        return strategy.hasEnoughSpace(slide, newElement, slideW, slideH);
    }
}