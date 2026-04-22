package raf.graffito.dsw.gui.swing.state.concrete;

import raf.graffito.dsw.gui.swing.command.ResizeElementCommand;
import raf.graffito.dsw.gui.swing.state.State;
import raf.graffito.dsw.gui.swing.view.project.SlideView;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.model.elements.TextElement;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.List;

public class ResizeState implements State {


    private boolean resizing = false;
    private SlideElement target = null;
    private int originalFontSize = -1;


    private double startMouseX;
    private double startMouseY;
    private double originalWidth;
    private double originalHeight;


    private static final double HANDLE_SIZE = 10.0;

    private static final double MIN_WIDTH = 20.0;
    private static final double MIN_HEIGHT = 20.0;

    private double endWidth;
    private double endHeight;
    private Integer endFontSize;

    @Override
    public void mousePressed(MouseEvent e, SlideView view) {
        if (view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        List<SlideElement> elements = slide.getElements();
        if (elements == null || elements.isEmpty()) return;


        SlideElement found = null;
        for (int i = elements.size() - 1; i >= 0; i--) {
            SlideElement el = elements.get(i);
            if (!el.isSelected()) continue;
            if (isInBottomRightHandle(el, mx, my)) {
                found = el;
                break;
            }
        }

        if (found == null) {

            resizing = false;
            target = null;
            return;
        }

        resizing = true;
        target = found;

        startMouseX = mx;
        startMouseY = my;
        originalWidth = target.getWidth();
        originalHeight = target.getHeight();


        if (target instanceof TextElement te && te.getFont() != null) {
            originalFontSize = te.getFont().getSize();
        } else {
            originalFontSize = -1;
        }
    }

    @Override
    public void mouseDragged(MouseEvent e, SlideView view) {
        if (!resizing || target == null || view == null) return;

        Slide slide = view.getSlide();
        if (slide == null) return;

        double mx = view.viewToModelX(e.getX());
        double my = view.viewToModelY(e.getY());

        double dx = mx - startMouseX;
        double dy = my - startMouseY;

        double newWidth = originalWidth + dx;
        double newHeight = originalHeight + dy;

        if (newWidth < MIN_WIDTH) {
            newWidth = MIN_WIDTH;
        }
        if (newHeight < MIN_HEIGHT) {
            newHeight = MIN_HEIGHT;
        }

        target.setWidth(newWidth);
        target.setHeight(newHeight);

        if (target instanceof TextElement te && originalFontSize > 0) {
            double scale = newHeight / originalHeight;
            if (scale < 0.1) scale = 0.1;          // da ne bude 0
            int newFontSize = (int) Math.max(8, originalFontSize * scale);
            Font oldFont = te.getFont();
            if (oldFont == null) {
                oldFont = new Font("SansSerif", Font.PLAIN, newFontSize);
            }
            te.setFont(oldFont.deriveFont((float) newFontSize));
        }


        slide.notifySubscribers(slide);
    }

    @Override
    public void mouseReleased(MouseEvent e, SlideView view) {
        if (!resizing || target == null || view == null) return;

        resizing = false;

        Slide slide = view.getSlide();
        if (slide == null) return;

        endWidth = target.getWidth();
        endHeight = target.getHeight();

        if (target instanceof TextElement te && te.getFont() != null) {
            endFontSize = te.getFont().getSize();
        } else {
            endFontSize = null;
        }

        boolean changed = originalWidth != endWidth ||originalHeight != endHeight || (originalFontSize != -1 && !Integer.valueOf(originalFontSize).equals(endFontSize));

        if (changed) {
            ResizeElementCommand cmd = new ResizeElementCommand(slide, target, originalWidth, originalHeight, endWidth, endHeight, originalFontSize > 0 ? originalFontSize : null, endFontSize);

            view.getCommandManager().pushAndExecute(cmd);
        }

        target = null;
        originalFontSize = -1;
    }

    @Override public void mouseClicked(MouseEvent e, SlideView view) { }
    @Override public void mouseWheelMoved(MouseWheelEvent e, SlideView view) { }


    private boolean isInBottomRightHandle(SlideElement el, double mx, double my) {
        double x = el.getX();
        double y = el.getY();
        double w = el.getWidth();
        double h = el.getHeight();

        double hx1 = x + w - HANDLE_SIZE;
        double hy1 = y + h - HANDLE_SIZE;
        double hx2 = x + w;
        double hy2 = y + h;

        return mx >= hx1 && mx <= hx2 &&
                my >= hy1 && my <= hy2;
    }
}
