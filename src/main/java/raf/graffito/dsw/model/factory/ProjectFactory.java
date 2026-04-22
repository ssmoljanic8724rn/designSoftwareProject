package raf.graffito.dsw.model.factory;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.GraffNodeComposite;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;

public class ProjectFactory implements GraffNodeFactory {
    private static int br = 1;

    @Override
    public GraffNode create(GraffNode parent) {
        if (!(parent instanceof Workspace)) {
            throw new IllegalArgumentException("Project ide samo pod Workspace.");
        }

        String name   = "Project " + (br++);
        String title  = name;
        String author = "Unknown";
        int number = br;

        Project p = new Project(name,author,number,title);
        return p;
    }
}