package raf.graffito.dsw.gui.swing.state;

import raf.graffito.dsw.gui.swing.view.project.SlideView;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface State {

    void mousePressed(MouseEvent e, SlideView view);

    void mouseDragged(MouseEvent e, SlideView view);

    void mouseReleased(MouseEvent e, SlideView view);

    void mouseClicked(MouseEvent e, SlideView view);

    void mouseWheelMoved(MouseWheelEvent e, SlideView view);
}