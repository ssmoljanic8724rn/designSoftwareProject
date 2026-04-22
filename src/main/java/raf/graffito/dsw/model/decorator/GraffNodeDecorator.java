package raf.graffito.dsw.model.decorator;

import raf.graffito.dsw.model.GraffNode;

public abstract class GraffNodeDecorator extends GraffNode {

    protected GraffNode decoratedNode;

    public GraffNodeDecorator(GraffNode decoratedNode) {
        super(decoratedNode.getName());
        this.decoratedNode = decoratedNode;
    }

    public GraffNode getDecoratedNode() {
        return decoratedNode;
    }

}
