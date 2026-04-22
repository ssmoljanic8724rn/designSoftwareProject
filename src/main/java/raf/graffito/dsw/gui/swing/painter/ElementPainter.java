package raf.graffito.dsw.gui.swing.painter;

import raf.graffito.dsw.model.SlideElement;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

public abstract class ElementPainter {

    protected SlideElement element;

    public ElementPainter(SlideElement element) {
        this.element = element;
    }

    public SlideElement getElement() {
        return element;
    }

    public abstract void paint(Graphics2D g);

    protected AffineTransform applyRotation(Graphics2D g) {
        AffineTransform old = g.getTransform();

        double centerX = element.getX() + element.getWidth() / 2.0;
        double centerY = element.getY() + element.getHeight() / 2.0;

        g.translate(centerX, centerY);
        g.rotate(element.getRotation());
        g.translate(-centerX, -centerY);

        return old;
    }


    protected void restoreTransform(Graphics2D g, AffineTransform old) {
        g.setTransform(old);
    }
}
