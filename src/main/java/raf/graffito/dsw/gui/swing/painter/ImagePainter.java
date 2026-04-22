package raf.graffito.dsw.gui.swing.painter;

import raf.graffito.dsw.model.elements.ImageElement;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class ImagePainter extends ElementPainter {

    public ImagePainter(ImageElement element) {
        super(element);
    }

    @Override
    public void paint(Graphics2D g) {
        ImageElement ie = (ImageElement) element;


        BufferedImage img = ie.getImage();

        Graphics2D g2 = (Graphics2D) g.create();
        AffineTransform old = g2.getTransform();

        double centerX = ie.getX() + ie.getWidth() / 2.0;
        double centerY = ie.getY() + ie.getHeight() / 2.0;

        g2.rotate(ie.getRotation(), centerX, centerY);

        int x = (int) ie.getX();
        int y = (int) ie.getY();
        int w = (int) ie.getWidth();
        int h = (int) ie.getHeight();

        if (img != null) {
            g2.drawImage(img, x, y, w, h, null);
        } else {
            g2.setColor(Color.LIGHT_GRAY);
            g2.fillRect(x, y, w, h);

            g2.setColor(Color.GRAY);
            g2.drawRect(x, y, w, h);

            g2.setColor(Color.DARK_GRAY);
            g2.drawString("No image", x + 6, y + 16);
        }

        g2.setTransform(old);
        g2.dispose();
    }
}
