package raf.graffito.dsw.gui.swing;

import raf.graffito.dsw.core.Gui;
import raf.graffito.dsw.gui.swing.view.MainFrame;

public class SwingGui implements Gui {

    private MainFrame instance;
    public SwingGui(){

    }
    @Override
    public void start() {
        instance = MainFrame.getInstance();
        instance.setVisible(true);
    }
}
