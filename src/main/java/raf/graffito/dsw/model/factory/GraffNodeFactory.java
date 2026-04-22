package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Workspace;

public interface GraffNodeFactory {
    GraffNode create(GraffNode parent);
}
