package raf.graffito.dsw.gui.swing.view.project;

import raf.graffito.dsw.gui.swing.command.CommandManager;
import raf.graffito.dsw.message.Subscriber;
import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;
import raf.graffito.dsw.gui.swing.painter.ElementPainter;
import raf.graffito.dsw.gui.swing.painter.TextPainter;
import raf.graffito.dsw.gui.swing.painter.ImagePainter;
import raf.graffito.dsw.gui.swing.painter.LogoPainter;
import raf.graffito.dsw.model.elements.TextElement;
import raf.graffito.dsw.model.elements.ImageElement;
import raf.graffito.dsw.model.elements.LogoElement;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SlideView extends JPanel implements Subscriber {

    private Slide slide;

    private final CommandManager commandManager = new CommandManager();

    private double zoom = 1.0;

    private boolean hasSelectionRect = false;

    private double selX1, selY1, selX2, selY2;

    public SlideView(Slide slide) {
        this.slide = slide;
        setBackground(Color.DARK_GRAY);

        if (this.slide != null) {
            this.slide.addSubscriber(this);
        }
    }

    public Slide getSlide() {
        return slide;
    }

    public void setSlide(Slide slide) {

        if (this.slide != null) {
            this.slide.removeSubscriber(this);
        }

        this.slide = slide;

        if (this.slide != null) {
            this.slide.addSubscriber(this);
        }

        repaint();
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }

    public double getZoom() {
        return zoom;
    }

    public void setZoom(double zoom) {
        if (zoom <= 0.1) zoom = 0.1;
        if (zoom >= 5.0) zoom = 5.0;
        this.zoom = zoom;
        repaint();
        revalidate();
    }

    public double viewToModelX(double x) {
        return x / zoom;
    }

    public double viewToModelY(double y) {
        return y / zoom;
    }


    public void setSelectionRectangle(double x1, double y1, double x2, double y2) {
        this.hasSelectionRect = true;
        this.selX1 = x1;
        this.selY1 = y1;
        this.selX2 = x2;
        this.selY2 = y2;
        repaint();
    }

    public void clearSelectionRectangle() {
        this.hasSelectionRect = false;
        repaint();
    }


    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(Color.RED);
        g.drawRect(0,0,getWidth()-1,getHeight()-1);


        if (slide == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();


        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);


        g2.scale(zoom, zoom);

        int slideMargin = 20;
        int slideWidth = getWidth() - 2 * slideMargin;
        int slideHeight = getHeight() - 2 * slideMargin;


        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, (int) (getWidth() / zoom), (int) (getHeight() / zoom));


        List<SlideElement> elements = slide.getElements();
        if (elements != null) {
            for (SlideElement el : elements) {
                ElementPainter p = createPainterFor(el);
                if (p != null) {
                    p.paint(g2);
                }
            }
        }


        final int HANDLE_SIZE = 10;
        if (elements != null) {
            for (SlideElement el : elements) {
                if (!el.isSelected()) continue;

                g2.setColor(Color.BLUE);
                g2.drawRect(
                        (int) el.getX(),
                        (int) el.getY(),
                        (int) el.getWidth(),
                        (int) el.getHeight()
                );

                int hx = (int) (el.getX() + el.getWidth() - HANDLE_SIZE);
                int hy = (int) (el.getY() + el.getHeight() - HANDLE_SIZE);

                g2.setColor(Color.WHITE);
                g2.fillRect(hx, hy, HANDLE_SIZE, HANDLE_SIZE);
                g2.setColor(Color.BLUE);
                g2.drawRect(hx, hy, HANDLE_SIZE, HANDLE_SIZE);
            }
        }

        if (hasSelectionRect) {
            double x1 = Math.min(selX1, selX2);
            double y1 = Math.min(selY1, selY2);
            double x2 = Math.max(selX1, selX2);
            double y2 = Math.max(selY1, selY2);

            int rx = (int) x1;
            int ry = (int) y1;
            int rw = (int) (x2 - x1);
            int rh = (int) (y2 - y1);

            g2.setColor(new Color(0, 120, 215, 50));
            g2.fillRect(rx, ry, rw, rh);
            g2.setColor(new Color(0, 120, 215));
            g2.drawRect(rx, ry, rw, rh);
        }

        g2.dispose();
    }

    private ElementPainter createPainterFor(SlideElement el) {
        if (el instanceof TextElement te) {
            return new TextPainter(te);
        } else if (el instanceof ImageElement ie) {
            return new ImagePainter(ie);
        } else if (el instanceof LogoElement le) {
            return new LogoPainter(le);
        }
        return null;
    }

    @Override
    public Dimension getPreferredSize() {

        int baseW = 800;
        int baseH = 600;

        return new Dimension((int) (baseW * zoom), (int) (baseH * zoom));
    }



    @Override
    public void update(Object notification) {

        if (notification instanceof Slide s) {
            if (this.slide == s) {
                repaint();
            }
        }
    }
}
