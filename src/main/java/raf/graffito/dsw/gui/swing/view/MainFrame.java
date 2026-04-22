package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.controller.ActionManager;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.tree.GraffTree;
import raf.graffito.dsw.gui.swing.tree.GraffTreeImpl;
import raf.graffito.dsw.gui.swing.view.project.PresentationView;
import raf.graffito.dsw.gui.swing.view.project.ProjectView;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.message.Message;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.message.Subscriber;
import raf.graffito.dsw.model.Project;
import raf.graffito.dsw.model.Workspace;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements Subscriber {

    private ActionManager actionManager;
    private JMenuBar menu;
    private JToolBar toolBar;
    private GraffTree graffTree = new GraffTreeImpl();
    private ProjectView projectView;
    private JTree tree;
    private Workspace workspace;



    // Singleton
    private static MainFrame instance;

    private MainFrame() {
    }

    public static MainFrame getInstance() {
        if (instance == null) {
            instance = new MainFrame();
            instance.initialise();
        }
        return instance;
    }

    private void initialise() {
        actionManager = new ActionManager();

        MessageGenerator.getInstance().addSubscriber(this);

        initialiseGUI();
    }

    private void initialiseGUI() {
        Toolkit kit = Toolkit.getDefaultToolkit();
        Dimension screenSize = kit.getScreenSize();
        int screenHeight = screenSize.height;
        int newHeight = (int)(screenHeight*0.6);
        int screenWidth = screenSize.width;
        int newWidth = (int) (screenWidth*0.6) ;
        setSize(newWidth, newHeight );
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Graffito");


        menu = new MyMenuBar();
        setJMenuBar(menu);

        toolBar = new MyToolBar();
        add(toolBar, BorderLayout.NORTH);

        toolBar = new RightToolBar();
        add(toolBar, BorderLayout.EAST);

        JTree workspaceTree = graffTree.generateTree(
               ApplicationFramework.getInstance().getGraffRepository().getWorkspace()
        );
        ApplicationFramework.getInstance()
                .getGraffRepository()
                .getWorkspace()
                .addSubscriber((Subscriber) workspaceTree);

        projectView = new ProjectView();


        JScrollPane scroll = new JScrollPane(workspaceTree);
        scroll.setMinimumSize(new Dimension(200, 150));

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scroll, projectView);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

        getContentPane().add(split, BorderLayout.CENTER);
        split.setDividerLocation(250);
        split.setOneTouchExpandable(true);

        ApplicationFramework.getInstance()
                .getGraffRepository()
                .getWorkspace()
                .addSubscriber(this);
    }

    public void clearCommandManagers() {

        ProjectView projectView = getProjectView();
        if (projectView == null) return;

        JTabbedPane tabs = projectView.getTabbedPane();
        if (tabs == null) return;

        for (int i = 0; i < tabs.getTabCount(); i++) {
            Component c = tabs.getComponentAt(i);

            if (c instanceof PresentationView presView) {
                SlideView slideView = presView.getSlideView();
                if (slideView != null) {
                    slideView.getCommandManager().clear();
                }
            }
        }
    }

    @Override
    public void update(Object message) {

        if (message instanceof Workspace) {
            revalidate();
            repaint();
        }

        else if (message instanceof Message msg) {
            handleMessage(msg);
        }
    }

    private void handleMessage(Message msg) {
        switch (msg.getType()) {
            case "GREŠKA" -> JOptionPane.showMessageDialog(this, msg.getContent(), "Greška", JOptionPane.ERROR_MESSAGE);
            case "OBAVEŠTENJE" -> JOptionPane.showMessageDialog(this, msg.getContent(), "Obaveštenje", JOptionPane.INFORMATION_MESSAGE);
            case "UPOZORENJE" -> JOptionPane.showMessageDialog(this, msg.getContent(), "Upozorenje", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void openProjectInView(Project project) {
        if (project != null) {
            projectView.openProject(project);
        }
    }

    public ActionManager getActionManager() {
        return actionManager;
    }

    public void setActionManager(ActionManager actionManager) {
        this.actionManager = actionManager;
    }

     public GraffTree getGraffTree() {
         return graffTree;
     }

     public void setGraffTree(GraffTree graffTree) {
         this.graffTree = graffTree;
     }

    public static void setInstance(MainFrame instance) {
        MainFrame.instance = instance;
    }

    public JMenuBar getMenu() {
        return menu;
    }

    public void setMenu(JMenuBar menu) {
        this.menu = menu;
    }

    public JToolBar getToolBar() {
        return toolBar;
    }

    public void setToolBar(JToolBar toolBar) {
        this.toolBar = toolBar;
    }

    public ProjectView getProjectView() {
        return projectView;
    }

    public void setProjectView(ProjectView projectView) {
        this.projectView = projectView;
    }

    public JTree getTree() {
        return tree;
    }

    public void setTree(JTree tree) {
        this.tree = tree;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
    }
}
