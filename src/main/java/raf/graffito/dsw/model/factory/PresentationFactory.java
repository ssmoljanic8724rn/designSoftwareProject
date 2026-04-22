package raf.graffito.dsw.model.factory;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Project;

public class PresentationFactory implements GraffNodeFactory {
    private static int br = 1;

    @Override
    public GraffNode create(GraffNode parent) {
        if (!(parent instanceof Project)) {
            throw new IllegalArgumentException("Presentation ide samo pod Project.");
        }
        String name = "Presentation " + (br++);
        Presentation pr = new Presentation(name);
        return pr;
    }
}