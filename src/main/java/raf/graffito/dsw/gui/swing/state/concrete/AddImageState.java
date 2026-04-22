package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.command.AddElementCommand;
import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.elements.ImageElement;

import javax.imageio.ImageIO;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.awt.image.BufferedImage;

public class AddImageState implements State {

    private String currentImagePath;
    private static final double DEFAULT_WIDTH = 200;

    public void setCurrentImagePath(String path) {
        this.currentImagePath = path;
    }

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {
        if (view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;

        if (currentImagePath == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        double width = DEFAULT_WIDTH;
        double height = DEFAULT_WIDTH;

        try {
            BufferedImage tmp = ImageIO.read(new java.io.File(currentImagePath));
            if (tmp != null && tmp.getWidth() != 0) {
                height = width * tmp.getHeight() / tmp.getWidth();
            }
        } catch (Exception ignored) {}

        for (SlideElement el : slide.getElements()) {
            el.setSelected(false);
        }

        ImageElement imgElement = new ImageElement(
                "Image",
                mx, my,
                width, height,
                true,
                currentImagePath
        );

        double slideW = view.getWidth() / view.getZoom();
        double slideH = view.getHeight() / view.getZoom();

        boolean ok = ApplicationFramework.getInstance()
                .getSlideSpaceService()
                .canAdd(slide, imgElement, slideW, slideH);

        if (!ok) {
            MessageGenerator.getInstance().generateMessage("Nema dovoljno slobodnog prostora na slajdu (mora ostati ≥ 20%).", "GREŠKA");
            return;
        }

        AddElementCommand cmd = new AddElementCommand(slide, imgElement);
        view.getCommandManager().pushAndExecute(cmd);
    }

    @Override public void mouseDragged(MouseEvent e, SlideView view) {}
    @Override public void mouseReleased(MouseEvent e, SlideView view) {}
    @Override public void mouseClicked(MouseEvent e, SlideView view) {}
    @Override public void mouseWheelMoved(MouseWheelEvent e, SlideView view) {}
}