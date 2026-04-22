package raf.graffito.dsw.gui.swing.view;

import javax.swing.*;

public class MyToolBar extends JToolBar {


    public MyToolBar() {
        super(HORIZONTAL);
        setFloatable(false);

        add(MainFrame.getInstance().getActionManager().getExitAction());
        add(MainFrame.getInstance().getActionManager().getAboutUs());
        add(MainFrame.getInstance().getActionManager().getNewProjectAction());
        add(MainFrame.getInstance().getActionManager().getDeleteAction());
        add(MainFrame.getInstance().getActionManager().getChangeProjectTitleAction());
        add(MainFrame.getInstance().getActionManager().getChangeProjectAuthorAction());
        add(MainFrame.getInstance().getActionManager().getUndoAction());
        add(MainFrame.getInstance().getActionManager().getRedoAction());
        add(MainFrame.getInstance().getActionManager().getOpenAction());
        add(MainFrame.getInstance().getActionManager().getSaveAction());
        add(MainFrame.getInstance().getActionManager().getSaveAsAction());
        add(MainFrame.getInstance().getActionManager().getSaveTemplateAction());
        add(MainFrame.getInstance().getActionManager().getLoadTemplateAction());
        add(MainFrame.getInstance().getActionManager().getLoadImageAction());

        addSeparator();

        JLabel modeLabel = new JLabel("Mode:");
        add(modeLabel);

        JRadioButton rbNormal = new JRadioButton("Normal");
        JRadioButton rbFull = new JRadioButton("Full");
        JRadioButton rbSmall = new JRadioButton("Small");

        ButtonGroup group = new ButtonGroup();
        group.add(rbNormal);
        group.add(rbFull);
        group.add(rbSmall);

        rbNormal.setSelected(true);

        rbNormal.addActionListener(
                MainFrame.getInstance().getActionManager().getNormalModeAction()
        );
        rbFull.addActionListener(
                MainFrame.getInstance().getActionManager().getFullscreenModeAction()
        );
        rbSmall.addActionListener(
                MainFrame.getInstance().getActionManager().getSmallModeAction()
        );

        add(rbNormal);
        add(rbFull);
        add(rbSmall);

        MainFrame.getInstance().addWindowStateListener(e -> {
            boolean isMax =
                    (e.getNewState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH;

            if (isMax) {
                rbFull.setSelected(true);
            } else {
                rbNormal.setSelected(true);
            }
        });


    }
}
