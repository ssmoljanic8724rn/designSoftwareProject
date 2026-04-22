package raf.graffito.dsw.gui.swing.state;

import raf.graffito.dsw.gui.swing.state.concrete.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class StateManager {

    private State currentState;

    private final State selectState;
    private final State moveState;
    private final State resizeState;
    private final State zoomState;

    private final AddImageState addImageState;
    private final AddTextState addTextState;
    private final AddLogoState addLogoState;

    public StateManager() {
        this.selectState = new SelectState();
        this.moveState   = new MoveState();
        this.resizeState = new ResizeState();
        this.zoomState   = new ZoomState();

        this.addImageState = new AddImageState();
        this.addTextState  = new AddTextState();
        this.addLogoState  = new AddLogoState();

        initDefaultImage();

        this.currentState = selectState;
    }

    private void initDefaultImage() {
        try {
            URL url = getClass().getResource("/images/bogdan.jpeg");
            if (url == null) {
                System.err.println("Nije pronađena slika");
                return;
            }

            BufferedImage img = ImageIO.read(url);
            addImageState.setCurrentImagePath("/images/bogdan.jpeg");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public State getCurrentState() {
        return currentState;
    }



    public State getSelectState() {
        return selectState;
    }

    public State getMoveState() {
        return moveState;
    }

    public State getResizeState() {
        return resizeState;
    }

    public State getZoomState() {
        return zoomState;
    }

    public AddImageState getAddImageState() {
        return addImageState;
    }

    public State getAddTextState() {
        return addTextState;
    }

    public State getAddLogoState() {
        return addLogoState;
    }


    public void setSelectState() {
        this.currentState = selectState;
    }

    public void setMoveState() {
        this.currentState = moveState;
    }

    public void setResizeState() {
        this.currentState = resizeState;
    }

    public void setZoomState() {
        this.currentState = zoomState;
    }

    public void setAddImageState() {
        this.currentState = addImageState;
    }

    public void setAddTextState() {
        this.currentState = addTextState;
    }

    public void setAddLogoState() {
        this.currentState = addLogoState;
    }


    public void setCurrentState(State state) {
        this.currentState = state;
    }
}
