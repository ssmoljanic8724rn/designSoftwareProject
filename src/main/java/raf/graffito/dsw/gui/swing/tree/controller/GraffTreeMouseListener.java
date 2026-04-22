package raf.graffito.dsw.gui.swing.tree.controller;

import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.tree.view.GraffTreeView;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.gui.swing.view.project.PresentationView;
import raf.graffito.dsw.gui.swing.view.project.ProjectView;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Slide;

import javax.swing.*;
import javax.swing.tree.TreePath;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GraffTreeMouseListener extends MouseAdapter {

    private final GraffTreeView treeView;

    public GraffTreeMouseListener(GraffTreeView treeView) {
        this.treeView = treeView;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

        if (!SwingUtilities.isLeftMouseButton(e))
            return;

        int clicks = e.getClickCount();

        TreePath path = treeView.getPathForLocation(e.getX(), e.getY());
        if (path == null) return;

        Object node = path.getLastPathComponent();
        if (!(node instanceof GraffTreeItem item))
            return;

        GraffNode graffNode = item.getGraffNode();


        if (clicks == 3) {
            treeView.startEditingAtPath(path);
            return;
        }

        if (clicks == 2) {

            if (graffNode instanceof Project project) {
                MainFrame.getInstance().openProjectInView(project);
                return;
            }


            if (graffNode instanceof Slide slide) {

                if (slide.getParent() instanceof Presentation presentation) {

                    if (!(presentation.getParent() instanceof Project project)) return;

                    ProjectView projectView = MainFrame.getInstance().getProjectView();
                    if (projectView == null || projectView.getCurrentProject() != project) {
                        MainFrame.getInstance().openProjectInView(project);
                        projectView = MainFrame.getInstance().getProjectView();
                    }
                    if (projectView == null) return;

                    JTabbedPane tabs = projectView.getTabbedPane();

                    for (int i = 0; i < tabs.getTabCount(); i++) {
                        Component c = tabs.getComponentAt(i);
                        if (c instanceof PresentationView presView) {
                            if (presView.getPresentation() == presentation) {
                                tabs.setSelectedIndex(i);
                                presView.showSlide(slide);
                                break;
                            }
                        }
                    }

                    return;
                }


                if (slide.getParent() instanceof Project project) {

                    ProjectView projectView = MainFrame.getInstance().getProjectView();
                    if (projectView == null || projectView.getCurrentProject() != project) {
                        MainFrame.getInstance().openProjectInView(project);
                        projectView = MainFrame.getInstance().getProjectView();
                    }
                    if (projectView == null) return;

                    JTabbedPane tabs = projectView.getTabbedPane();
                    if (tabs.getTabCount() == 0) return;

                    // uzmi selektovan tab
                    int idx = tabs.getSelectedIndex();
                    if (idx < 0) idx = 0;

                    Component c = tabs.getComponentAt(idx);
                    if (c instanceof PresentationView presView) {
                        presView.showSlide(slide);
                    }

                }


            }

        }

    }
}

