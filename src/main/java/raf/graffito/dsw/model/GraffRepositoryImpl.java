package raf.graffito.dsw.model;

import raf.graffito.dsw.model.factory.GraffNodeFactory;
import raf.graffito.dsw.model.factory.PresentationFactory;
import raf.graffito.dsw.model.factory.ProjectFactory;
import raf.graffito.dsw.model.factory.SlideFactory;
import raf.graffito.dsw.model.factory.WorkspaceFactory;

public class GraffRepositoryImpl implements GraffRepository {

    private final WorkspaceFactory workspaceFactory = new WorkspaceFactory();
    private final ProjectFactory projectFactory = new ProjectFactory();
    private final PresentationFactory presentationFactory = new PresentationFactory();
    private final SlideFactory slideFactory = new SlideFactory();


    private final Workspace workspace;

    private final GraffNodeFactory graffNodeFactory = new GraffNodeFactory() {

        @Override
        public GraffNode create(GraffNode parent) {
            if (parent == null) {
                throw new IllegalArgumentException("Parent je null (Workspace se kreira u konstruktoru repo-a).");
            }

            if (parent instanceof Workspace)  return projectFactory.create(parent);       // WS -> Project
            if (parent instanceof Project)  return presentationFactory.create(parent);  // Project -> Presentation (promeni u slideFactory ako želiš)
            if (parent instanceof Presentation) return slideFactory.create(parent);         // Presentation -> Slide
            throw new IllegalArgumentException("Nepodržan parent: " + parent.getClass().getSimpleName());
        }

    };

    public GraffRepositoryImpl() {
        this.workspace = (Workspace) workspaceFactory.create(null);
    }

    @Override
    public Workspace getWorkspace() {
        return workspace;
    }

    @Override
    public GraffNodeFactory getGraffNodeFactory() {
        return graffNodeFactory;
    }

    @Override
    public ProjectFactory getProjectFactory() {
        return projectFactory;
    }

    @Override
    public PresentationFactory getPresentationFactory() {
        return presentationFactory;
    }

    @Override
    public SlideFactory getSlideFactory() {
        return slideFactory;
    }

    @Override
    public WorkspaceFactory getWorkspaceFactory() {
        return workspaceFactory;
    }
}
