package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.model.*;

public class SlideFactory implements GraffNodeFactory {
    private static int br = 1;

    @Override
    public GraffNode create(GraffNode parent) {
        if (!(parent instanceof Project || parent instanceof Presentation)) {
            throw new IllegalArgumentException("Slide ide pod Project ili Presentation.");
        }
        String name = "Slide " + (br++);
        String content = "";
        Slide s = new Slide(name,content);
        return s;
    }
}