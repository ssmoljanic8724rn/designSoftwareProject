package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import raf.graffito.dsw.model.elements.ImageElement;
import raf.graffito.dsw.model.elements.LogoElement;
import raf.graffito.dsw.model.elements.TextElement;

import java.util.ArrayList;
import java.util.List;

public abstract class GraffNodeComposite extends GraffNode {

    @JsonTypeInfo(
            use = JsonTypeInfo.Id.NAME,
            include = JsonTypeInfo.As.PROPERTY,
            property = "nodeType"
    )
    @JsonSubTypes({
            @JsonSubTypes.Type(value = Project.class, name = "project"),
            @JsonSubTypes.Type(value = Presentation.class, name = "presentation"),
            @JsonSubTypes.Type(value = Slide.class, name = "slide"),
            @JsonSubTypes.Type(value = TextElement.class, name = "text"),
            @JsonSubTypes.Type(value = ImageElement.class, name = "image"),
            @JsonSubTypes.Type(value = LogoElement.class, name = "logo")
    })

    protected List<GraffNode> children = new ArrayList<>();

    public GraffNodeComposite() {
        super(null);
    }

    public GraffNodeComposite(String name) {
        super(name);
    }

    public void add(GraffNode node) {
        children.add(node);
        node.setParent(this);
        notifySubscribers(this);
    }

    public void remove(GraffNode node) {
        children.remove(node);
        node.setParent(null);
        notifySubscribers(this);
    }


    @JsonTypeInfo(
            use = JsonTypeInfo.Id.NAME,
            include = JsonTypeInfo.As.PROPERTY,
            property = "nodeType"
    )
    @JsonSubTypes({
            @JsonSubTypes.Type(value = Project.class, name = "project"),
            @JsonSubTypes.Type(value = Presentation.class, name = "presentation"),
            @JsonSubTypes.Type(value = Slide.class, name = "slide"),
            @JsonSubTypes.Type(value = TextElement.class, name = "text"),
            @JsonSubTypes.Type(value = ImageElement.class, name = "image"),
            @JsonSubTypes.Type(value = LogoElement.class, name = "logo")
    })
    public List<GraffNode> getChildren() {
        return children;
    }

    @Override
    public GraffNode findByName(String name) {
        if (this.name.equals(name))
            return this;

        for (GraffNode child : children) {
            GraffNode found = child.findByName(name);
            if (found != null)
                return found;
        }
        return null;
    }

}
