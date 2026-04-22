package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Workspace;

public class WorkspaceFactory implements GraffNodeFactory {

    @Override
    public GraffNode create(GraffNode parent) {
        if (parent != null) {
            throw new IllegalArgumentException("Workspace je root i ne sme imati parent.");
        }
        return new Workspace("Workspace");
    }
}