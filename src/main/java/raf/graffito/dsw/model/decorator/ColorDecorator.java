package raf.graffito.dsw.model.decorator;

import raf.graffito.dsw.model.GraffNode;

import java.awt.*;

public class ColorDecorator extends GraffNodeDecorator {

    private Color color;

    public ColorDecorator(GraffNode decoratedNode, Color color) {
        super(decoratedNode);
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    // Prenosimo pozive na originalni node (delegacija)
    @Override
    public GraffNode findByName(String name) {
        return decoratedNode.findByName(name);
    }

    @Override
    public void notifySubscribers(Object object) {
        decoratedNode.notifySubscribers(object);
    }

    @Override
    public String getName() {
        return decoratedNode.getName();
    }

    @Override
    public void setName(String name) {
        decoratedNode.setName(name);
    }

}

