package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;

import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public class ZoomState implements State {

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {

    }

    @Override
    public void mouseDragged(MouseEvent e, SlideView view) {

    }

    @Override
    public void mouseReleased(MouseEvent e, SlideView view) {

    }

    @Override
    public void mouseClicked(MouseEvent e, SlideView view) {
        // ako hoćeš, ovde možeš da praviš zoom i na klik (npr. levi = +, desni = -)
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e, SlideView view) {
        if (view == null) return;

        double currentZoom = view.getZoom();
        int notches = e.getWheelRotation();

        if (notches < 0) {
            // tockic ka sebi
            currentZoom *= 1.1;
        } else {
            // tockic od sebe
            currentZoom /= 1.1;
        }

        //limit
        if (currentZoom < 0.25) currentZoom = 0.25;
        if (currentZoom > 4.0)  currentZoom = 4.0;

        view.setZoom(currentZoom);
    }
}
