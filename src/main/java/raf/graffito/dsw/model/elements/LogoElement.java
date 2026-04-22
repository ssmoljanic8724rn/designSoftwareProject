package raf.graffito.dsw.model.elements;

import raf.graffito.dsw.model.SlideElement;


public class LogoElement extends SlideElement {

    public LogoElement() {
        super(null, 0, 0, 0, 0, false);
    }

    public LogoElement(String name,double x, double y,double width, double height,boolean selected) {
        super(name, x, y, width, height,selected);
    }


    @Override
    public ElementPrototype clone() {
        LogoElement copy = new LogoElement(this.name, this.x, this.y, this.width, this.height,this.selected);
        copy.rotation = this.rotation;
        return copy;
    }

    @Override
    public String toString() {
        return "Logo: " + name;
    }

    @Override
    public boolean contains(double mx, double my) {
        double cx = x + width / 2.0;
        double cy = y + height / 2.0;
        double dx = mx - cx;
        double dy = my - cy;
        double r = Math.max(width, height) / 2.0;
        return dx * dx + dy * dy <= r * r;
    }
}