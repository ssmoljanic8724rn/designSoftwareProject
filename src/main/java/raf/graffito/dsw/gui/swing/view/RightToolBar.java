package raf.graffito.dsw.gui.swing.view;

import raf.graffito.dsw.core.ApplicationFramework;

import javax.swing.*;

public class RightToolBar extends JToolBar {

    public RightToolBar() {

        setOrientation(VERTICAL);
        setFloatable(false);

        add(MainFrame.getInstance().getActionManager().getMoveStateAction());
        add(MainFrame.getInstance().getActionManager().getResizeStateAction());
        add(MainFrame.getInstance().getActionManager().getSelectStateAction());
        add(MainFrame.getInstance().getActionManager().getRotateLeftAction());
        add(MainFrame.getInstance().getActionManager().getRotateRightAction());
        add(MainFrame.getInstance().getActionManager().getZoomStateAction());
        add(MainFrame.getInstance().getActionManager().getAddTextStateAction());
        add(MainFrame.getInstance().getActionManager().getAddImageStateAction());
        add(MainFrame.getInstance().getActionManager().getAddLogoStateAction());
        add(MainFrame.getInstance().getActionManager().getCopyElementAction());
        add(MainFrame.getInstance().getActionManager().getDeleteElementAction());

        addSeparator();

    }
}
