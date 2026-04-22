package raf.graffito.dsw.model;

import raf.graffito.dsw.model.factory.*;

public interface GraffRepository {

    public Workspace getWorkspace();



    GraffNodeFactory getGraffNodeFactory();

    ProjectFactory getProjectFactory();
    PresentationFactory getPresentationFactory();
    SlideFactory getSlideFactory();
    WorkspaceFactory getWorkspaceFactory();




}
