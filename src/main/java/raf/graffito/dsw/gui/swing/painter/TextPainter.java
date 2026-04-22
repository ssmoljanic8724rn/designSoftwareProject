package raf.graffito.dsw.gui.swing.painter;

import raf.graffito.dsw.model.elements.TextElement;

import java.awt.*;
import java.awt.geom.AffineTransform;

public class TextPainter extends ElementPainter {

    public TextPainter(TextElement element) {
        super(element);
    }

    @Override
    public void paint(Graphics2D g) {
        TextElement te = (TextElement) element;

        if (te.getText() == null || te.getText().isEmpty()) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        AffineTransform old = g2.getTransform();

        double centerX = te.getX() + te.getWidth() / 2.0;
        double centerY = te.getY() + te.getHeight() / 2.0;

        // rotacija oko centra elementa
        g2.rotate(te.getRotation(), centerX, centerY);


        Font font = te.getFont();
        if (font == null) {
            font = new Font("SansSerif", Font.PLAIN, 16);
        }


        Color color = te.getColor();
        if (color == null) {
            color = Color.BLACK;
        }

        g2.setFont(font);
        g2.setColor(color);

        FontMetrics fm = g2.getFontMetrics();
        int textHeight = fm.getAscent();

        g2.drawString(
                te.getText(),
                (int) te.getX() + 5,
                (int) (te.getY() + textHeight + 5)
        );

        g2.setTransform(old);
        g2.dispose();
    }
}
