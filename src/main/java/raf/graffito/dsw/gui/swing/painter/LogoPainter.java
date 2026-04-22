package raf.graffito.dsw.gui.swing.painter;

import raf.graffito.dsw.model.elements.LogoElement;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class LogoPainter extends ElementPainter {

    public LogoPainter(LogoElement element) {
        super(element);
    }

    @Override
    public void paint(Graphics2D g) {
        LogoElement le = (LogoElement) element;


        if (le.getWidth() <= 0 || le.getHeight() <= 0) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        AffineTransform old = g2.getTransform();

        double centerX = le.getX() + le.getWidth() / 2.0;
        double centerY = le.getY() + le.getHeight() / 2.0;


        g2.rotate(le.getRotation(), centerX, centerY);

        // krug
        g2.setColor(Color.RED);
        g2.fillOval(
                (int) le.getX(),
                (int) le.getY(),
                (int) le.getWidth(),
                (int) le.getHeight()
        );

        // slovo
        g2.setColor(Color.WHITE);
        int fontSize = (int) (le.getWidth() * 0.4);
        if (fontSize <= 0) {
            fontSize = 12;
        }
        g2.setFont(new Font("Arial", Font.BOLD, fontSize));

        int textX = (int) (le.getX() + le.getWidth() * 0.32);
        int textY = (int) (le.getY() + le.getHeight() * 0.65);

        g2.drawString("B", textX, textY);

        g2.setTransform(old);
        g2.dispose();
    }
}
