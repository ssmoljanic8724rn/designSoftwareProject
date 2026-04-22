package raf.graffito.dsw.gui.swing.view.project;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.message.Subscriber;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;
import raf.graffito.dsw.model.decorator.ColorDecorator;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class ProjectView extends JPanel implements Subscriber {

    private JLabel projectNameLabel;
    private JLabel authorLabel;
    private JLabel currentPresentationLabel;
    private JPanel infoPanel;

    private JTabbedPane tabbedPane;
    private Project currentProject;
    private Color projectColor;

    private static final Set<Color> usedColors = new HashSet<>();

    private ImageGalleryPanel imageGalleryPanel;

    public ProjectView() {
        setLayout(new BorderLayout());

        infoPanel = new JPanel(new GridLayout(1, 3));
        projectNameLabel = new JLabel("Projekat: ", SwingConstants.CENTER);
        authorLabel = new JLabel("Autor: ", SwingConstants.CENTER);
        currentPresentationLabel = new JLabel("Prezentacija: ", SwingConstants.CENTER);

        infoPanel.add(projectNameLabel);
        infoPanel.add(authorLabel);
        infoPanel.add(currentPresentationLabel);

        add(infoPanel, BorderLayout.NORTH);

        imageGalleryPanel = new ImageGalleryPanel();
        add(imageGalleryPanel, BorderLayout.WEST);

        imageGalleryPanel.getList().addListSelectionListener(ev -> {
            if (ev.getValueIsAdjusting()) return;

            String path = imageGalleryPanel.getList().getSelectedValue();
            if (path == null) return;

                    ApplicationFramework.getInstance()
                    .getStateManager()
                    .getAddImageState()
                    .setCurrentImagePath(path);
        });


        tabbedPane = new JTabbedPane();
        add(tabbedPane, BorderLayout.CENTER);
    }

    public void openProject(Project project) {
        if (project == null) return;


        if (currentProject != null) {
            currentProject.removeSubscriber(this);
            if (currentProject.getParent() instanceof Workspace oldWorkspace)
                oldWorkspace.removeSubscriber(this);
        }

        this.currentProject = project;
        currentProject.addSubscriber(this);

        if (project.getParent() instanceof Workspace workspace) {
            workspace.addSubscriber(this);
        }

        projectNameLabel.setText("Projekat: " + currentProject.getName());
        authorLabel.setText("Autor: " + currentProject.getAuthor());
        currentPresentationLabel.setText("Prezentacija: " );

        tabbedPane.removeAll();

        Color selectedColor = JColorChooser.showDialog(
                this,
                "Izaberi boju za projekat: " + project.getName(),
                Color.LIGHT_GRAY
        );

        if (selectedColor != null) {
            if (usedColors.contains(selectedColor)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Ova boja je već dodeljena drugom projektu. Izaberi drugu.",
                        "Upozorenje",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            projectColor = selectedColor;
            usedColors.add(projectColor);
        }
        else if (projectColor == null) {
            projectColor = Color.LIGHT_GRAY;
        }

        for (GraffNode node : project.getChildren()) {
            if (node instanceof Presentation p) {
                PresentationView presView = new PresentationView(p);
                tabbedPane.addTab(p.getName(), presView);
                int index = tabbedPane.indexOfComponent(presView);
                tabbedPane.setBackgroundAt(index, projectColor);
                tabbedPane.setForegroundAt(index, Color.BLACK);
            }
        }

        if (tabbedPane.getTabCount() > 0) {
            currentPresentationLabel.setText("Prezentacija: " + tabbedPane.getTitleAt(0));
        } else {
            currentPresentationLabel.setText("Prezentacija: ");
        }

        tabbedPane.addChangeListener(e -> {
            int index = tabbedPane.getSelectedIndex();
            if (index >= 0) {
                currentPresentationLabel.setText("Prezentacija: " + tabbedPane.getTitleAt(index));
            } else {
                currentPresentationLabel.setText("Prezentacija: ");
            }
        });

        imageGalleryPanel.setImages(project.getImagePaths());

        revalidate();
        repaint();
    }


    @Override
    public void update(Object notification) {

        if (notification instanceof Workspace workspace) {
            if (currentProject != null &&
                    !workspace.getChildren().contains(currentProject)) {
                clearProject();
                return;
            }
        }

        if (notification instanceof Project project) {

            if (currentProject != null && currentProject == project) {

                imageGalleryPanel.setImages(project.getImagePaths());
                projectNameLabel.setText("Projekat: " + project.getName());
                authorLabel.setText("Autor: " + project.getAuthor());

                for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                    Component c = tabbedPane.getComponentAt(i);
                    if (c instanceof PresentationView presView) {
                        Presentation p = presView.getPresentation();
                        String tabTitle = tabbedPane.getTitleAt(i);

                        if (!tabTitle.equals(p.getName())) {
                            tabbedPane.setTitleAt(i, p.getName());

                            int selectedIndex = tabbedPane.getSelectedIndex();
                            if (selectedIndex == i) {
                                currentPresentationLabel.setText("Prezentacija: " + p.getName());
                            }
                        }
                    }
                }

                revalidate();
                repaint();
            }


            for (int i = tabbedPane.getTabCount() - 1; i >= 0; i--) {
                String tabName = tabbedPane.getTitleAt(i);
                boolean exists = project.getChildren().stream()
                        .anyMatch(node -> node.getName().equals(tabName));
                if (!exists) {
                    tabbedPane.remove(i);
                }
            }

            for (GraffNode node : project.getChildren()) {
                if (node instanceof Presentation p) {
                    boolean alreadyExists = false;
                    for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                        if (tabbedPane.getTitleAt(i).equals(p.getName())) {
                            alreadyExists = true;
                            break;
                        }
                    }
                    if (!alreadyExists) {
                        PresentationView presView = new PresentationView(p);
                        tabbedPane.addTab(p.getName(), presView);

                        int index = tabbedPane.indexOfComponent(presView);
                        tabbedPane.setBackgroundAt(index, projectColor);
                        tabbedPane.setForegroundAt(index, Color.BLACK);
                    }
                }
            }

            revalidate();
            repaint();
        }




    }


    public void clearProject() {

        if (currentProject != null) {
            currentProject.removeSubscriber(this);
            if (currentProject.getParent() instanceof Workspace workspace) {
                workspace.removeSubscriber(this);
            }
        }

        tabbedPane.removeAll();
        projectNameLabel.setText("Projekat: ");
        authorLabel.setText("Autor: ");
        currentPresentationLabel.setText("Prezentacija: ");

        if(projectColor != null){
            usedColors.remove(projectColor);
            projectColor = null;

        }
        currentProject = null;

        revalidate();
        repaint();
    }


    public Project getCurrentProject() {
        return currentProject;
    }

    public void setCurrentProject(Project project) {

        if (project == null) {
            clearProject();
            return;
        }

        if (currentProject != null) {
            currentProject.removeSubscriber(this);
            if (currentProject.getParent() instanceof Workspace oldWorkspace) {
                oldWorkspace.removeSubscriber(this);
            }
        }

        this.currentProject = project;
        currentProject.addSubscriber(this);

        if (project.getParent() instanceof Workspace workspace) {
            workspace.addSubscriber(this);
        }

        projectNameLabel.setText("Projekat: " + project.getName());
        authorLabel.setText("Autor: " + project.getAuthor());
        currentPresentationLabel.setText("Prezentacija: ");

        tabbedPane.removeAll();

        if (projectColor == null) {
            projectColor = Color.LIGHT_GRAY;
        }

        for (GraffNode node : project.getChildren()) {
            if (node instanceof Presentation p) {
                PresentationView presView = new PresentationView(p);
                tabbedPane.addTab(p.getName(), presView);

                int index = tabbedPane.indexOfComponent(presView);
                tabbedPane.setBackgroundAt(index, projectColor);
                tabbedPane.setForegroundAt(index, Color.BLACK);
            }
        }

        if (tabbedPane.getTabCount() > 0) {
            currentPresentationLabel.setText(
                    "Prezentacija: " + tabbedPane.getTitleAt(0)
            );
        }

        revalidate();
        repaint();
    }

    public void setCurrentPresentationLabel(JLabel currentPresentationLabel) {
        this.currentPresentationLabel = currentPresentationLabel;
    }

    public Color getProjectColor() {
        return projectColor;
    }

    public JTabbedPane getTabbedPane() {
        return tabbedPane;
    }
}


